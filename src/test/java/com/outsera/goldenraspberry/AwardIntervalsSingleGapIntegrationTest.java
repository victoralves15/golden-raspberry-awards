package com.outsera.goldenraspberry;

import com.outsera.goldenraspberry.award.ProducerInterval;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@TestPropertySource(properties = "awards.csv-location=classpath:datasets/movielist-single-gap.csv")
class AwardIntervalsSingleGapIntegrationTest extends AwardsIntegrationTestSupport {

	@Test
	@DisplayName("quando existe um único intervalo, ele é ao mesmo tempo o mínimo e o máximo")
	void singleGapIsBothMinAndMax() {
		var body = intervals();
		ProducerInterval onlyGap = new ProducerInterval("Only Producer", 5, 2000, 2005);
		assertThat(body.min()).containsExactly(onlyGap);
		assertThat(body.max()).containsExactly(onlyGap);
	}

}
