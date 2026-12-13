package com.outsera.goldenraspberry.award;

import java.util.List;

public record AwardIntervalsResponse(
		List<ProducerInterval> min,
		List<ProducerInterval> max
) {
}
