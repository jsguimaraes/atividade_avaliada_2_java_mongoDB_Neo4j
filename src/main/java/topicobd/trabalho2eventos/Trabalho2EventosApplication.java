package topicobd.trabalho2eventos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.neo4j.repository.config.EnableNeo4jRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableNeo4jRepositories
@EnableTransactionManagement
public class Trabalho2EventosApplication {

	public static void main(String[] args) {
		SpringApplication.run(Trabalho2EventosApplication.class, args);
	}

}
