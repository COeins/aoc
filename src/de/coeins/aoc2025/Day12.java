package de.coeins.aoc2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Day12 implements de.coeins.aoc2023.Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		List<Integer> presents = List.of(6, 7, 5, 7, 7, 7);
		int no = 0;
		int maybe = 0;
		for (int i = 30; i < in.length; i++) {
			Integer[] s = Arrays.stream(in[i].split("[x: ]+")).map(Integer::parseInt).toArray(Integer[]::new);
			int size = s[0] * s[1];
			int required = 0;
			for (int j = 0; j < presents.size(); j++)
				required += presents.get(j) * s[2 + j];
			log(s[0], "*", s[1], size, required);
			if (size < required)
				no++;
			else
				maybe++;
		}
		log("total:", no + maybe, "no:", no, "maybe:", maybe);
		return maybe;
	}

	@Override
	public Integer task2(String[] in) {
		return 0;
	}
//
//	static class Present() {
//		Set<int[][]> variants;
//
//		Present(int[][] main) {
//			this.variants = new HashSet<>();
//			this.variants.add(main);
//
//			int[][] mirror = new int[main.length][main[0].length];
//			for (int i = 0; i < main.length; i++) {
//				mirror[i] = reverse(main[i]);
//			}
//		}
//	}
//
//	static int[] reverse(int[] in) {
//		int[] out = new int[in.length];
//		for (int i = 1; i <= in.length; i++) {
//			out[in.length - i] = in[i - 1];
//		}
//		return out;
//	}
//
//	static int[][] rotate(int[][] in) {
//		int[] out = new int[in.length];
//		for (int i = 1; i <= in.length; i++) {
//			out[in.length - i] = in[i - 1];
//		}
//		return out;
//	}
}
