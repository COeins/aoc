package de.coeins.aoc2023;

import java.util.List;

public class MathUtils {

	public static long gcd(long a, long b) {
		return b == 0 ? a : gcd(b, a % b);
	}

	public static long lcm(long a, long b) {
		return a / gcd(a, b) * b;
	}

	public static long lcmAll(List<Long> inputs) {
		if (inputs.size() < 2)
			return inputs.get(0);
		long res = inputs.get(0);
		for (int i = 1; i < inputs.size(); i++)
			res = lcm(res, inputs.get(i));
		return res;
	}

	public static int mod(int a, int b) {
		int mod = a % b;
		return mod >= 0 ? mod : mod + b;
	}

	public static int pow(int a, int b) {
		int r = 1;
		for (int i = 0; i < b; i++) {
			r *= a;
		}
		return r;
	}

	public static int getDigitAt(int number, int pos) {
		int i = number / pow(10, pos);
		int a = number / pow(10, pos+1);
		i = i - 10 * a;
		return i;
	}

	public static int setDigitAt(int number, int pos, int target) {
		int old = getDigitAt(number, pos);
		int diff = target - old;
		return number + diff * pow(10, pos);
	}

	public static int digits(int number) {
		int r = 0;
		for (int i = 1; i < number; i*=10) {
			r++;
		}
		return r;
	}
}
