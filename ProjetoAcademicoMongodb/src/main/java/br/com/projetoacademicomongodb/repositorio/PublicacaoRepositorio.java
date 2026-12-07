/**
 *
 */
package br.com.projetoacademicomongodb.repositorio;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.projetoacademicomongodb.dominio.Publicacao;
import java.util.List;


/**
 * Interface responsável em obter as informacoes da publicação 
 * @author ac.meloferreira
 */
@Repository
public interface PublicacaoRepositorio extends MongoRepository<Publicacao, String>{

	@Query("{ 'tituloPublicacao': { $regex: ?0, $options: 'i' } }")
	List<Publicacao> pesquisarTitulo(String text);
	
	List<Publicacao> findByTituloPublicacaoContainingIgnoreCase(String texto);
}
