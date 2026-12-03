package de.coeins.aoc2025;

import java.util.Arrays;

class Day2 implements de.coeins.aoc2023.Day<Long> {

	long findDuplicateStrings(long rangeStart, long rangeEnd, int maxSteps) {
		long sum = 0;
		nextn:
		for (long n = rangeStart; n <= rangeEnd; n++) {
			String s = Long.toString(n);
			int l = s.length();

			nextStep:
			for (int steps = 2; steps <= maxSteps; steps++) {
				if (l % steps != 0)
					continue nextStep;

				String comp = s.substring(0, l / steps);
				for (int step = 1; step < steps; step++) {
					if (!comp.equals(s.substring(step * l / steps, (step + 1) * l / steps))) {
						// mismatch for this step size
						continue nextStep;
					}
				}
				// match
				sum += n;
				continue nextn;
			}
		}
		return sum;
	}

	@Override
	public Long task1(String[] in) {
		long sum = 0;
		for (String l : in[0].split(",")) {
			Long[] x = Arrays.stream(l.split("-")).map(Long::parseLong).toArray(Long[]::new);
			long duplSum = findDuplicateStrings(x[0], x[1], 2);
			log(x[0], "-", x[1], ":", duplSum);
			sum += duplSum;
		}
		return sum;
	}

	@Override
	public Long task2(String[] in) {
		long sum = 0;
		for (String l : in[0].split(",")) {
			Long[] x = Arrays.stream(l.split("-")).map(Long::parseLong).toArray(Long[]::new);
			int max = x[1].toString().length();
			long duplSum = findDuplicateStrings(x[0], x[1], max);
			log(x[0], "-", x[1], ":", duplSum);
			sum += duplSum;
		}

		return sum;
	}
}
