package de.coeins.aoc2026;

import de.coeins.aoc2025.Layered2DMap;

class Day3 implements de.coeins.aoc2023.Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		Layered2DMap<de.coeins.aoc2025.Layered2DMap.Maze> map = Layered2DMap.parseCharacters(in, 0, Layered2DMap.Maze.class);
		log(map);
		int i = map.iterateMap((p, b, layers, prev) -> {
			if (b != Layered2DMap.Maze.WALL)
				return prev;
			int found = 0;
			for (int diff = 1; diff < (map.width() - p.x()) && diff < (map.height() - p.y()); diff++) {
				int x = p.x() + diff;
				int y = p.y() + diff;
				if (map.getBase(new Layered2DMap.Point(x, p.y())) == Layered2DMap.Maze.WALL
						&& map.getBase(new Layered2DMap.Point(p.x(), y)) == Layered2DMap.Maze.WALL
						&& map.getBase(new Layered2DMap.Point(x, y)) == Layered2DMap.Maze.WALL
				) {
					//log("found one at", p.x(), p.y(), " - ", x, y);
					found++;
				}

			}
			return prev + found;
		}, 0);

		return i;
	}

	@Override
	public Integer task2(String[] in) {
		Layered2DMap<de.coeins.aoc2025.Layered2DMap.Maze> map = Layered2DMap.parseCharacters(in, 0, Layered2DMap.Maze.class);
		log(map);
		int i = map.iterateMap((p, block, layers, prev) -> {
			if (block != Layered2DMap.Maze.WALL)
				return prev;
			int found = 0;
			for (int a = 1; a < (map.width() - p.x()); a++) {
				for (int b = 0; b <= p.x() && a + b < (map.height() - p.y()); b++) {
					if (map.getBase(new Layered2DMap.Point(p.x() + a, p.y() + b)) == Layered2DMap.Maze.WALL
							&& map.getBase(new Layered2DMap.Point(p.x() + a - b, p.y() + a + b)) == Layered2DMap.Maze.WALL
							&& map.getBase(new Layered2DMap.Point(p.x() - b, p.y() + a)) == Layered2DMap.Maze.WALL
					) {
						//log("found one at", p.x(), p.y(), " - ", a, b);
						found++;
					}
				}
			}
			return prev + found;
		}, 0);

		return i;
	}
}
