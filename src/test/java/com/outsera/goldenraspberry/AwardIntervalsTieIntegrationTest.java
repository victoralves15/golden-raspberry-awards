package com.outsera.goldenraspberry;

import com.outsera.goldenraspberry.award.ProducerInterval;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@TestPropertySource(properties = "awards.csv-location=classpath:datasets/movielist-tie.csv")
class AwardIntervalsTieIntegrationTest extends AwardsIntegrationTestSupport {

	@Test
	@DisplayName("inclui todos os pares consecutivos empatados e ignora quem não venceu duas vezes")
	void returnsEveryTiedConsecutivePair() {
		var body = intervals();
		assertThat(body.min()).containsExactly(
				new ProducerInterval("Producer 1", 1, 2008, 2009),
				new ProducerInterval("Producer 1", 1, 2009, 2010),
				new ProducerInterval("Producer 2", 1, 2018, 2019));
		assertThat(body.max()).containsExactly(
				new ProducerInterval("Producer 3", 99, 1900, 1999),
				new ProducerInterval("Producer 4", 99, 2000, 2099));
	}

}
