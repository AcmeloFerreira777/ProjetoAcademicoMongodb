/**
 *
 */
package br.com.projetoacademicomongodb.repositorio;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.projetoacademicomongodb.dominio.Usuario;

/**
 * Interface responsável em obter as informacoes do usuario 
 * @author ac.meloferreira
 */
@Repository
public interface UsuarioRepositorio extends MongoRepository<Usuario, String>{
	
}
