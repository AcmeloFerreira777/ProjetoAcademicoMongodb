/**
 *
 */
package br.com.projetoacademicomongodb.resource;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projetoacademicomongodb.dominio.Usuario;
import br.com.projetoacademicomongodb.services.UsuarioService;

/**
 * Classe responsável em obter as informacoes do usuario
 * @author ac.meloferreira
 *
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioResource {
	
	@Autowired
	private UsuarioService usuarioService;
	
	@GetMapping("/listar")
	public ResponseEntity<List<Usuario>> buscarTodosUsuarios(){

		List<Usuario> lista = usuarioService.buscarTodosUsuarios();
		return ResponseEntity.ok().body(lista);
		
	}
	

}
