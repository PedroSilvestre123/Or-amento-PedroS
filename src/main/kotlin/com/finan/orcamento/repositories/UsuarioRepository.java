package com.finan.orcamento.repositories;

import com.finan.orcamento.model.UsuarioModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioModel, Long> {
    // A busca agora usa o nome da propriedade correta: "nomeUsuario"
    List<UsuarioModel> findByNomeUsuarioContainingIgnoreCase(String nomeUsuario);
}