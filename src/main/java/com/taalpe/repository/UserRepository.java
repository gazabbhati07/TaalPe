package com.taalpe.repository;

import com.taalpe.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
    
    @Query("SELECT u FROM User u WHERE u.displayName LIKE %:searchTerm% OR u.username LIKE %:searchTerm%")
    List<User> searchByDisplayNameOrUsername(@Param("searchTerm") String searchTerm);
    
    @Query("SELECT u FROM User u ORDER BY u.followersCount DESC")
    List<User> findTopUsersByFollowers();
}
