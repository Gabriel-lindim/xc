package com.java.autbat.infra.repository;

import com.java.autbat.infra.entities.userEntitys;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Userrepository extends JpaRepository<userEntitys , Long> {



    Optional<userEntitys> findByEmail(String email);
}
