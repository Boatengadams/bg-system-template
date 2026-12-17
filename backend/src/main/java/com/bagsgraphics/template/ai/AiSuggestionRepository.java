package com.bagsgraphics.template.ai;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AiSuggestionRepository extends JpaRepository<AiSuggestion, UUID> {
}
