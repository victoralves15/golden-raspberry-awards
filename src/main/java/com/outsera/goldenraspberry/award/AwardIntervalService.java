package com.outsera.goldenraspberry.award;

import com.outsera.goldenraspberry.movie.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AwardIntervalService {

	private final MovieRepository movieRepository;

	public AwardIntervalService(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	public AwardIntervalsResponse getIntervals() {
		return AwardIntervalCalculator.calculate(movieRepository.findWinnerYears());
	}

}
