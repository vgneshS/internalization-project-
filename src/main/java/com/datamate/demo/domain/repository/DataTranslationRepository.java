package com.datamate.demo.domain.repository;

import com.datamate.demo.domain.model.DataTranslation;
import java.util.Optional;

/**
 * Domain Repository Interface for Data Translations.
 */
public interface DataTranslationRepository {
    
    Optional<DataTranslation> findByEntityNameAndFieldNameAndLocale(
            String entityName, String fieldName, String locale);
            
    DataTranslation save(DataTranslation translation);
}
