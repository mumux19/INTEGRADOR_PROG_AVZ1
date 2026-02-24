package com.Integrador.User.crud;

import com.Integrador.User.entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface UserCrud extends JpaRepository<UserData,Long> {

    boolean existsByEmail(String email);

    Optional<UserData> findByEmail(String email);

    //job automatico para eliminar usuarios pendientes de mas de 24 horas
    @Query(value = "SELECT * FROM users u WHERE u.status = 'PENDING' AND u.created_at < :currentTime LIMIT 1", nativeQuery = true)
    Optional<UserData> findFirstExpiredPending(@Param("currentTime") LocalDateTime currentTime);


}
