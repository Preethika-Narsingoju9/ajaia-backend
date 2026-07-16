package com.ajaia.backend;

import com.ajaia.backend.entity.Document;
import com.ajaia.backend.entity.User;
import com.ajaia.backend.repository.DocumentRepository;
import com.ajaia.backend.repository.SharedDocumentRepository;
import com.ajaia.backend.repository.UserRepository;
import com.ajaia.backend.service.DocumentService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DocumentServiceTest {


    @Mock
    private DocumentRepository documentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private SharedDocumentRepository sharedDocumentRepository;


    @InjectMocks
    private DocumentService documentService;



    @Test
    void createDocumentShouldSaveDocument() {


        User user = new User();
        user.setId(1L);
        user.setName("Alice");
        user.setEmail("alice@test.com");


        Document document = new Document();
        document.setTitle("Test Document");
        document.setContent("<p>Hello</p>");



        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));


        when(documentRepository.save(document))
                .thenReturn(document);



        Document saved =
                documentService.createDocument(document, 1L);



        assertEquals(
                "Test Document",
                saved.getTitle()
        );


        verify(documentRepository, times(1))
                .save(document);
    }
}