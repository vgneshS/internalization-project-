package com.datamate.demo.infrastructure.service;

import com.datamate.demo.domain.model.DataTranslation;
import com.datamate.demo.domain.repository.DataTranslationRepository;
import com.datamate.demo.domain.service.DataTranslationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

/**
 * Enterprise implementation of DataTranslationService.
 */
@Service
@RequiredArgsConstructor
public class I18nDataTranslationService implements DataTranslationService {

    private final DataTranslationRepository repository;

    @Override
    public String translate(String domain, String field, String originalValue, Locale locale) {
        // Query the database for the translation based on original value
        return repository.findByEntityNameAndFieldNameAndOriginalValueAndLocale(
                domain, field, originalValue, locale.getLanguage())
                .map(DataTranslation::getTranslatedValue)
                .orElse(originalValue);
    }
}
