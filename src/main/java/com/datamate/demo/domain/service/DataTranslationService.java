package com.datamate.demo.domain.service;

import java.util.Locale;

/**
 * Professional boilerplate for localizing dynamic data (e.g., from DB).
 * In a real app, this would query a translation table or an external CMS.
 */
public interface DataTranslationService {
    
    /**
     * Translates a specific field value based on the domain and field name.
     * 
     * @param domain The entity type (e.g., "UserProfile")
     * @param field The field name (e.g., "firstName")
     * @param       originalValue The default value from DB
     * @param locale The target locale
     * @return The translated value
     */
    String translate(String domain, String field, String originalValue, Locale locale);
}
