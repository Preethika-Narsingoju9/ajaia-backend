package com.ajaia.backend.repository;

import com.ajaia.backend.entity.Document;
import com.ajaia.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    List<Document> findByOwner(User owner);

}
