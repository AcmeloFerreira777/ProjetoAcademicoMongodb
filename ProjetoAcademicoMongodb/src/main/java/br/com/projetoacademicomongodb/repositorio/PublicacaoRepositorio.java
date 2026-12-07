/**
 *
 */
package br.com.projetoacademicomongodb.repositorio;

import java.util.Date;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import br.com.projetoacademicomongodb.dominio.Publicacao;


/**
 * Interface responsável em obter as informacoes da publicação 
 * @author ac.meloferreira
 */
@Repository
public interface PublicacaoRepositorio extends MongoRepository<Publicacao, String>{

	@Query("{ 'tituloPublicacao': { $regex: ?0, $options: 'i' } }")
	List<Publicacao> pesquisarTitulo(String text);
	
	List<Publicacao> findByTituloPublicacaoContainingIgnoreCase(String texto);
	
	@Query("{ $and: [ { dataPublicacao: { $gte: ?1 } }, { dataPublicacao: { $lte: ?2 } }, "
		     + "{ $or: [ { 'tituloPublicacao': { $regex: ?0, $options: 'i' } }, "
		     + "{ 'corpoPublicacao': { $regex: ?0, $options: 'i' } }, "
		     + "{ 'comentarios.textoComentario': { $regex: ?0, $options: 'i' } } ] } ] }")
		List<Publicacao> consultaCompleta(String texto, Date dataMinima, Date dataMaxima);
}
