package com.taxbridge.qmessenger.repository;

import com.taxbridge.qmessenger.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByStatusCodeAndTypeCode(Short statusCode, Short typeCode);
}
