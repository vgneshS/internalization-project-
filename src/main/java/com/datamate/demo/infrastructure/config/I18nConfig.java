package com.datamate.demo.infrastructure.config;

import com.datamate.bedrock.framework.common.i18n.service.MonetaryFormatterService;
import com.datamate.bedrock.framework.common.i18n.service.QuantityFormatterService;
import com.datamate.bedrock.framework.common.i18n.vo.BedrockMonetaryAmount;
import com.datamate.bedrock.framework.common.i18n.vo.BedrockQuantity;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Currency;
import java.util.Locale;

/**
 * Configuration to fix framework i18n issues and support REST API localization.
 */
@Configuration
public class I18nConfig {

    /**
     * Overrides the default SessionLocaleResolver with AcceptHeaderLocaleResolver.
     * REST APIs should respect the Accept-Language header for every request.
     */
    @Bean
    @Primary
    public LocaleResolver localeResolver() {
        return new AcceptHeaderLocaleResolver() {
            @Override
            public Locale resolveLocale(jakarta.servlet.http.HttpServletRequest request) {
                // 1. Priority: Query Parameter (simulates clicking a dropdown)
                String langParam = request.getParameter("lang");
                if (langParam != null && !langParam.isEmpty()) {
                    System.out.println("I18nConfig: Using Locale from query param: " + langParam);
                    return Locale.forLanguageTag(langParam);
                }

                // 2. Priority: Accept-Language Header
                String header = request.getHeader("Accept-Language");
                Locale resolved = super.resolveLocale(request);
                
                // 3. Fallback: Check authenticated user's preference if header is generic
                if (header == null || header.contains("*")) {
                    org.springframework.security.core.Authentication auth = 
                        org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
                    if (auth != null && auth.getPrincipal() instanceof com.datamate.bedrock.framework.common.security.vo.UserDetails userDetails) {
                        // In a real app, we might fetch the preference from a cache or the userDetails themselves
                        // For this demo, we'll stick to the resolved locale but log the possibility
                        System.out.println("I18nConfig: Authenticated user found: " + userDetails.username());
                    }
                }

                System.out.println("I18nConfig: Resolved Locale: " + resolved);
                return resolved;
            }

            {
                setDefaultLocale(Locale.ENGLISH);
                setSupportedLocales(Arrays.asList(
                    Locale.ENGLISH,
                    new Locale("ar"),
                    new Locale("hi"),
                    new Locale("es"),
                    new Locale("es", "ES"),
                    new Locale("ar", "AE"),
                    new Locale("ar", "SA")
                ));
            }
        };
    }

    /**
     * Provides a self-contained MessageSource for the application.
     */
    @Bean(name = {"errorMessageSource", "messageSource"})
    @Primary
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasenames("classpath:i18n/messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }

    /**
     * Fixes framework MonetaryFormatterService which fails to set currency.
     */
    @Bean
    @Primary
    public MonetaryFormatterService monetaryFormatterService() {
        return new MonetaryFormatterService() {
            @Override
            public String format(BedrockMonetaryAmount amount, String pattern, Locale locale) {
                if (amount == null) return null;
                try {
                    NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(locale);
                    currencyFormat.setCurrency(Currency.getInstance(amount.getCurrency()));
                    return currencyFormat.format(amount.getAmount());
                } catch (Exception e) {
                    return amount.getAmount() + " " + amount.getCurrency();
                }
            }

            @Override
            public BedrockMonetaryAmount parse(String text, String pattern, Locale locale) {
                // Default parsing logic not needed for this demo but required by interface
                return null;
            }
        };
    }

    /**
     * Enhances QuantityFormatterService with basic unit translation support.
     */
    @Bean
    @Primary
    public QuantityFormatterService quantityFormatterService(MessageSource messageSource) {
        return new QuantityFormatterService() {
            @Override
            public String format(BedrockQuantity quantity, String pattern, Locale locale) {
                if (quantity == null) return null;
                String unitKey = "unit." + quantity.getUnit().toLowerCase();
                String translatedUnit;
                try {
                    translatedUnit = messageSource.getMessage(unitKey, null, locale);
                } catch (Exception e) {
                    translatedUnit = quantity.getUnit();
                }
                return String.format(locale, "%.0f %s", quantity.getValue(), translatedUnit);
            }

            @Override
            public BedrockQuantity parse(String text, String pattern, Locale locale) {
                // Default parsing logic not needed for this demo but required by interface
                return null;
            }
        };
    }
}
