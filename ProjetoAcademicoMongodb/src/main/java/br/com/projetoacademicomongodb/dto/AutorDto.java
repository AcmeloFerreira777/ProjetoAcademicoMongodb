/**
 *
 */
package br.com.projetoacademicomongodb.dto;

import java.io.Serializable;

import br.com.projetoacademicomongodb.dominio.Usuario;

/**
 * Classe responsável em obter as informacoes do autor da publicação ou do comentário
 * @author ac.meloferreira
 *
 */
public class AutorDto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String idAutor;
	private String nomeAutor;
	
	/*
	 * Construtor padrão
	 */
	public AutorDto() {
		super();
	}
	
	public AutorDto (Usuario obj) {
		idAutor = obj.getIdUsuario();
		nomeAutor = obj.getNomeUsuario();
	}

	/**
	 * Retorna o idAutor.
	 * @return O atributo idAutor
	 */
	public String getIdAutor() {
		return idAutor;
	}

	/**
	 * Especifica o idAutor.
	 * @param idAutor idAutor a ser setado
	 */
	public void setIdAutor(String idAutor) {
		this.idAutor = idAutor;
	}

	/**
	 * Retorna o nomeAutor.
	 * @return O atributo nomeAutor
	 */
	public String getNomeAutor() {
		return nomeAutor;
	}

	/**
	 * Especifica o nomeAutor.
	 * @param nomeAutor nomeAutor a ser setado
	 */
	public void setNomeAutor(String nomeAutor) {
		this.nomeAutor = nomeAutor;
	}
	
}
