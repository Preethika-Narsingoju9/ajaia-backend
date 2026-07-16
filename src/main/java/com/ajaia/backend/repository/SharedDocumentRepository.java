package com.ajaia.backend.repository;

import com.ajaia.backend.entity.SharedDocument;
import com.ajaia.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SharedDocumentRepository extends JpaRepository<SharedDocument, Long> {

    List<SharedDocument> findBySharedUser(User sharedUser);

}