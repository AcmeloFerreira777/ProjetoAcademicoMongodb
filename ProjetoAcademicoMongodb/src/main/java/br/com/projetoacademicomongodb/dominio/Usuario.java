/**
 *
 */
package br.com.projetoacademicomongodb.dominio;

import java.io.Serializable;
import java.util.Objects;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Classe responsável em conter os dados do usuário
 * @author ac.meloferreira
 *
 */
@Document(collection="usuario")
public class Usuario implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String idUsuario;
	private String nomeUsuario;
	private String emailUsuario;
	
	/*
	 * Construtor padrão
	 */
	public Usuario() {
		super();
	}

	/*
	 * Construtor padrão com os atributos como parametro
	 */
	public Usuario(String idUsuario, String nomeUsuario, String emailUsuario) {
		super();
		this.idUsuario = idUsuario;
		this.nomeUsuario = nomeUsuario;
		this.emailUsuario = emailUsuario;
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

	/*
	 * Metodo implementado para que o objeto seja comparavel apenas pelo id
	 */
	@Override
	public int hashCode() {
		return Objects.hash(idUsuario);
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
		Usuario other = (Usuario) obj;
		return Objects.equals(idUsuario, other.idUsuario);
	}

}
