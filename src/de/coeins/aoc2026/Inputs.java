package de.coeins.aoc2026;

import java.util.HashMap;
import java.util.Map;

import de.coeins.aoc2023.Day;

public class Inputs {
	public static Map<Integer, Day> days = new HashMap<>();
	public static Map<Integer, String[]> tasks = new HashMap<>();
	public static Map<Integer, Object[]> solutionsTask1 = new HashMap<>();
	public static Map<Integer, Object[]> solutionsTask2 = new HashMap<>();

	static {
		{
			days.put(1, new Day1());
			solutionsTask1.put(1, new Integer[] { -1 });
			solutionsTask2.put(1, new Integer[] { -1 });
			tasks.put(1, new String[] {
					LargeInputs.DAY1 });
		} // 1
		{
			days.put(2, new Day2());
			solutionsTask1.put(2, new Integer[] { 11, 30, 35, -1, -1, -1, -1, 3527 });
			solutionsTask2.put(2, new Integer[] { -1, -1, -1, 32, 33, 55, 103, 5851 });
			tasks.put(2, new String[] {
					"roygbv", "vbgyor", "vvvvvv", "rybryb", "vrvbvg", "groovyyoyo", "roygbvroygbvroygbv", LargeInputs.DAY2 });
		} // 2
		{
			days.put(3, new Day3());
			solutionsTask1.put(3, new Integer[] { 1, 1, 2, 30, 0, 5, 1, 336});
			solutionsTask2.put(3, new Integer[] { 1, 5, 3, 50, 1, 6, 5, 1548 });
			tasks.put(3, new String[] {
					"#...#\n" +
							".....\n" +
							".....\n" +
							".....\n" +
							"#...#",
					"#.###\n" +
							".##.#\n" +
							"##.##\n" +
							".#.#.\n" +
							".##.#",
					".##..\n" +
							".##.#\n" +
							".....\n" +
							"#.##.\n" +
							"..##.",
					"#####\n" +
							"#####\n" +
							"#####\n" +
							"#####\n" +
							"#####\n",
					".#...\n" +
							"....#\n" +
							".....\n" +
							"#....\n" +
							"...#.",
					"#..#..#\n" +
							".......\n" +
							".......\n" +
							"#..#..#\n" +
							".......\n" +
							".......\n" +
							"#..#..#",
					"#.###\n" +
							".##.#\n" +
							"##.##\n" +
							".#.#.\n" +
							".##.#",
					LargeInputs.DAY3 });
		} // 3
		{
			days.put(4, new Day4());
			solutionsTask1.put(4, new Integer[] { 16, -1, 7920});
			solutionsTask2.put(4, new Integer[] { -1, 16, 1912 });
			tasks.put(4, new String[] {
					"rgbrgbrgbr\n" +
							"?rv\n" +
							"o??v???y\n" +
							"??bg?v??\n" +
							"??b?????\n" +
							"???",
					"rro??\n" +
							"?g\n" +
							"?g???\n" +
							"??r?????\n" +
							"??g?\n" +
							"??\n" +
							"yy?v?o\n" +
							"???v\n" +
							"b?g??\n" +
							"?y??v?or\n" +
							"????r?o\n" +
							"??\n" +
							"?????\n" +
							"?r??v?r",
					LargeInputs.DAY4 });
		} // 4

	}
}
