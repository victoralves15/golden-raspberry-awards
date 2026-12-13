package com.outsera.goldenraspberry;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@TestPropertySource(properties = "awards.csv-location=classpath:datasets/movielist-no-pair.csv")
class AwardIntervalsNoPairIntegrationTest extends AwardsIntegrationTestSupport {

	@Test
	@DisplayName("retorna listas vazias quando ninguém tem dois prêmios")
	void returnsEmptyListsWhenNobodyWonTwice() {
		var body = intervals();
		assertThat(body.min()).isEmpty();
		assertThat(body.max()).isEmpty();
	}

}
