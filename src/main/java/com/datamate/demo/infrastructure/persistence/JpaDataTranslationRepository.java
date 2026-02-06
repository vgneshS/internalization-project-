package com.datamate.demo.infrastructure.persistence;

import com.datamate.demo.domain.model.DataTranslation;
import com.datamate.demo.domain.repository.DataTranslationRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA Implementation for Data Translation Repository.
 */
@Repository
public interface JpaDataTranslationRepository extends JpaRepository<DataTranslation, Long>, DataTranslationRepository {

    @Override
    Optional<DataTranslation> findByEntityNameAndFieldNameAndOriginalValueAndLocale(
            String entityName, String fieldName, String originalValue, String locale);
}
