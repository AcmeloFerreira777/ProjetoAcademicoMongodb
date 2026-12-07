/**
 *
 */
package br.com.projetoacademicomongodb.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projetoacademicomongodb.dominio.Usuario;
import br.com.projetoacademicomongodb.dto.UsuarioDto;
import br.com.projetoacademicomongodb.repositorio.UsuarioRepositorio;
import br.com.projetoacademicomongodb.services.exception.ObjectNotFoundException;

/**
 * Classe responsável em obter as informacoes do usuario
 * 
 * @author ac.meloferreira
 *
 */
@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepositorio usuarioRepositorio;

	public List<Usuario> buscarTodosUsuarios() {
		return usuarioRepositorio.findAll();
	}

	public Usuario buscarPorId(String id) {
		Optional<Usuario> obj = usuarioRepositorio.findById(id);
	    return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado"));
	}
	
	public Usuario inserir(Usuario obj) {
		return usuarioRepositorio.insert(obj);
	}
	
	public void excluirPorId (String id) {
		buscarPorId(id);
		usuarioRepositorio.deleteById(id);
	}
	
	public Usuario atualizarUsuario(Usuario obj) {
	    Usuario novoObj = buscarPorId(obj.getIdUsuario());
	    atualizarDados(novoObj, obj);
	    return usuarioRepositorio.save(novoObj);
	}

	private void atualizarDados(Usuario novoObj, Usuario obj) {
	    novoObj.setNomeUsuario(obj.getNomeUsuario());
	    novoObj.setEmailUsuario(obj.getEmailUsuario());
	}
	
	public Usuario atravesDto (UsuarioDto objDto) {
		return new Usuario(objDto.getIdUsuario(), objDto.getNomeUsuario(), objDto.getEmailUsuario());
	}
}
