package com.datamate.demo.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Domain Entity for storing localized data translations.
 */
@Entity
@Table(name = "data_translations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DataTranslation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entityName; // e.g., "UserProfile"
    private String fieldName;  // e.g., "firstName"
    private String entityId;   // Optional: ID of the specific entity (if null, apply to all)
    private String originalValue; // The source value to translate
    private String locale;     // e.g., "ar", "es"
    private String translatedValue;
}
