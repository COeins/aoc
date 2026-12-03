package de.coeins.aoc2025;

import de.coeins.aoc2023.Layered2DMap;
import de.coeins.aoc2023.Layered2DMap.*;

class Day4 implements de.coeins.aoc2023.Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		Layered2DMap<PaperRolls> map = Layered2DMap.parseCharacters(in, 0, PaperRolls.class);
		log(map);
		return map.iterateMap((pos, base, layers, previous) -> {
			if (base == PaperRolls.Path)
				return previous;
			int neigbours = 0;
			for (Direction d : Direction.values())
				if (map.getBase(pos.applyDirection(d), PaperRolls.Path) == PaperRolls.Roll) {
					neigbours++;
					if (neigbours > 3)
						return previous;
				}
			return previous + 1;
		}, 0);
	}

	@Override
	public Integer task2(String[] in) {
		Layered2DMap<PaperRolls> map = Layered2DMap.parseCharacters(in, 0, PaperRolls.class);
		log(map);
		int total = 0;
		int last = 1;
		while (last > 0) {
			last = map.iterateMap((pos, base, layers, previous) -> {
				if (base == PaperRolls.Path || layers[0] > 0)
					return previous;
				int neigbours = 0;
				for (Direction d : Direction.values()) {
					Point n = pos.applyDirection(d);
					if (map.getBase(n, PaperRolls.Path) == PaperRolls.Roll && map.getLayer(n, 0) == 0) {
						neigbours++;
						if (neigbours > 3)
							return previous;
					}
				}
				map.setLayer(pos, 1);
				return previous + 1;
			}, 0);
			total += last;
			log(last, total, map);
		}
		return total;
	}

	enum PaperRolls implements Layered2DMap.MapElement {
		Path('.', '·'),
		Roll('@', '@');

		private final char p;
		private final char o;

		PaperRolls(char p, char o) {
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
