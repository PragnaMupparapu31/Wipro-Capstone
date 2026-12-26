package com.shop.user;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<UserRecord,Long>{List<UserRecord> findByOwner(String owner);}
