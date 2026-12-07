/**
 *
 */
package br.com.projetoacademicomongodb.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * Classe responsável em obter as informacoes do comentário
 * @author ac.meloferreira
 *
 */
public class ComentarioDto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String textoComentario;
	private Date dataComentario;
	private AutorDto autor;
	
	/*
	 * Construtor padrão
	 */
	public ComentarioDto() {
		super();
	}

	/*
	 * Construtor com parametros
	 */
	public ComentarioDto(String textoComentario, Date dataComentario, AutorDto autor) {
		super();
		this.textoComentario = textoComentario;
		this.dataComentario = dataComentario;
		this.autor = autor;
	}

	/**
	 * Retorna o textoComentario.
	 * @return O atributo textoComentario
	 */
	public String getTextoComentario() {
		return textoComentario;
	}

	/**
	 * Especifica o textoComentario.
	 * @param textoComentario textoComentario a ser setado
	 */
	public void setTextoComentario(String textoComentario) {
		this.textoComentario = textoComentario;
	}

	/**
	 * Retorna o dataComentario.
	 * @return O atributo dataComentario
	 */
	public Date getDataComentario() {
		return dataComentario;
	}

	/**
	 * Especifica o dataComentario.
	 * @param dataComentario dataComentario a ser setado
	 */
	public void setDataComentario(Date dataComentario) {
		this.dataComentario = dataComentario;
	}

	/**
	 * Retorna o autor.
	 * @return O atributo autor
	 */
	public AutorDto getAutor() {
		return autor;
	}

	/**
	 * Especifica o autor.
	 * @param autor autor a ser setado
	 */
	public void setAutor(AutorDto autor) {
		this.autor = autor;
	}
	
}
