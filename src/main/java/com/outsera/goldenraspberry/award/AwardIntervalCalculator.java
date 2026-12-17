package com.outsera.goldenraspberry.award;

import java.util.ArrayList;
import java.util.List;

public final class AwardIntervalCalculator {

	private AwardIntervalCalculator() {
	}

	public static AwardIntervalsResponse calculate(List<ProducerWin> wins) {
		List<ProducerInterval> minimums = new ArrayList<>();
		List<ProducerInterval> maximums = new ArrayList<>();
		int minimum = Integer.MAX_VALUE;
		int maximum = Integer.MIN_VALUE;
		String producer = null;
		int previousYear = 0;

		for (ProducerWin win : wins) {
			if (producer != null && producer.equals(win.producer())) {
				int interval = win.year() - previousYear;
				ProducerInterval gap = new ProducerInterval(producer, interval, previousYear, win.year());
				if (interval < minimum) {
					minimum = interval;
					minimums.clear();
					minimums.add(gap);
				} else if (interval == minimum) {
					minimums.add(gap);
				}
				if (interval > maximum) {
					maximum = interval;
					maximums.clear();
					maximums.add(gap);
				} else if (interval == maximum) {
					maximums.add(gap);
				}
			}
			producer = win.producer();
			previousYear = win.year();
		}

		return new AwardIntervalsResponse(List.copyOf(minimums), List.copyOf(maximums));
	}

}
