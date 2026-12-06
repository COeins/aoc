package de.coeins.aoc2026;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

import de.coeins.aoc2023.Day;
import de.coeins.aoc2023.MathUtils;

class Day5 implements Day<Integer> {
	private static final Pattern buttons = Pattern.compile("\\[(\\d*)(|\\*|/|->|oct|bksp)(\\d*)]");

	@Override
	public Integer task1(String[] in) {
		List<Button> buttons = parse(in[0]);
		Set<Integer> possibleNumbers = new HashSet<>();
		possibleNumbers.add(0);
		for (int i = 0; i < 3; i++) {
			Set<Integer> newNumbers = new HashSet<>();
			for (int n : possibleNumbers) {
				for (Button b : buttons) {
					newNumbers.add(b.apply(n));
				}
			}
			possibleNumbers.addAll(newNumbers);
		}
		log(possibleNumbers);
		return possibleNumbers.stream().mapToInt(Integer::intValue).sum();
	}

	@Override
	public Integer task2(String[] in) {
		List<Button> buttons = parse(in[0]);
		Set<Integer> possibleNumbers = new HashSet<>();
		possibleNumbers.add(0);
		Set<Integer> lastNumbers = new HashSet<>();
		lastNumbers.add(0);
		while (true) {
			Set<Integer> newNumbers = new HashSet<>();
			for (int n : lastNumbers) {
				for (Button b : buttons) {
					int newNumber = b.apply(n);
					if (newNumber <= 9999 && !possibleNumbers.contains(newNumber))
						newNumbers.add(newNumber);
				}
			}
			if (newNumbers.isEmpty())
				break;
			possibleNumbers.addAll(newNumbers);
			lastNumbers = newNumbers;
		}
		//log(possibleNumbers);
		return possibleNumbers.stream().mapToInt(Integer::intValue).sum();
	}

	List<Button> parse(String in) {
		List<Button> r = new ArrayList<>();
		for (MatchResult x : buttons.matcher(in).results().toList()) {
			switch (x.group(2)) {
				case "":
					r.add(new Number(Integer.parseInt(x.group(1))));
					break;
				case "*":
					r.add(new Mul(Integer.parseInt(x.group(3))));
					break;
				case "/":
					r.add(new Div(Integer.parseInt(x.group(3))));
					break;
				case "->":
					r.add(new Swap(Integer.parseInt(x.group(1)), Integer.parseInt(x.group(3))));
					break;
				case "oct":
					r.add(new Oct());
					break;
				case "bksp":
					r.add(new Bksp());
					break;
				default:
					throw new IllegalArgumentException("invalid input: " + x.group(2));
			}
		}
		return r;
	}

	interface Button {
		int apply(int in);
	}

	static class Number implements Button {
		final int i;

		Number(int i) {
			this.i = i;
		}

		@Override
		public int apply(int in) {
			return in * 10 + i;
		}
	}

	static class Mul implements Button {
		final int i;

		Mul(int i) {
			this.i = i;
		}

		@Override
		public int apply(int in) {
			return in * i;
		}
	}

	static class Div implements Button {
		final int i;

		Div(int i) {
			this.i = i;
		}

		@Override
		public int apply(int in) {
			return in / i;
		}
	}

	static class Swap implements Button {
		final int a;
		final int b;

		Swap(int a, int b) {
			this.a = a;
			this.b = b;
		}

		@Override
		public int apply(int in) {
			if (a == 0 && in == 0)
				return b;
			int r = in;
			int d = MathUtils.digits(in);
			for (int i = 0; i < d; i++) {
				if (MathUtils.getDigitAt(in, i) == a)
					r = MathUtils.setDigitAt(r, i, b);
			}
			return r;
		}
	}

	static class Oct implements Button {
		@Override
		public int apply(int in) {
			return Integer.parseInt(Integer.toString(in, 8));
		}
	}

	static class Bksp implements Button {
		@Override
		public int apply(int in) {
			return in / 10;
		}
	}

}
