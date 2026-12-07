
package com.servicehub.servicehubapi.repository; // Define o pacote do repositório.

import java.util.Optional; // Permite retornar um usuário sem encontrar resultado.

import org.springframework.data.jpa.repository.JpaRepository; // Fornece operações do banco de dados.

import com.servicehub.servicehubapi.model.User; // Importa a entidade User.

public interface UserRepository extends JpaRepository<User, Long> {

    // Procura um usuário pelo endereço de e-mail.
    Optional<User> findByEmail(String email);

    // Verifica se já existe um usuário cadastrado com esse e-mail.
    boolean existsByEmail(String email);
}
