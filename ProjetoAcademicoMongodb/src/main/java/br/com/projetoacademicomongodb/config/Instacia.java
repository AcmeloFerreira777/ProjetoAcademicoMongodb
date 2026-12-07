/**
 *
 */
package br.com.projetoacademicomongodb.config;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import br.com.projetoacademicomongodb.dominio.Publicacao;
import br.com.projetoacademicomongodb.dominio.Usuario;
import br.com.projetoacademicomongodb.dto.AutorDto;
import br.com.projetoacademicomongodb.repositorio.PublicacaoRepositorio;
import br.com.projetoacademicomongodb.repositorio.UsuarioRepositorio;

/**
 * Classe responsável em fazer a operacao de instanciacao da base de dados
 * @author ac.meloferreira
 *
 */
@Configuration
public class Instacia implements CommandLineRunner{

	@Autowired
	private UsuarioRepositorio usuarioRepositorio;
	
	@Autowired
	private PublicacaoRepositorio publicacaoRepositorio;
	
	@Override
	public void run(String... args) throws Exception {
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
		
		usuarioRepositorio.deleteAll();
		publicacaoRepositorio.deleteAll();
		
		Usuario maria = new Usuario(null, "Maria Brown", "maria@gmail.com");
		Usuario alex = new Usuario(null, "Alex Green", "alex@gmail.com");
		Usuario bob = new Usuario(null, "Bob Grey", "bob@gmail.com");
		
		usuarioRepositorio.saveAll(Arrays.asList(maria, alex, bob));
		
		Publicacao publicacaoUm = new Publicacao(null, sdf.parse("21/03/2018"), "Patiu viagem", "Vou viajar para São Paulo. Abraços!", new AutorDto(maria));
		Publicacao publicacaoDois = new Publicacao(null, sdf.parse("23/03/2018"), "Bom dia", "Acordei feliz hoje!", new AutorDto(maria));
		
		publicacaoRepositorio.saveAll(Arrays.asList(publicacaoUm, publicacaoDois));
		
		maria.getPublicacoes().addAll(Arrays.asList(publicacaoUm, publicacaoDois));
		usuarioRepositorio.save(maria);
	}

}
