package com.outsera.goldenraspberry.movie;

import com.outsera.goldenraspberry.award.ProducerWin;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {

	@Override
	@EntityGraph(attributePaths = "producers")
	List<Movie> findAll();

	@Override
	@EntityGraph(attributePaths = "producers")
	Optional<Movie> findById(Long id);

	@EntityGraph(attributePaths = "producers")
	List<Movie> findByWinner(boolean winner);

	@Query("""
			SELECT new com.outsera.goldenraspberry.award.ProducerWin(mp.name, m.releaseYear)
			FROM MovieProducer mp
			JOIN mp.movie m
			WHERE m.winner = true
			ORDER BY mp.name, m.releaseYear
			""")
	List<ProducerWin> findWinnerYears();

}
