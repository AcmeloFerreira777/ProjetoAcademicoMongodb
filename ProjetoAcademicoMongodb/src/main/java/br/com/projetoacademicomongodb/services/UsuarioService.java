/**
 *
 */
package br.com.projetoacademicomongodb.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projetoacademicomongodb.dominio.Usuario;
import br.com.projetoacademicomongodb.repositorio.UsuarioRepositorio;

/**
 * Classe responsável em obter as informacoes do usuario  
 * @author ac.meloferreira
 *
 */
@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepositorio usuarioRepositorio;
	
	public List<Usuario> buscarTodosUsuarios(){
		return usuarioRepositorio.findAll();
	}
}
