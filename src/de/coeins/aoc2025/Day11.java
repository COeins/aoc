package de.coeins.aoc2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Day11 implements de.coeins.aoc2023.Day<Long> {
	@Override
	public Long task1(String[] in) {
		Map<String, List<String>> nodes = new HashMap<>();
		for (String l : in) {
			String[] s = l.split(":");
			nodes.put(s[0], Arrays.stream(s[1].trim().split(" ")).toList());
		}
		return count_paths2(nodes, "you", "out", Set.of());
	}

	@Override
	public Long task2(String[] in) {
		Map<String, List<String>> nodes = new HashMap<>();
		for (String l : in) {
			String[] s = l.split(":");
			nodes.put(s[0], Arrays.stream(s[1].trim().split(" ")).toList());
		}
		//log(nodes);
		long count = 0;
		//List sd = count_exits(nodes, "svr", "dac", Set.of("fft", "out"));
		long count_df = count_paths2(nodes, "dac", "fft", Set.of("svr", "out"));
		log("dac -> fft", count_df);
		long count_fd = count_paths2(nodes, "fft", "dac", Set.of("svr", "out"));
		log("fft -> dac", count_fd);
		if (count_df > 0 && count_fd > 0)
			log("Danger: circles!");
		if (count_df == 0 && count_fd == 0)
			log("Not connected!");
		else if (count_df > 0) {
			log("path: dac -> fft");
			long count_sd = count_paths2(nodes, "svr", "dac", Set.of("fft", "out"));
			log("svr -> dac", count_sd);
			long count_fo = count_paths2(nodes, "fft", "out", Set.of("svr", "dac"));
			log("fft -> out", count_fo);
			count = count_sd * count_df * count_fo;
		} else if (count_fd > 0) {
			log("path: fft -> dac");
			long count_sf = count_paths2(nodes, "svr", "fft", Set.of("dac", "out"));
			log("svr -> fft", count_sf);
			long count_do = count_paths2(nodes, "dac", "out", Set.of("svr", "fft"));
			log("dac -> out", count_do);
			count = count_sf * count_fd * count_do;
		}

		return count;
	}

	private int count_paths(Map<String, List<String>> nodes, String you, String end, Set<String> exclude) {
		if (you.equals(end))
			return 1;
		if (!nodes.containsKey(you) || exclude.contains(you)) {
			return 0;
		}
		Set<String> nextclude = new HashSet<>(exclude);
		nextclude.add(you);
		int out = 0;
		for (String next : nodes.get(you)) {
			out += count_paths(nodes, next, end, nextclude);
		}

		return out;
	}

	private long count_paths2(Map<String, List<String>> nodes, String you, String end, Set<String> exclude) {
		Map<String, Long> paths = new HashMap<>();
		Map<String, Map<String, Long>> inputs = new HashMap<>();
		List<String> nextLookup = new LinkedList<>();
		nextLookup.add(you);
		inputs.put(you, Map.of("", 1L));
		while (!nextLookup.isEmpty()) {
			String current = nextLookup.remove(0);
			long lastPath = paths.getOrDefault(current, 0L);
			long currentPath = 0;
			for (Long i : inputs.get(current).values())
				currentPath += i;
			paths.put(current, currentPath);
			if (currentPath > lastPath && nodes.containsKey(current) && !exclude.contains(current) && !current.equals(end)) {
				for (String n : nodes.get(current)) {
					if (!inputs.containsKey(n)) {
						inputs.put(n, new HashMap<>());
					}
					inputs.get(n).put(current, currentPath);
					if (!nextLookup.contains(n))
						nextLookup.add(n);
				}
			}
		}
		return paths.getOrDefault(end, 0L);
	}
}
