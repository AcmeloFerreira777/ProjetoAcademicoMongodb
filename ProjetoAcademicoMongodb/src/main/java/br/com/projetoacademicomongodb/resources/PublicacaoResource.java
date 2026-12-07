/**
 *
 */
package br.com.projetoacademicomongodb.resources;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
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
	
	@PostMapping("/consultaCompleta")
	public ResponseEntity<List<Publicacao>> consultaCompleta(@RequestBody Map<String, String> body){
	    String texto = body.getOrDefault("texto", "");
	    Date dataMinima = converterData(body.get("dataMinima"), new Date(0L));
	    Date dataMaxima = converterData(body.get("dataMaxima"), new Date());

	    List<Publicacao> lista = publicacaoService.consultaCompleta(texto, dataMinima, dataMaxima);
	    return ResponseEntity.ok().body(lista);
	}

	private Date converterData(String data, Date padrao) {
	    if (data == null || data.isBlank()) {
	        return padrao;
	    }
	    try {
	        return Date.from(LocalDate.parse(data).atStartOfDay().toInstant(ZoneOffset.UTC));
	    } catch (java.time.format.DateTimeParseException e) {
	        return padrao;
	    }
	}
}
