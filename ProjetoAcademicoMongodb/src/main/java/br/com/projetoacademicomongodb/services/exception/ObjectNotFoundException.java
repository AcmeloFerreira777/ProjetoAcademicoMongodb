/**
 *
 */
package br.com.projetoacademicomongodb.services.exception;

/**
 * Classe responsável em tratar exceção caso o id seja incorreto
 * @author ac.meloferreira
 *
 */
public class ObjectNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public ObjectNotFoundException(String msg) {
		super(msg);
	}
	
}
