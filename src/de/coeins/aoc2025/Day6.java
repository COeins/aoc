package de.coeins.aoc2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Day6 implements de.coeins.aoc2023.Day<Long> {
	@Override
	public Long task1(String[] in) {

		List<Integer[]> inputs = new ArrayList<>(in.length);
		for (int i = 0; i < in.length - 1; i++) {
			inputs.add(Arrays.stream(in[i].trim().replaceAll(" +", "_").split("_")).map(Integer::parseInt).toArray(Integer[]::new));
		}
		Character[] ops = Arrays.stream(in[in.length - 1].trim().replaceAll(" +", "_").split("_"))
				.map(s -> s.charAt(0)).toArray(Character[]::new);

		long sum = 0;
		for (int j = 0; j < ops.length; j++) {
			long result = ops[j] == '+' ? 0 : 1;
			for (Integer[] n : inputs)
				if (ops[j] == '+')
					result += n[j];
				else if (ops[j] == '*')
					result *= n[j];
				else
					throw new RuntimeException("Unknown Operation " + ops[j]);

			sum += result;
		}
		return sum;
	}

	@Override
	public Long task2(String[] in) {
		long sum = 0;
		char op = 'x';
		long result = 0;
		char zero = '0';
		for (int c = 0; c < in[0].length(); c++) {
			if (in[in.length - 1].charAt(c) != ' ') {
				log("=", result);
				sum += result;
				op = in[in.length - 1].charAt(c);
				result = op == '+' ? 0 : 1;
			}
			int number = 0;
			boolean skip = true;
			for (int i = 0; i < in.length - 1; i++) {
				char digit = in[i].charAt(c);
				if (digit != ' ') {
					number = number * 10 + digit - zero;
					skip = false;
				}
			}
			if (skip)
				continue;

			log(op, number);
			if (op == '+')
				result += number;
			else if (op == '*')
				result *= number;
			else
				throw new RuntimeException("Unknown Operation " + op);
		}
		log("=", result);
		sum += result;

		return sum;
	}
}
