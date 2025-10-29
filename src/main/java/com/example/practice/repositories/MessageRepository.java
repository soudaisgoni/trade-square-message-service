package com.tradesquare.messages.repositories;

import com.tradesquare.messages.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByReceiverId(String receiverId);
}
