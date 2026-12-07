/**
 *
 */
package br.com.projetoacademicomongodb.resources;

import java.net.URI;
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
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.projetoacademicomongodb.dominio.Publicacao;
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
	
	@GetMapping("/buscarUsuario")
	public ResponseEntity<List<UsuarioDto>> buscarTodosUsuarios(){
		List<Usuario> lista = usuarioService.buscarTodosUsuarios();
		List<UsuarioDto> listaDto = lista.stream().map(x -> new UsuarioDto(x)).collect(Collectors.toList());
		return ResponseEntity.ok().body(listaDto);
	}
	
	@PostMapping("/buscarUsuarioPorId")
	public ResponseEntity<UsuarioDto> buscarPorId(@RequestBody Map<String, String> body){
		Usuario objeto = usuarioService.buscarPorId(body.get ("id"));
		return ResponseEntity.ok().body(new UsuarioDto(objeto));
	}
	
	@PostMapping("/inserirUsuario")
	public ResponseEntity<Void> inserir(@RequestBody UsuarioDto objDto){
		Usuario objeto = usuarioService.atravesDto(objDto);
		objeto = usuarioService.inserir(objeto);
	    URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
	            .buildAndExpand(objeto.getIdUsuario()).toUri();
	    return ResponseEntity.created(uri).build();
	}
	
	@PostMapping("/excluirPorId")
	public ResponseEntity<Void> excluirPorId(@RequestBody Map<String, String> body){
	    usuarioService.excluirPorId(body.get("id"));
	    return ResponseEntity.noContent().build();
	}
	
	@PostMapping("/atualizarUsuario")
	public ResponseEntity<Void> atualizarUsuario(@RequestBody UsuarioDto objDto){
	    Usuario objeto = usuarioService.atravesDto(objDto);
	    objeto = usuarioService.atualizarUsuario(objeto);
	    return ResponseEntity.noContent().build();
	}
	
	@PostMapping("/buscarPublicacaoPorUsuario")
	public ResponseEntity<List<Publicacao>> buscarPublicacaoPorUsuario(@RequestBody Map<String, String> body){
		Usuario objeto = usuarioService.buscarPorId(body.get ("id"));
		return ResponseEntity.ok().body(objeto.getPublicacoes());
	}

}
