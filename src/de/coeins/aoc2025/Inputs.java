package de.coeins.aoc2025;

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
			solutionsTask1.put(1, new Integer[] { 3, 1191 });
			solutionsTask2.put(1, new Integer[] { 6, 6858 });
			tasks.put(1, new String[] {
					"L68\n" +
							"L30\n" +
							"R48\n" +
							"L5\n" +
							"R60\n" +
							"L55\n" +
							"L1\n" +
							"L99\n" +
							"R14\n" +
							"L82",

					LargeInputs.DAY1 });
		} // 1
		{
			days.put(2, new Day2());
			solutionsTask1.put(2, new Long[] { 1227775554L, 12586854255L });
			solutionsTask2.put(2, new Long[] { 4174379265L, 17298174201L });
			tasks.put(2, new String[] {
					"11-22,95-115,998-1012,1188511880-1188511890,222220-222224," +
							"1698522-1698528,446443-446449,38593856-38593862,565653-565659," +
							"824824821-824824827,2121212118-2121212124",

					LargeInputs.DAY2 });
		} // 2
		{
			days.put(3, new Day3());
			solutionsTask1.put(3, new Long[] { 357L, 17524L });
			solutionsTask2.put(3, new Long[] { 3121910778619L, 173848577117276L });
			tasks.put(3, new String[] {
					"987654321111111\n" +
							"811111111111119\n" +
							"234234234234278\n" +
							"818181911112111\n",

					LargeInputs.DAY3 });
		} // 3
		{
			days.put(4, new Day4());
			solutionsTask1.put(4, new Integer[] { 13, 1602 });
			solutionsTask2.put(4, new Integer[] { 43, -1 });
			tasks.put(4, new String[] {
					"..@@.@@@@.\n" +
							"@@@.@.@.@@\n" +
							"@@@@@.@.@@\n" +
							"@.@@@@..@.\n" +
							"@@.@@@@.@@\n" +
							".@@@@@@@.@\n" +
							".@.@.@.@@@\n" +
							"@.@@@.@@@@\n" +
							".@@@@@@@@.\n" +
							"@.@.@@@.@.\n",

					LargeInputs.DAY4 });
		} // 4
		{
			days.put(5, new Day5());
			solutionsTask1.put(5, new Long[] { 3L, 567L });
			solutionsTask2.put(5, new Long[] { 14L, 354149806372909L });
			tasks.put(5, new String[] {
					"3-5\n" +
							"10-14\n" +
							"16-20\n" +
							"12-18\n" +
							"\n" +
							"1\n" +
							"5\n" +
							"8\n" +
							"11\n" +
							"17\n" +
							"32",
					LargeInputs.DAY5 });
		} // 5
		{
			days.put(6, new Day6());
			solutionsTask1.put(6, new Long[] { 4277556L, 5595593539811L });
			solutionsTask2.put(6, new Long[] { 3263827L, 10153315705125L });
			tasks.put(6, new String[] {
					"123 328  51 64 \n" +
							" 45 64  387 23 \n" +
							"  6 98  215 314\n" +
							"*   +   *   +  \n",

					LargeInputs.DAY6 });
		} // 6
		{
			days.put(0, new DayBonus());
			solutionsTask1.put(0, new Integer[] { 17, -1 });
			solutionsTask2.put(0, new Integer[] { -1, -1 });
			tasks.put(0, new String[] {
					"10, 4, 7, 2, 5, 3",
					"6, 9, 20, 5, 15, 50, 3, 10, 8, 2",
			});
		} // bonus
		{
			days.put(7, new Day7());
			solutionsTask1.put(7, new Long[] { 21L, 1675L });
			solutionsTask2.put(7, new Long[] { 40L, 187987920774390L });
			tasks.put(7, new String[] {
					".......S.......\n" +
							"...............\n" +
							".......^.......\n" +
							"...............\n" +
							"......^.^......\n" +
							"...............\n" +
							".....^.^.^.....\n" +
							"...............\n" +
							"....^.^...^....\n" +
							"...............\n" +
							"...^.^...^.^...\n" +
							"...............\n" +
							"..^...^.....^..\n" +
							"...............\n" +
							".^.^.^.^.^...^.\n" +
							"...............",

					LargeInputs.DAY7 });
		} // 7
		{
			days.put(8, new Day8());
			solutionsTask1.put(8, new Integer[] { 40, 62186 });
			solutionsTask2.put(8, new Integer[] { 25272, -169529062 });
			tasks.put(8, new String[] {
					"162,817,812\n" +
							"57,618,57\n" +
							"906,360,560\n" +
							"592,479,940\n" +
							"352,342,300\n" +
							"466,668,158\n" +
							"542,29,236\n" +
							"431,825,988\n" +
							"739,650,466\n" +
							"52,470,668\n" +
							"216,146,977\n" +
							"819,987,18\n" +
							"117,168,530\n" +
							"805,96,715\n" +
							"346,949,466\n" +
							"970,615,88\n" +
							"941,993,340\n" +
							"862,61,35\n" +
							"984,92,344\n" +
							"425,690,689",

					LargeInputs.DAY8 });
		} // 8
		{
			days.put(9, new Day9());
			solutionsTask1.put(9, new Long[] { 50L, 4750176210L });
			solutionsTask2.put(9, new Long[] { 24L, -1l });
			tasks.put(9, new String[] {
					"7,1\n" +
							"11,1\n" +
							"11,7\n" +
							"9,7\n" +
							"9,5\n" +
							"2,5\n" +
							"2,3\n" +
							"7,3",
					LargeInputs.DAY9 });
		} // 9
		{
			days.put(10, new Day10());
			solutionsTask1.put(10, new Integer[] { 7, 488 });
			solutionsTask2.put(10, new Integer[] { 33, 18771 });
			tasks.put(10, new String[] {
					"[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}\n" +
							"[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}\n" +
							"[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}\n",

					LargeInputs.DAY10 });
		} // 10
		{
			days.put(11, new Day11());
			solutionsTask1.put(11, new Long[] { 5L, 0L, 636L });
			solutionsTask2.put(11, new Long[] { 0L, 2L, 509312913844956L });
			tasks.put(11, new String[] {
					"aaa: you hhh\n" +
							"you: bbb ccc\n" +
							"bbb: ddd eee\n" +
							"ccc: ddd eee fff\n" +
							"ddd: ggg\n" +
							"eee: out\n" +
							"fff: out\n" +
							"ggg: out\n" +
							"hhh: ccc fff iii\n" +
							"iii: out",
					"svr: aaa bbb\n" +
							"aaa: fft\n" +
							"fft: ccc\n" +
							"bbb: tty\n" +
							"tty: ccc\n" +
							"ccc: ddd eee\n" +
							"ddd: hub\n" +
							"hub: fff\n" +
							"eee: dac\n" +
							"dac: fff\n" +
							"fff: ggg hhh\n" +
							"ggg: out\n" +
							"hhh: out\n",
					LargeInputs.DAY11 });
		} // 11
		{
			days.put(12, new Day12());
			solutionsTask1.put(12, new Integer[] { -1, -1 });
			solutionsTask2.put(12, new Integer[] { -1, -1 });
			tasks.put(12, new String[] {
					"0:\n" +
							"###\n" +
							"##.\n" +
							"##.\n" +
							"\n" +
							"1:\n" +
							"###\n" +
							"##.\n" +
							".##\n" +
							"\n" +
							"2:\n" +
							".##\n" +
							"###\n" +
							"##.\n" +
							"\n" +
							"3:\n" +
							"##.\n" +
							"###\n" +
							"##.\n" +
							"\n" +
							"4:\n" +
							"###\n" +
							"#..\n" +
							"###\n" +
							"\n" +
							"5:\n" +
							"###\n" +
							".#.\n" +
							"###\n" +
							"\n" +
							"4x4: 0 0 0 0 2 0\n" +
							"12x5: 1 0 1 0 2 2\n" +
							"12x5: 1 0 1 0 3 2",

					LargeInputs.DAY12 });
		} // 12

	}
}
