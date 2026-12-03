package de.coeins.aoc2025;

class Day3 implements de.coeins.aoc2023.Day<Long> {
	@Override
	public Long task1(String[] in) {
		long sum = 0L;
		int zero = '0';
		for (String l : in) {
			int firstdigit = 0;
			int firstpos = 0;
			for (int i = 0; i < l.length() - 1; i++) {
				int d = l.charAt(i) - zero;
				if (d > firstdigit) {
					firstdigit = d;
					firstpos = i;
				}
			}
			int lastdigit = 0;
			for (int i = firstpos + 1; i < l.length(); i++) {
				int d = l.charAt(i) - zero;
				if (d > lastdigit) {
					lastdigit = d;
				}
			}
			int max = firstdigit * 10 + lastdigit;
			log(l, firstdigit, lastdigit, max);
			sum += max;
		}
		return sum;
	}

	@Override
	public Long task2(String[] in) {
		long sum = 0L;
		int zero = '0';
		for (String l : in) {
			int previouspos = 0;
			long currentmax = 0L;
			for (int j = 11; j >= 0; j--) {
				int digit = 0;
				int pos = 0;
				for (int i = previouspos; i < l.length() - j; i++) {
					int d = l.charAt(i) - zero;
					if (d > digit) {
						digit = d;
						pos = i;
					}
				}
				currentmax += (long) (digit * Math.pow(10, j));
				previouspos = pos + 1;
			}
			log(l, currentmax);
			sum += currentmax;
		}
		return sum;
	}
}
