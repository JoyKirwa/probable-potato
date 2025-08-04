package com.tundo.app.Repository;

import com.tundo.app.models.ChatQuery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatQueryRepository extends JpaRepository<ChatQuery, String> {
    // queryId is the primary key (String)
}

