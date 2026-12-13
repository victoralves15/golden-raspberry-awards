package com.outsera.goldenraspberry.award;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AwardIntervalCalculator {

	private static final Comparator<ProducerInterval> ORDER = Comparator
			.comparing(ProducerInterval::producer, String.CASE_INSENSITIVE_ORDER)
			.thenComparingInt(ProducerInterval::previousWin)
			.thenComparingInt(ProducerInterval::followingWin);

	private AwardIntervalCalculator() {
	}

	public static AwardIntervalsResponse calculate(List<ProducerWin> wins) {
		Map<String, List<Integer>> yearsByProducer = new LinkedHashMap<>();
		for (ProducerWin win : wins) {
			yearsByProducer.computeIfAbsent(win.producer(), ignored -> new ArrayList<>()).add(win.year());
		}

		List<ProducerInterval> intervals = new ArrayList<>();
		for (Map.Entry<String, List<Integer>> entry : yearsByProducer.entrySet()) {
			List<Integer> years = entry.getValue();
			years.sort(Comparator.naturalOrder());
			for (int index = 1; index < years.size(); index++) {
				int previousWin = years.get(index - 1);
				int followingWin = years.get(index);
				intervals.add(new ProducerInterval(
						entry.getKey(),
						followingWin - previousWin,
						previousWin,
						followingWin));
			}
		}

		if (intervals.isEmpty()) {
			return new AwardIntervalsResponse(List.of(), List.of());
		}

		int minimum = intervals.stream().mapToInt(ProducerInterval::interval).min().orElseThrow();
		int maximum = intervals.stream().mapToInt(ProducerInterval::interval).max().orElseThrow();
		return new AwardIntervalsResponse(matching(intervals, minimum), matching(intervals, maximum));
	}

	private static List<ProducerInterval> matching(List<ProducerInterval> intervals, int target) {
		return intervals.stream()
				.filter(interval -> interval.interval() == target)
				.sorted(ORDER)
				.toList();
	}

}
