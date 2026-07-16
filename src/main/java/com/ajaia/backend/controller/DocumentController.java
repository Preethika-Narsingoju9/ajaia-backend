// package com.ajaia.backend.controller;

// import com.ajaia.backend.entity.Document;
// import com.ajaia.backend.service.DocumentService;
// import org.springframework.web.bind.annotation.*;
// import org.springframework.web.multipart.MultipartFile;
// import java.io.IOException;


// import java.util.List;

// @RestController
// @RequestMapping("/api/documents")
// @CrossOrigin("*")
// public class DocumentController {

//     private final DocumentService documentService;

//     public DocumentController(DocumentService documentService) {
//         this.documentService = documentService;
//     }


//     @PostMapping
//     public Document createDocument(@RequestBody Document document) {
//         return documentService.createDocument(document);
//     }


//     @GetMapping
//     public List<Document> getAllDocuments() {
//         return documentService.getAllDocuments();
//     }


//     @PutMapping("/{id}")
//     public Document updateDocument(
//             @PathVariable Long id,
//             @RequestBody Document document) {

//         return documentService.updateDocument(id, document);
//     }


//     @DeleteMapping("/{id}")
//     public String deleteDocument(@PathVariable Long id) {

//         documentService.deleteDocument(id);

//         return "Document deleted";
//     }
//     @PostMapping("/import")
// public Document importDocument(
//         @RequestParam("file") MultipartFile file) throws IOException {

//     String content = new String(file.getBytes());

//     Document document = new Document();
//     document.setTitle(file.getOriginalFilename());
//     document.setContent("<pre>" + content + "</pre>");

//     return documentService.createDocument(document);
// }

// }

package com.ajaia.backend.controller;

import com.ajaia.backend.entity.Document;
import com.ajaia.backend.service.DocumentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    // Create document
    // @PostMapping
    // public Document createDocument(@RequestBody Document document) {
    //     return documentService.createDocument(document);
    // }
    @PostMapping
public Document createDocument(
        @RequestParam Long ownerId,
        @RequestBody Document document) {

    return documentService.createDocument(document, ownerId);
}

    // Get all documents
    @GetMapping
    public List<Document> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    // Get documents owned by a user
    @GetMapping("/owned/{userId}")
    public List<Document> getOwnedDocuments(@PathVariable Long userId) {
        return documentService.getUserDocuments(userId);
    }

    // Get documents shared with a user
    @GetMapping("/shared/{userId}")
    public List<Document> getSharedDocuments(@PathVariable Long userId) {
        return documentService.getSharedDocuments(userId);
    }

    // Update document
    @PutMapping("/{id}")
    public Document updateDocument(
            @PathVariable Long id,
            @RequestBody Document document) {

        return documentService.updateDocument(id, document);
    }

    // Delete document
    @DeleteMapping("/{id}")
    public String deleteDocument(@PathVariable Long id) {

        documentService.deleteDocument(id);

        return "Document deleted";
    }

    // Import .txt/.md file
    // @PostMapping("/import")
    // public Document importDocument(
    //         @RequestParam("file") MultipartFile file) throws IOException {

    //     String content = new String(file.getBytes());

    //     Document document = new Document();
    //     document.setTitle(file.getOriginalFilename());
    //     document.setContent("<pre>" + content + "</pre>");

    //     return documentService.createDocument(document);
    // }
    @PostMapping("/import")
public Document importDocument(
        @RequestParam("file") MultipartFile file,
        @RequestParam Long ownerId) throws IOException {

    String content = new String(file.getBytes());

    Document document = new Document();

    document.setTitle(file.getOriginalFilename());
    document.setContent("<pre>" + content + "</pre>");

    return documentService.createDocument(document, ownerId);
}

    // Share document
    @PostMapping("/{documentId}/share")
    public String shareDocument(
            @PathVariable Long documentId,
            @RequestBody Map<String, Long> body) {

        Long userId = body.get("userId");

        documentService.shareDocument(documentId, userId);

        return "Document shared successfully";
    }
}