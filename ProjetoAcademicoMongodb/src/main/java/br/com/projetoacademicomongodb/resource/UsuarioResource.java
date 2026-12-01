/**
 *
 */
package br.com.projetoacademicomongodb.resource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projetoacademicomongodb.dominio.Usuario;

/**
 * Classe responsável em obter as informacoes do usuario
 * @author ac.meloferreira
 *
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioResource {
	
	@GetMapping("/listar")
	public ResponseEntity<List<Usuario>> buscarTodosUsuarios(){
		Usuario usuarioUm = new Usuario ("1", "Maria Brown", "maria@gmail.com");
		Usuario usuarioDois = new Usuario ("2", "Alex Green", "alex@gmail.com");
		
		List<Usuario> lista = new ArrayList<>();
		lista.addAll(Arrays.asList(usuarioUm, usuarioDois));
		
		return ResponseEntity.ok().body(lista);
		
	}
	

}
