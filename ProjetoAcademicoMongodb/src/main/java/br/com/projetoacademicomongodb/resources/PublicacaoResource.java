/**
 *
 */
package br.com.projetoacademicomongodb.resources;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.projetoacademicomongodb.dominio.Publicacao;
import br.com.projetoacademicomongodb.services.PublicacaoService;

/**
 * Classe responsável em obter as informacoes do usuario
 * @author ac.meloferreira
 *
 */
@RestController
@RequestMapping("/publicacoes")
public class PublicacaoResource {
	
	@Autowired
	private PublicacaoService publicacaoService;
	
	@PostMapping("/buscarPublicacaoPorId")
	public ResponseEntity<Publicacao> buscarPublicacaoPorId(@RequestBody Map<String, String> body){
		Publicacao objeto = publicacaoService.buscarPublicacaoPorId(body.get ("id"));
		return ResponseEntity.ok().body(objeto);
	}
	
	@PostMapping("/buscarPublicacaoPorTitulo")
	public ResponseEntity<List<Publicacao>> buscarPublicacaoPorTitulo(@RequestBody Map<String, String> body){
	    List<Publicacao> lista = publicacaoService.buscarTitulo(body.get("titulo"));
	    return ResponseEntity.ok().body(lista);
	}
}
