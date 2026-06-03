package Org.Toets.component;

import Org.Toets.Model.Sport;
import Org.Toets.Repository.DbInitializer;
import Org.Toets.Repository.SportRepository;
import Org.Toets.Repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
@Sql("classpath:schema.sql")
public class SportTestHttp {

    private WebTestClient client;
    private SportRepository sportRepository;
    private UserRepository userRepository;
    private DbInitializer dbInitializer;
    @Autowired
    private WebTestClient webTestClient;

    @Autowired
    public SportTestHttp(WebTestClient client, SportRepository sportRepository,UserRepository userRepository, DbInitializer dbInitializer){
        this.client = client;
        this.sportRepository = sportRepository;
        this.userRepository =userRepository;
        this.dbInitializer = dbInitializer;
    }

    @BeforeEach
    public void setUp(){
        dbInitializer.initialize();
    }


    @Test
    public void givenAllSportsBack_whenSportsExist_thenAllSportsAreReturned() {
        webTestClient.get()
                .uri("/sports")        // voor alle sporten
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Sport.class)
                .hasSize(3);
    }
    @Test
    public void givenGetSportsByPrice_whenSportsExist_thenSportsAreReturned() {
        webTestClient.get()
                .uri("/sports/150")    // voor sporten op prijs
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Sport.class)
                .hasSize(1);
    }
}
