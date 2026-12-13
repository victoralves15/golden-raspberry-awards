package com.outsera.goldenraspberry.movie;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/movies", produces = MediaType.APPLICATION_JSON_VALUE)
public class MovieController {

	private final MovieQueryService movieQueryService;

	public MovieController(MovieQueryService movieQueryService) {
		this.movieQueryService = movieQueryService;
	}

	@GetMapping
	public ResponseEntity<List<MovieResponse>> list(@RequestParam(name = "winner", required = false) Boolean winner) {
		return ResponseEntity.ok(movieQueryService.list(winner));
	}

	@GetMapping("/{id}")
	public ResponseEntity<MovieResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(movieQueryService.getById(id));
	}

}
