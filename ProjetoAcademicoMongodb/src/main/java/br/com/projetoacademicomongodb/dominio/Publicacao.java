/**
 *
 */
package br.com.projetoacademicomongodb.dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import br.com.projetoacademicomongodb.dto.AutorDto;
import br.com.projetoacademicomongodb.dto.ComentarioDto;

/**
 * Classe responsável em conter os dados das publicações
 * @author ac.meloferreira
 *
 */
@Document
public class Publicacao implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String idPublicacao;
	private Date dataPublicacao;
	private String tituloPublicacao;
	private String corpoPublicacao;
	private AutorDto autorPublicacao;
	
	private List<ComentarioDto> comentarios = new ArrayList<>();
	
	/*
	 * Construtor padrão
	 */
	public Publicacao() {
		super();
	}

	/*
	 * Construtor com parametro
	 */
	public Publicacao(String idPublicacao, Date dataPublicacao, String tituloPublicacao, String corpoPublicacao, AutorDto autorPublicacao) {
		super();
		this.idPublicacao = idPublicacao;
		this.dataPublicacao = dataPublicacao;
		this.tituloPublicacao = tituloPublicacao;
		this.corpoPublicacao = corpoPublicacao;
		this.autorPublicacao = autorPublicacao;
	}

	/**
	 * Retorna o idPublicacao.
	 * @return O atributo idPublicacao
	 */
	public String getIdPublicacao() {
		return idPublicacao;
	}

	/**
	 * Especifica o idPublicacao.
	 * @param idPublicacao idPublicacao a ser setado
	 */
	public void setIdPublicacao(String idPublicacao) {
		this.idPublicacao = idPublicacao;
	}

	/**
	 * Retorna o dataPublicacao.
	 * @return O atributo dataPublicacao
	 */
	public Date getDataPublicacao() {
		return dataPublicacao;
	}

	/**
	 * Especifica o dataPublicacao.
	 * @param dataPublicacao dataPublicacao a ser setado
	 */
	public void setDataPublicacao(Date dataPublicacao) {
		this.dataPublicacao = dataPublicacao;
	}

	/**
	 * Retorna o tituloPublicacao.
	 * @return O atributo tituloPublicacao
	 */
	public String getTituloPublicacao() {
		return tituloPublicacao;
	}

	/**
	 * Especifica o tituloPublicacao.
	 * @param tituloPublicacao tituloPublicacao a ser setado
	 */
	public void setTituloPublicacao(String tituloPublicacao) {
		this.tituloPublicacao = tituloPublicacao;
	}

	/**
	 * Retorna o corpoPublicacao.
	 * @return O atributo corpoPublicacao
	 */
	public String getCorpoPublicacao() {
		return corpoPublicacao;
	}

	/**
	 * Especifica o corpoPublicacao.
	 * @param corpoPublicacao corpoPublicacao a ser setado
	 */
	public void setCorpoPublicacao(String corpoPublicacao) {
		this.corpoPublicacao = corpoPublicacao;
	}
	
	/**
	 * Retorna o autorPublicacao.
	 * @return O atributo autorPublicacao
	 */
	public AutorDto getAutorPublicacao() {
		return autorPublicacao;
	}

	/**
	 * Especifica o autorPublicacao.
	 * @param autorPublicacao autorPublicacao a ser setado
	 */
	public void setAutorPublicacao(AutorDto autorPublicacao) {
		this.autorPublicacao = autorPublicacao;
	}

	/**
	 * Retorna o comentarios.
	 * @return O atributo comentarios
	 */
	public List<ComentarioDto> getComentarios() {
		return comentarios;
	}

	/**
	 * Especifica o comentarios.
	 * @param comentarios comentarios a ser setado
	 */
	public void setComentarios(List<ComentarioDto> comentarios) {
		this.comentarios = comentarios;
	}
	
	/*
	 * Metodo implementado para que o objeto seja comparavel apenas pelo id
	 */
	@Override
	public int hashCode() {
		return Objects.hash(idPublicacao);
	}

	/*
	 * Metodo implementado para que o objeto seja comparavel apenas pelo id
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Publicacao other = (Publicacao) obj;
		return Objects.equals(idPublicacao, other.idPublicacao);
	}
	
}
