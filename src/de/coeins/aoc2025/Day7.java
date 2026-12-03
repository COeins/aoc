package de.coeins.aoc2025;

import de.coeins.aoc2025.Layered2DMap;
import de.coeins.aoc2025.Layered2DMap.*;

class Day7 implements de.coeins.aoc2023.Day<Long> {
	@Override
	public Long task1(String[] in) {
		Layered2DMap<Manifold> map = Layered2DMap.parseCharacters(in, 0, Manifold.class);
		long split = map.iterateMap((pos, base, layers, previous) -> {
			Point up = pos.applyDirection(Direction.N);
			Point left = pos.applyDirection(Direction.SW);
			Point right = pos.applyDirection(Direction.SE);
			if (map.getBase(up, Manifold.Empty) != Manifold.Start && map.getLayer(up, 0) == 0)
				return previous;
			if (base == Manifold.Empty) {
				map.setLayer(pos, 1);
				return previous;
			}
			if (base == Manifold.Splitter) {
				map.setLayer(left, 1);
				map.setLayer(right, 1);
				return previous + 1;
			}
			throw new RuntimeException("Invalid configuration");
		}, 0L);
		log(map);
		return split;
	}

	@Override
	public Long task2(String[] in) {
		Layered2DMap<Manifold> map = Layered2DMap.parseCharacters(in, 0, Manifold.class);
		long split = map.iterateMap((pos, base, layers, previous) -> {
			Point up = pos.applyDirection(Direction.N);
			Point left = pos.applyDirection(Direction.SW);
			Point right = pos.applyDirection(Direction.SE);
			long hit = map.getLayer(up, 0);
			if (hit == 0) {
				if (map.getBase(up, Manifold.Empty) == Manifold.Start)
					hit = 1;
				else
					return previous;
			}
			if (base == Manifold.Empty) {
				map.setLayer(pos, hit + map.getLayer(pos));
				return previous;
			}
			if (base == Manifold.Splitter) {
				map.setLayer(left, map.getLayer(left) + hit);
				map.setLayer(right, map.getLayer(right) + hit);
				if (previous + hit < 0)
					log("alert");
				return previous + hit;
			}
			throw new RuntimeException("Invalid configuration");
		}, 1L);
		log(map);
		return split;
	}

	enum Manifold implements Layered2DMap.MapElement {
		Empty('.', ' '),
		Start('S', 'S'),
		Splitter('^', '^');

		private final char p;
		private final char o;

		Manifold(char p, char o) {
			this.p = p;
			this.o = o;
		}

		@Override
		public char getParseChar() {
			return p;
		}

		@Override
		public char getOutputChar() {
			return o;
		}
	}
}
