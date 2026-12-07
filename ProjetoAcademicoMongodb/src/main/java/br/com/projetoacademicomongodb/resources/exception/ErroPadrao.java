/**
 *
 */
package br.com.projetoacademicomongodb.resources.exception;

import java.io.Serializable;

/**
 * Classe responsável em tratar exceção caso o id seja incorreto (status 404 - nao encontrado)
 * @author ac.meloferreira
 *
 */
public class ErroPadrao implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long carimboDataHora;
	private Integer status;
	private String erro;
	private String mensagem;
	private String caminho;
	
	/*
	 * Construtor padrão
	 */
	public ErroPadrao() {
		super();
	}

	/*
	 * Construtor com parametros
	 */
	public ErroPadrao(Long carimboDataHora, Integer status, String erro, String mensagem, String caminho) {
		super();
		this.carimboDataHora = carimboDataHora;
		this.status = status;
		this.erro = erro;
		this.mensagem = mensagem;
		this.caminho = caminho;
	}

	/**
	 * Retorna o carimboDataHora.
	 * @return O atributo carimboDataHora
	 */
	public Long getCarimboDataHora() {
		return carimboDataHora;
	}

	/**
	 * Especifica o carimboDataHora.
	 * @param carimboDataHora carimboDataHora a ser setado
	 */
	public void setCarimboDataHora(Long carimboDataHora) {
		this.carimboDataHora = carimboDataHora;
	}

	/**
	 * Retorna o status.
	 * @return O atributo status
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * Especifica o status.
	 * @param status status a ser setado
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * Retorna o erro.
	 * @return O atributo erro
	 */
	public String getErro() {
		return erro;
	}

	/**
	 * Especifica o erro.
	 * @param erro erro a ser setado
	 */
	public void setErro(String erro) {
		this.erro = erro;
	}

	/**
	 * Retorna o mensagem.
	 * @return O atributo mensagem
	 */
	public String getMensagem() {
		return mensagem;
	}

	/**
	 * Especifica o mensagem.
	 * @param mensagem mensagem a ser setado
	 */
	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}

	/**
	 * Retorna o caminho.
	 * @return O atributo caminho
	 */
	public String getCaminho() {
		return caminho;
	}

	/**
	 * Especifica o caminho.
	 * @param caminho caminho a ser setado
	 */
	public void setCaminho(String caminho) {
		this.caminho = caminho;
	}
	
}
