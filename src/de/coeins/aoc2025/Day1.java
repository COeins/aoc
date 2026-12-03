package de.coeins.aoc2025;

import de.coeins.aoc2023.MathUtils;

class Day1 implements de.coeins.aoc2023.Day {
	@Override
	public Object task1(String[] in) {
		int pos = 50;
		int count = 0;
		for (String l : in) {
			int dir = l.charAt(0) == 'R' ? 1 : -1;
			int dist = Integer.parseInt(l.substring(1));
			pos = MathUtils.mod(pos + dir * dist, 100);
			if (pos == 0)
				count++;
		}

		return count;
	}

	@Override
	public Object task2(String[] in) {
		int pos = 50;
		int count = 0;
		for (String l : in) {
			int lowerlimit = pos == 0 ? -100 : 0;
			int dir = l.charAt(0) == 'R' ? 1 : -1;
			int dist = Integer.parseInt(l.substring(1));
			int clicks = 0;
			pos = pos + dir * dist;
			if (pos >= 100) {
				clicks = pos / 100;
			}
			if (pos <= lowerlimit) {

				clicks = (-pos + 100 + lowerlimit) / 100;
			}
			count += clicks;
			pos = MathUtils.mod(pos, 100);
			log(l, " => ", pos, clicks);
		}

		return count;
	}
}
