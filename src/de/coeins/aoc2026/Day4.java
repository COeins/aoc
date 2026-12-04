package de.coeins.aoc2026;

import de.coeins.aoc2023.Day;

class Day4 implements Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		int sum = 0;
		nextline:
		for (String line : in) {
			sum = sum + findInstructions(line);
		}
		return sum;
	}

	@Override
	public Integer task2(String[] in) {
		StringBuilder sb = new StringBuilder();
		for (String l : in) {
			sb.append(l);
		}
		return findInstructions(sb.toString());
	}

	int findInstructions(String barcode) {
		nextlen:
		for (int len = 1; len <= barcode.length(); len++) {
			char[] instructions = new char[len];
			for (int i = 0; i < barcode.length(); i++) {
				char target = barcode.charAt(i);
				if (target != '?' && target != instructions[i % len]) {
					if (instructions[i % len] == 0) {
						instructions[i % len] = target;
					} else {
						continue nextlen;
					}
				}
			}
			log("Found valid instructions for", barcode, ":", String.valueOf(instructions), instructions.length);
			return instructions.length;
		}
		throw new RuntimeException("No instructions found");
	}
}
