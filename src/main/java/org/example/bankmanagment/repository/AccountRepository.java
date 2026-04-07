package org.example.bankmanagment.repository;

import org.example.bankmanagment.entity.UserEntity;
import org.example.bankmanagment.entity.account.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<AccountEntity, Long> {

    Optional<AccountEntity> findByAccountNumber(String accountNumber);

    List<AccountEntity> findByUser(UserEntity user);

    boolean existsByAccountNumber(String accountNumber);
}