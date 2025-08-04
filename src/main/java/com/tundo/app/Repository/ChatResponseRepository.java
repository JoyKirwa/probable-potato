package com.tundo.app.Repository;


import com.tundo.app.models.ChatResponse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatResponseRepository extends JpaRepository<ChatResponse, Long> {

}
