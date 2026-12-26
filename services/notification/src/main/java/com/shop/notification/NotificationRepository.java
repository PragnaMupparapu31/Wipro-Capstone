package com.shop.notification;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<NotificationRecord,Long>{List<NotificationRecord> findByOwner(String owner);}
