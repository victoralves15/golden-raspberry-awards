package com.outsera.goldenraspberry.award;

public record ProducerInterval(
		String producer,
		int interval,
		int previousWin,
		int followingWin
) {
}
