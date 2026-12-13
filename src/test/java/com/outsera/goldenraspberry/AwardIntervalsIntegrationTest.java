package com.outsera.goldenraspberry;

import com.outsera.goldenraspberry.award.AwardIntervalsResponse;
import com.outsera.goldenraspberry.award.ProducerInterval;
import com.outsera.goldenraspberry.movie.MovieResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class AwardIntervalsIntegrationTest extends AwardsIntegrationTestSupport {

	private static final int PROPOSAL_MOVIE_COUNT = 206;

	@Test
	@DisplayName("retorna o menor e o maior intervalo do CSV da proposta")
	void returnsMinAndMaxIntervalsFromProposalCsv() {
		String raw = client.get()
				.uri("/api/producers/award-intervals")
				.exchange()
				.expectStatus().isOk()
				.expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
				.expectBody(String.class)
				.returnResult()
				.getResponseBody();
		assertThat(raw).contains(
				"\"min\"",
				"\"max\"",
				"\"producer\"",
				"\"interval\"",
				"\"previousWin\"",
				"\"followingWin\"");

		AwardIntervalsResponse body = intervals();
		assertThat(body.min()).containsExactly(new ProducerInterval("Joel Silver", 1, 1990, 1991));
		assertThat(body.max()).containsExactly(new ProducerInterval("Matthew Vaughn", 13, 2002, 2015));
	}

	@Test
	@DisplayName("carrega indicados e vencedores do CSV e separa produtores")
	void loadsNomineesAndSplitsProducers() {
		MovieResponse[] movies = client.get()
				.uri("/api/movies")
				.exchange()
				.expectStatus().isOk()
				.expectBody(MovieResponse[].class)
				.returnResult()
				.getResponseBody();
		assertThat(movies).hasSize(PROPOSAL_MOVIE_COUNT);
		assertThat(movies[0].title()).isEqualTo("Can't Stop the Music");
		assertThat(movies[0].year()).isEqualTo(1980);
		assertThat(movies[0].winner()).isTrue();

		MovieResponse cruising = movie(movies, "Cruising");
		assertThat(cruising.winner()).isFalse();
		assertThat(cruising.studios()).isEqualTo("Lorimar Productions, United Artists");
		assertThat(cruising.producers()).containsExactly("Jerry Weintraub");

		MovieResponse cherryMoon = movie(movies, "Under the Cherry Moon");
		assertThat(cherryMoon.winner()).isTrue();
		assertThat(cherryMoon.producers()).containsExactly("Bob Cavallo", "Joe Ruffalo", "Steve Fargnoli");

		MovieResponse cats = movie(movies, "Cats");
		assertThat(cats.producers()).containsExactly(
				"Debra Hayward",
				"Tim Bevan",
				"Eric Fellner",
				"Tom Hooper");

		MovieResponse byId = client.get()
				.uri("/api/movies/{id}", cats.id())
				.exchange()
				.expectStatus().isOk()
				.expectBody(MovieResponse.class)
				.returnResult()
				.getResponseBody();
		assertThat(byId.title()).isEqualTo("Cats");
	}

	@Test
	@DisplayName("filtra vencedores e responde 404 ou 400 quando a requisição é inválida")
	void filtersWinnersAndReportsClientErrors() {
		MovieResponse[] winners = client.get()
				.uri("/api/movies?winner=true")
				.exchange()
				.expectStatus().isOk()
				.expectBody(MovieResponse[].class)
				.returnResult()
				.getResponseBody();
		assertThat(winners).isNotEmpty().allMatch(MovieResponse::winner);
		assertThat(winners).anyMatch(movie -> movie.title().equals("Can't Stop the Music"));
		assertThat(winners).noneMatch(movie -> movie.title().equals("Cruising"));

		client.get()
				.uri("/api/movies/999999")
				.exchange()
				.expectStatus().isNotFound()
				.expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON);

		client.get()
				.uri("/api/movies?winner=maybe")
				.exchange()
				.expectStatus().isBadRequest();

		String health = client.get()
				.uri("/actuator/health")
				.exchange()
				.expectStatus().isOk()
				.expectBody(String.class)
				.returnResult()
				.getResponseBody();
		assertThat(health).contains("UP");
	}

	private static MovieResponse movie(MovieResponse[] movies, String title) {
		return Arrays.stream(movies)
				.filter(movie -> movie.title().equals(title))
				.findFirst()
				.orElseThrow();
	}

}
