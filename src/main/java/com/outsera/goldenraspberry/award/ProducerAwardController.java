package com.outsera.goldenraspberry.award;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/producers", produces = MediaType.APPLICATION_JSON_VALUE)
public class ProducerAwardController {

	private final AwardIntervalService awardIntervalService;

	public ProducerAwardController(AwardIntervalService awardIntervalService) {
		this.awardIntervalService = awardIntervalService;
	}

	@GetMapping("/award-intervals")
	public ResponseEntity<AwardIntervalsResponse> awardIntervals() {
		return ResponseEntity.ok(awardIntervalService.getIntervals());
	}

}
