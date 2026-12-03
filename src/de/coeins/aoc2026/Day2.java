package de.coeins.aoc2026;

import de.coeins.aoc2023.Day;
import de.coeins.aoc2023.MathUtils;

public class Day2 implements Day<Integer> {
	static String colormap = "roygbv";

	@Override
	public Integer task1(String[] in) {
		int steps = 0;
		int last = 0;
		for (char c : in[0].toCharArray()) {
			int next = colormap.indexOf(c);
			if (next > last) {
				steps += next - last;
				last = next;
			} else {
				steps += 6 + next - last;
				last = next;
			}
		}
		return steps;
	}

	@Override
	public Integer task2(String[] in) {
		int steps = 0;
		int last = 0;
		for (int i : new int[] { 0, 5, 4, 3, 2, 1 }) {
			int instructions = in[0].replaceAll("[^" + colormap.charAt(i) + "]", "").length();
			if (instructions > 0) {
				int compensation = MathUtils.mod(last - i, 6);
				steps += instructions * 6 - compensation;
				last = i;
			}
		}
		return steps;
	}
}
