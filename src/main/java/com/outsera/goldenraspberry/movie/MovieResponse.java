package com.outsera.goldenraspberry.movie;

import java.util.List;

public record MovieResponse(
		Long id,
		int year,
		String title,
		String studios,
		List<String> producers,
		boolean winner
) {
}
