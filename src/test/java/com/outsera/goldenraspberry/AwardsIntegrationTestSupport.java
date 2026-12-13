package com.outsera.goldenraspberry;

import com.outsera.goldenraspberry.award.AwardIntervalsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
abstract class AwardsIntegrationTestSupport {

	@Autowired
	protected RestTestClient client;

	@DynamicPropertySource
	static void isolateDatabase(DynamicPropertyRegistry registry) {
		String databaseName = "awards" + UUID.randomUUID().toString().replace("-", "");
		String url = "jdbc:h2:mem:" + databaseName + ";DB_CLOSE_DELAY=-1";
		registry.add("spring.datasource.url", () -> url);
	}

	protected AwardIntervalsResponse intervals() {
		AwardIntervalsResponse body = client.get()
				.uri("/api/producers/award-intervals")
				.exchange()
				.expectStatus().isOk()
				.expectHeader().contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
				.expectBody(AwardIntervalsResponse.class)
				.returnResult()
				.getResponseBody();
		assertThat(body).isNotNull();
		return body;
	}

}
