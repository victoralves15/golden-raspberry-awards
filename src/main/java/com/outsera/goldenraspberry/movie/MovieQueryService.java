package com.outsera.goldenraspberry.movie;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class MovieQueryService {

	private static final Comparator<Movie> BY_YEAR_AND_TITLE = Comparator
			.comparingInt(Movie::getReleaseYear)
			.thenComparing(Movie::getTitle, String.CASE_INSENSITIVE_ORDER);

	private final MovieRepository movieRepository;

	public MovieQueryService(MovieRepository movieRepository) {
		this.movieRepository = movieRepository;
	}

	public List<MovieResponse> list(Boolean winner) {
		List<Movie> movies = winner == null
				? movieRepository.findAll()
				: movieRepository.findByWinner(winner);
		return movies.stream()
				.sorted(BY_YEAR_AND_TITLE)
				.map(this::toResponse)
				.toList();
	}

	public MovieResponse getById(Long id) {
		return movieRepository.findById(id)
				.map(this::toResponse)
				.orElseThrow(() -> new MovieNotFoundException(id));
	}

	private MovieResponse toResponse(Movie movie) {
		List<String> producers = movie.getProducers().stream()
				.map(MovieProducer::getName)
				.toList();
		return new MovieResponse(
				movie.getId(),
				movie.getReleaseYear(),
				movie.getTitle(),
				movie.getStudios(),
				producers,
				movie.isWinner());
	}

}
