/**
 *
 */
package br.com.projetoacademicomongodb.services;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.projetoacademicomongodb.dominio.Publicacao;
import br.com.projetoacademicomongodb.repositorio.PublicacaoRepositorio;
import br.com.projetoacademicomongodb.services.exception.ObjectNotFoundException;

/**
 * Classe responsável em obter as informacoes da publicacao
 * @author ac.meloferreira
 *
 */
@Service
public class PublicacaoService {

	@Autowired
	private PublicacaoRepositorio publicacaoRepositorio;

	public Publicacao buscarPublicacaoPorId(String id) {
		Optional<Publicacao> obj = publicacaoRepositorio.findById(id);
	    return obj.orElseThrow(() -> new ObjectNotFoundException("Objeto não encontrado"));
	}
	
	public List<Publicacao> buscarTitulo(String text){
	    return publicacaoRepositorio.pesquisarTitulo(text);
	}
	
	public List<Publicacao> consultaCompleta(String texto, Date dataMinima, Date dataMaxima) {
	    dataMaxima = new Date(dataMaxima.getTime() + 24 * 60 * 60 * 1000);
	    return publicacaoRepositorio.consultaCompleta(texto, dataMinima, dataMaxima);
	}
}
