package com.outsera.goldenraspberry.movie;

import java.util.LinkedHashSet;
import java.util.List;

public final class ProducerNames {

	private ProducerNames() {
	}

	public static List<String> split(String raw) {
		if (raw == null || raw.isBlank()) {
			return List.of();
		}
		String normalized = raw.replaceAll("(?i)\\s+and\\s+", ",");
		LinkedHashSet<String> names = new LinkedHashSet<>();
		for (String part : normalized.split(",")) {
			String name = part.trim();
			if (!name.isEmpty() && !name.equalsIgnoreCase("and")) {
				names.add(name);
			}
		}
		return List.copyOf(names);
	}

}
