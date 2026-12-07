/**
 *
 */
package br.com.projetoacademicomongodb.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import br.com.projetoacademicomongodb.dominio.Usuario;

/**
 * Classe responsável em obter as informacoes do usuario 
 * @author ac.meloferreira
 *
 */
@JsonPropertyOrder({"idUsuario", "nomeUsuario", "emailUsuario"})
public class UsuarioDto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String idUsuario;
	private String nomeUsuario;
	private String emailUsuario;
	
	/*
	 * Construtor padrão
	 */
	public UsuarioDto() {
		super();
	}
	
	/*
	 * Construtor com parametro do tipo objeto Usuario
	 */
	public UsuarioDto(Usuario objeto) {
		idUsuario = objeto.getIdUsuario();
		nomeUsuario = objeto.getNomeUsuario();
		emailUsuario = objeto.getEmailUsuario();
	}

	/**
	 * Retorna o idUsuario.
	 * @return O atributo idUsuario
	 */
	public String getIdUsuario() {
		return idUsuario;
	}

	/**
	 * Especifica o idUsuario.
	 * @param idUsuario idUsuario a ser setado
	 */
	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}

	/**
	 * Retorna o nomeUsuario.
	 * @return O atributo nomeUsuario
	 */
	public String getNomeUsuario() {
		return nomeUsuario;
	}

	/**
	 * Especifica o nomeUsuario.
	 * @param nomeUsuario nomeUsuario a ser setado
	 */
	public void setNomeUsuario(String nomeUsuario) {
		this.nomeUsuario = nomeUsuario;
	}

	/**
	 * Retorna o emailUsuario.
	 * @return O atributo emailUsuario
	 */
	public String getEmailUsuario() {
		return emailUsuario;
	}

	/**
	 * Especifica o emailUsuario.
	 * @param emailUsuario emailUsuario a ser setado
	 */
	public void setEmailUsuario(String emailUsuario) {
		this.emailUsuario = emailUsuario;
	}
	
}
