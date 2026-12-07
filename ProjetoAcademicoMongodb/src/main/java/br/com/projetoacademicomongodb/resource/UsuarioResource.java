/**
 *
 */
package br.com.projetoacademicomongodb.resource;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projetoacademicomongodb.dominio.Usuario;
import br.com.projetoacademicomongodb.dto.UsuarioDto;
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
	public ResponseEntity<List<UsuarioDto>> buscarTodosUsuarios(){

		List<Usuario> lista = usuarioService.buscarTodosUsuarios();
		List<UsuarioDto> listaDto = lista.stream().map(x -> new UsuarioDto(x)).collect(Collectors.toList());
		return ResponseEntity.ok().body(listaDto);
	}
	
	@PostMapping("/listarPorId")
	public ResponseEntity<UsuarioDto> buscarPorId(@RequestBody Map<String, String> body){
		
		Usuario objeto = usuarioService.buscarPorId(body.get ("id"));
		return ResponseEntity.ok().body(new UsuarioDto(objeto));
	}
	

}
