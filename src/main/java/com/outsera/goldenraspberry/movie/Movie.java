package com.outsera.goldenraspberry.movie;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movie", indexes = @Index(name = "idx_movie_winner", columnList = "winner"))
public class Movie {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "release_year", nullable = false)
	private int releaseYear;

	@Column(nullable = false, length = 500)
	private String title;

	@Column(nullable = false, length = 500)
	private String studios;

	@Column(nullable = false)
	private boolean winner;

	@OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("id ASC")
	private List<MovieProducer> producers = new ArrayList<>();

	protected Movie() {
	}

	public Movie(int releaseYear, String title, String studios, boolean winner) {
		this.releaseYear = releaseYear;
		this.title = title;
		this.studios = studios;
		this.winner = winner;
	}

	public void addProducer(String name) {
		producers.add(new MovieProducer(this, name));
	}

	public Long getId() {
		return id;
	}

	public int getReleaseYear() {
		return releaseYear;
	}

	public String getTitle() {
		return title;
	}

	public String getStudios() {
		return studios;
	}

	public boolean isWinner() {
		return winner;
	}

	public List<MovieProducer> getProducers() {
		return producers;
	}

}
