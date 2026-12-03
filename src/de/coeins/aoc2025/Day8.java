package de.coeins.aoc2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

class Day8 implements de.coeins.aoc2023.Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		List<Integer[]> boxes = new ArrayList<>();
		for (String l : in) {
			boxes.add(Arrays.stream(l.split(",")).map(Integer::parseInt).toArray(Integer[]::new));
		}
		int s = boxes.size();
		long[][] dists = new long[s][s];
		for (int i = 1; i < s; i++) {
			for (int j = 0; j < i; j++) {
				Integer[] a = boxes.get(i);
				Integer[] b = boxes.get(j);
				long dx = a[0] - b[0];
				long dy = a[1] - b[1];
				long dz = a[2] - b[2];
				dists[i][j] = dx * dx + dy * dy + dz * dz;
			}
		}
		List<HashSet<Integer>> circuitCollector = new ArrayList<>();
		circuitCollector.add(new HashSet<>());
		int[] circuits = new int[s];
		int next = 1;
		for (int r = 0; r < 1000; r++) {
			long min = Long.MAX_VALUE;
			int mini = 0;
			int minj = 0;

			for (int i = 1; i < s; i++) {
				for (int j = 0; j < i; j++) {
					if (dists[i][j] > 0L && dists[i][j] < min) // && (circuits[i] != 0 || circuits[i] != circuits[j]))
					{
						min = dists[i][j];
						mini = i;
						minj = j;
					}
				}
			}
			//log("merging:", boxes.get(mini), boxes.get(minj));
			dists[mini][minj] = 0;
			if (circuits[mini] == 0 && circuits[minj] == 0) {
				circuits[mini] = next;
				circuits[minj] = next;
				HashSet<Integer> cc = new HashSet<>();
				cc.add(mini);
				cc.add(minj);
				circuitCollector.add(cc);
				next++;
			} else if (circuits[mini] == circuits[minj]) {
				// nothing
			} else if (circuits[mini] == 0) {
				circuitCollector.get(circuits[minj]).add(mini);
				circuits[mini] = circuits[minj];
			} else if (circuits[minj] == 0) {
				circuitCollector.get(circuits[mini]).add(minj);
				circuits[minj] = circuits[mini];
			} else {
				circuitCollector.get(circuits[mini]).addAll(circuitCollector.get(circuits[minj]));
				circuitCollector.get(circuits[minj]).clear();
				int old = circuits[minj];
				for (int c = 0; c < s; c++) {
					if (circuits[c] == old)
						circuits[c] = circuits[mini];
				}
			}
			//log(circuits);
			//log(circuitCollector);
		}

		Integer[] sizes = circuitCollector.stream().map(HashSet::size).sorted().toArray(Integer[]::new);
		//log(sizes);
		int mul = 1;
		for (int i = 0; i < 3; i++) {
			int a = sizes[sizes.length - i - 1];
			mul *= a;
			//log (mul);
		}
		return mul;
	}

	@Override
	public Integer task2(String[] in) {
		List<Integer[]> boxes = new ArrayList<>();
		for (String l : in) {
			boxes.add(Arrays.stream(l.split(",")).map(Integer::parseInt).toArray(Integer[]::new));
		}
		int s = boxes.size();
		long[][] dists = new long[s][s];
		for (int i = 1; i < s; i++) {
			for (int j = 0; j < i; j++) {
				Integer[] a = boxes.get(i);
				Integer[] b = boxes.get(j);
				long dx = a[0] - b[0];
				long dy = a[1] - b[1];
				long dz = a[2] - b[2];
				dists[i][j] = dx * dx + dy * dy + dz * dz;
			}
		}
		List<Integer> circuitCollector = new ArrayList<>();
		circuitCollector.add(0);
		int[] circuits = new int[s];
		int next = 1;
		while (true) {
			long min = Long.MAX_VALUE;
			int mini = 0;
			int minj = 0;

			for (int i = 1; i < s; i++) {
				for (int j = 0; j < i; j++) {
					if (dists[i][j] > 0L && dists[i][j] < min) // && (circuits[i] != 0 || circuits[i] != circuits[j]))
					{
						min = dists[i][j];
						mini = i;
						minj = j;
					}
				}
			}
			//log("merging:", boxes.get(mini), boxes.get(minj));
			dists[mini][minj] = 0;
			int compare = 0;
			if (circuits[mini] == 0 && circuits[minj] == 0) {
				circuits[mini] = next;
				circuits[minj] = next;
				circuitCollector.add(2);
				next++;
			} else if (circuits[mini] == circuits[minj]) {
				// nothing
			} else if (circuits[mini] == 0) {
				circuitCollector.set(circuits[minj], circuitCollector.get(circuits[minj]) + 1);
				circuits[mini] = circuits[minj];
				compare = minj;
			} else if (circuits[minj] == 0) {
				circuitCollector.set(circuits[mini], circuitCollector.get(circuits[mini]) + 1);
				circuits[minj] = circuits[mini];
				compare = mini;
			} else {
				circuitCollector.set(circuits[mini], circuitCollector.get(circuits[mini]) + circuitCollector.get(circuits[minj]));
				int old = circuits[minj];
				for (int c = 0; c < s; c++) {
					if (circuits[c] == old)
						circuits[c] = circuits[mini];
				}
				compare = mini;
			}
			if (compare > 0 && circuitCollector.get(circuits[mini]) == s) {
				log("solution: ", boxes.get(mini), boxes.get(minj));
				log((long) boxes.get(mini)[0] * boxes.get(minj)[0]);
				return boxes.get(mini)[0] * boxes.get(minj)[0];
			}
		}
	}
}
