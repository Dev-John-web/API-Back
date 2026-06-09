package com.alexsander.primeiroProjeto.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alexsander.primeiroProjeto.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

}
