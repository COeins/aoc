package de.coeins.aoc2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Day5 implements de.coeins.aoc2023.Day<Long> {
	@Override
	public Long task1(String[] in) {
		List<Long[]> ranges = new ArrayList<>();
		long number = 0;
		outer:
		for (String l : in) {
			if (l.isEmpty())
				continue;
			if (l.contains("-")) {
				ranges.add(Arrays.stream(l.split("-")).map(Long::parseLong).toArray(Long[]::new));
				continue;
			}

			long ingredient = Long.parseLong(l);
			for (Long[] range : ranges) {
				if (ingredient >= range[0] && ingredient <= range[1]) {
					log(ingredient, "fits in range", range);
					number++;
					continue outer;
				}
			}
		}
		return number;
	}

	@Override
	public Long task2(String[] in) {
		List<Long[]> ranges = new ArrayList<>();
		outer:
		for (String l : in) {
			if (l.isEmpty())
				break;
			Long[] current = Arrays.stream(l.split("-")).map(Long::parseLong).toArray(Long[]::new);

			for (int i = 0; i < ranges.size(); i++) {
				Long[] compare = ranges.get(i);
				if (current[0] >= compare[0] && current[0] <= compare[1] && current[1] > compare[1]) {
					log(current, "left overlaps with", compare);
					ranges.remove(i);
					i--;
					current[0] = compare[0];
				} else if (current[0] < compare[0] && current[1] >= compare[0] && current[1] <= compare[1]) {
					log(current, "right overlaps with", compare);
					ranges.remove(i);
					i--;
					current[1] = compare[1];
				} else if (current[0] <= compare[0] && current[1] >= compare[1]) {
					log(current, "fully overlaps with", compare);
					ranges.remove(i);
					i--;
				} else if (current[0] >= compare[0] && current[1] <= compare[1]) {
					log(current, "is enclosed by", compare);
					continue outer;
				}
			}
			log ("adding range", current);
			ranges.add(current);
		}

		long sum = 0;
		for (Long[] r : ranges) {
			sum = sum + r[1] - r[0] + 1;
		}
		return sum;
	}
}
