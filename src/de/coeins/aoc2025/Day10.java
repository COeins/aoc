package de.coeins.aoc2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class Day10 implements de.coeins.aoc2023.Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		int sum = 0;
		line:
		for (String l : in) {
			String[] s = l.split(" ");
			int target = 0;
			List<Integer> buttons = new ArrayList();
			for (int i = l.indexOf(']') - 1; l.charAt(i) != '['; i--) {
				target *= 2;
				if (l.charAt(i) == '#')
					target += 1;
			}
			for (int i = 1; i < s.length - 1; i++) {
				int button = 0;
				for (String n : s[i].split("[(),]")) {
					if (!n.isEmpty())
						button += 1 << Integer.parseInt(n);
				}
				buttons.add(button);
			}
			List<List<Integer>> options = powerSet(buttons);
			options.sort(Comparator.comparingInt(List::size));
			for (List<Integer> candidate : options) {
				int result = 0;
				for (Integer b : candidate)
					result ^= b;

				if (result == target) {
					log(target, buttons, "Found option:", candidate, candidate.size());
					sum += candidate.size();
					continue line;
				}
			}
			log(target, buttons, "No option found!");
		}
		return sum;
	}

	public static <T> List<List<T>> powerSet(List<T> originalList) {
		// see https://stackoverflow.com/a/1670871
		List<List<T>> sets = new ArrayList<>();
		if (originalList.isEmpty()) {
			sets.add(originalList);
			return sets;
		}

		T head = originalList.get(0);
		List<T> rest = originalList.subList(1, originalList.size());
		for (List<T> set : powerSet(rest)) {
			List<T> newSet = new ArrayList<>();
			newSet.add(head);
			newSet.addAll(set);
			sets.add(newSet);
			sets.add(set);
		}
		return sets;
	}

	@Override
	public Integer task2(String[] in) {
		long stepsTotal = 0;
		line:
				for (int l = 0; l < in.length; l++) {
//		for (int l = 0; l < 23; l++) {
			String[] s = in[l].split(" ");
			String st = s[s.length - 1];
			int[] target = Arrays.stream(st.substring(1, st.length() - 1).split(","))
					.map(Integer::parseInt).mapToInt(Integer::intValue).toArray();

			List<int[]> buttons = new ArrayList<>();
			Map<Integer, List<Integer>> affects = new HashMap<>();

			for (int i = 1; i < s.length - 1; i++) {
				int[] button = new int[target.length];
				for (String n : s[i].split("[(),]")) {
					if (!n.isEmpty()) {
						Integer a = Integer.parseInt(n);
						button[a] = 1;
						if (!affects.containsKey(a))
							affects.put(a, new ArrayList<>());
						affects.get(a).add(buttons.size());
					}
				}
				buttons.add(button);
			}
			Map<Integer, Map<int[], Integer>> cache = new HashMap<>();
			log(l, target);
			int steps = calculate_presses((int) (Math.pow(2, buttons.size())) - 1, new int[target.length], target, buttons, affects, cache);
			log(" presses:", steps);
			stepsTotal += steps;
		}

		log(stepsTotal);
		return (int) stepsTotal;
	}

	static int LARGE_VALUE = Integer.MAX_VALUE / 2;

	private int calculate_presses(int avail_buttons, int[] current_state, int[] target, List<int[]> buttons,
			Map<Integer, List<Integer>> affects, Map<Integer, Map<int[], Integer>> cache) {

		//		if (current_b >= buttons.size()) {
		if (avail_buttons == 0) {
			boolean solution = Arrays.equals(target, current_state);
			if (!solution)
				log("comparing", target, current_state, solution);
			return solution ? 0 : LARGE_VALUE;
		}

		int min = 0;
		int max = LARGE_VALUE;
		int current_b = -1;
		int min_range = LARGE_VALUE;

		next_can:
		for (int candidate_b = 0; candidate_b < buttons.size(); candidate_b++) {
			if ((avail_buttons & 1 << candidate_b) == 0)
				continue;
			int c_min = 0;
			int c_max = LARGE_VALUE;
			int[] button = buttons.get(candidate_b);
			for (int i = 0; i < target.length; i++) {
				if (button[i] > 0) {
					int diff = target[i] - current_state[i];
					if (diff < 0)
						return LARGE_VALUE;
					c_max = Math.min(c_max, diff);
					boolean next_b = false;
					for (int other_b : affects.get(i))
						if (other_b != candidate_b && (avail_buttons & 1 << other_b) > 0) {
							next_b = true;
							break;
						}
					if (!next_b)
						c_min = Math.max(c_min, diff);

					if (c_max < c_min)
						return LARGE_VALUE;
					//						continue next_can;
				}
			}
			if (c_max - c_min < min_range) {
				min = c_min;
				max = c_max;
				current_b = candidate_b;
				min_range = max - min;
				if (min_range == 0)
					break;
			}
		}
		if (current_b == -1)
			return LARGE_VALUE;
		//			throw new RuntimeException("No available button!");
		//		if (current_b == 3)
		//			log (current_b, current_state, button, min, max);
		int next_avail = avail_buttons & ~(1 << current_b);
		int[] button = buttons.get(current_b);
		int result = LARGE_VALUE;
		for (int p = min; p <= max; p++)
			result = Math.min(result, p + calculate_presses(next_avail, next_state(current_state, button, p),
					target, buttons, affects, cache));
		return result;
	}

	int[] next_state(int[] a, int[] b, int p) {
		int[] out = a.clone();
		for (int i = 0; i < a.length; i++)
			out[i] = a[i] + b[i] * p;
		return out;
	}

	public Integer task2b(String[] in) {
		int stepsTotal = 0;
		line:
		for (String l : in) {
			String[] s = l.split(" ");
			List<List<Integer>> buttons = new ArrayList<>();
			for (int i = 1; i < s.length - 1; i++) {
				List<Integer> button = new ArrayList<>();
				for (String n : s[i].split("[(),]")) {
					if (!n.isEmpty())
						button.add(Integer.parseInt(n));
				}
				buttons.add(button);
			}
			String st = s[s.length - 1];
			Integer[] target = Arrays.stream(st.substring(1, st.length() - 1).split(",")).map(Integer::parseInt).toArray(Integer[]::new);
			log(target, buttons);

			List<Step> tasks = new LinkedList<>();
			tasks.add(new Step(target.length));
			int asd = 0;
			while (!tasks.isEmpty()) {
				asd++;
				Step current = tasks.remove(0);

				for (List<Integer> b : buttons) {
					Step next = current.buttonPress(b);
					if (tasks.contains(next))
						continue;
					boolean smaller = false;
					boolean larger = false;
					for (int i = 0; i < target.length; i++) {
						if (next.jolts[i] < target[i])
							smaller = true;
						else if (next.jolts[i] > target[i])
							larger = true;
					}
					if (!larger) {
						if (smaller) {
							tasks.add(next);
						} else {
							stepsTotal += next.steps;
							log("Steps:", next.steps);
							continue line;
						}
					}
				}
			}
		}

		return stepsTotal;
	}

	static class Step {
		final int[] jolts;
		final int steps;

		public Step(int length) {
			jolts = new int[length];
			steps = 0;
		}

		public Step(int steps, int[] jolts) {
			this.jolts = jolts;
			this.steps = steps;
		}

		public Step buttonPress(List<Integer> button) {
			int[] new_jolts = jolts.clone();
			for (Integer b : button)
				new_jolts[b]++;
			return new Step(steps + 1, new_jolts);
		}

		@Override
		public boolean equals(Object o) {
			if (!(o instanceof Step))
				return false;
			//			return steps == ((Step) o).steps && Arrays.equals(jolts, ((Step) o).jolts);
			return Arrays.equals(jolts, ((Step) o).jolts);
		}

		@Override
		public int hashCode() {
			//			return Objects.hash(steps, Arrays.hashCode(jolts));
			return Arrays.hashCode(jolts);
		}

		@Override
		public String toString() {
			return steps + " - " + Arrays.toString(jolts);
		}
	}
}
