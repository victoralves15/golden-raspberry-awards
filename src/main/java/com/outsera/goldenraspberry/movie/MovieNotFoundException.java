package com.outsera.goldenraspberry.movie;

public class MovieNotFoundException extends RuntimeException {

	public MovieNotFoundException(Long id) {
		super("Filme não encontrado: " + id);
	}

}
