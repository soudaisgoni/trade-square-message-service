package com.tradesquare.messages.services;

import com.tradesquare.messages.models.Message;
import com.tradesquare.messages.repositories.MessageRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {

    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public Message sendMessage(Message message) {
        return repository.save(message);
    }

    public List<Message> getMessagesForUser(String userId) {
        return repository.findByReceiverId(userId);
    }
}
