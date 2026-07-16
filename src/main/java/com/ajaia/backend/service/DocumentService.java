// package com.ajaia.backend.service;

// import com.ajaia.backend.entity.Document;
// import com.ajaia.backend.entity.SharedDocument;
// import com.ajaia.backend.entity.User;
// import com.ajaia.backend.repository.DocumentRepository;
// import com.ajaia.backend.repository.SharedDocumentRepository;
// import com.ajaia.backend.repository.UserRepository;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class DocumentService {

//     private final DocumentRepository documentRepository;
//     private final UserRepository userRepository;
//     private final SharedDocumentRepository sharedDocumentRepository;

//     public DocumentService(DocumentRepository documentRepository,
//                            UserRepository userRepository,
//                            SharedDocumentRepository sharedDocumentRepository) {

//         this.documentRepository = documentRepository;
//         this.userRepository = userRepository;
//         this.sharedDocumentRepository = sharedDocumentRepository;
//     }


//     // Create document
//     public Document createDocument(Document document) {
//         return documentRepository.save(document);
//     }


//     // Get all documents
//     public List<Document> getAllDocuments() {
//         return documentRepository.findAll();
//     }


//     // Get documents owned by user
//     // public List<Document> getUserDocuments(Long userId) {

//     //     User user = userRepository.findById(userId)
//     //             .orElseThrow(() -> new RuntimeException("User not found"));

//     //     return documentRepository.findByOwner(user);
//     // }
//     public List<Document> getSharedDocuments(Long userId) {

//     User user = userRepository.findById(userId)
//             .orElseThrow(() -> new RuntimeException("User not found"));

//     return sharedDocumentRepository.findBySharedUser(user)
//             .stream()
//             .map(shared -> shared.getDocument())
//             .toList();
// }
// public void shareDocument(Long documentId, Long userId) {

//     Document document = documentRepository.findById(documentId)
//             .orElseThrow(() -> new RuntimeException("Document not found"));

//     User user = userRepository.findById(userId)
//             .orElseThrow(() -> new RuntimeException("User not found"));

//     SharedDocument shared = new SharedDocument();
//     shared.setDocument(document);
//     shared.setSharedUser(user);

//     sharedDocumentRepository.save(shared);
// }

//     // Update document content/title
//     public Document updateDocument(Long id, Document updatedDocument) {

//         Document existing = documentRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Document not found"));

//         existing.setTitle(updatedDocument.getTitle());
//         existing.setContent(updatedDocument.getContent());

//         return documentRepository.save(existing);
//     }


//     // Delete document
//     public void deleteDocument(Long id) {
//         documentRepository.deleteById(id);
//     }
// }

package com.ajaia.backend.service;

import com.ajaia.backend.entity.Document;
import com.ajaia.backend.entity.SharedDocument;
import com.ajaia.backend.entity.User;
import com.ajaia.backend.repository.DocumentRepository;
import com.ajaia.backend.repository.SharedDocumentRepository;
import com.ajaia.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;
    private final SharedDocumentRepository sharedDocumentRepository;

    public DocumentService(
            DocumentRepository documentRepository,
            UserRepository userRepository,
            SharedDocumentRepository sharedDocumentRepository) {

        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.sharedDocumentRepository = sharedDocumentRepository;
    }

    // Create document
    // public Document createDocument(Document document) {
    //     return documentRepository.save(document);
    // }
    public Document createDocument(Document document, Long ownerId) {

    User user = userRepository.findById(ownerId)
            .orElseThrow(() -> new RuntimeException("User not found"));

    document.setOwner(user);

    return documentRepository.save(document);
}

    // Get all documents
    public List<Document> getAllDocuments() {
        return documentRepository.findAll();
    }

    // Get documents owned by user
    public List<Document> getUserDocuments(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return documentRepository.findByOwner(user);
    }

    // Get documents shared with user
    public List<Document> getSharedDocuments(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return sharedDocumentRepository.findBySharedUser(user)
                .stream()
                .map(SharedDocument::getDocument)
                .toList();
    }

    // Share document
    public void shareDocument(Long documentId, Long userId) {

        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        SharedDocument shared = new SharedDocument();
        shared.setDocument(document);
        shared.setSharedUser(user);

        sharedDocumentRepository.save(shared);
    }

    // Update document
    public Document updateDocument(Long id, Document updatedDocument) {

        Document existing = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        existing.setTitle(updatedDocument.getTitle());
        existing.setContent(updatedDocument.getContent());

        return documentRepository.save(existing);
    }

    // Delete document
    public void deleteDocument(Long id) {
        documentRepository.deleteById(id);
    }
}