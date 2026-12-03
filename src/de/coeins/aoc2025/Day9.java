package de.coeins.aoc2025;

import static de.coeins.aoc2023.Layered2DMap.Direction.SE;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import de.coeins.aoc2023.Layered2DMap;
import de.coeins.aoc2023.Layered2DMap.Point;

class Day9 implements de.coeins.aoc2023.Day<Long> {
	@Override
	public Long task1(String[] in) {
		Point[] tiles = Arrays.stream(in).map(s -> {
			Integer[] p = Arrays.stream(s.split(",")).map(Integer::parseInt).toArray(Integer[]::new);
			return new Point(p[0], p[1]);
		}).toArray(Point[]::new);

		long maxSquare = 0;
		for (int i = 1; i < tiles.length; i++) {
			for (int j = 0; j < i; j++) {
				long size = (long) (Math.abs(tiles[i].x() - tiles[j].x()) + 1) * (Math.abs(tiles[i].y() - tiles[j].y()) + 1);
				if (size > maxSquare)
					maxSquare = size;
			}
		}

		return maxSquare;
	}

	@Override
	public Long task2(String[] in) {
		Point[] originalTiles = Arrays.stream(in).map(s -> {
			Integer[] p = Arrays.stream(s.split(",")).map(Integer::parseInt).toArray(Integer[]::new);
			return new Point(p[0], p[1]);
		}).toArray(Point[]::new);

		List<Integer> originalX = asSortedList(Arrays.stream(originalTiles).map(Point::x).collect(Collectors.toSet()));
		List<Integer> originalY = asSortedList(Arrays.stream(originalTiles).map(Point::y).collect(Collectors.toSet()));
		Point[] newTiles = Arrays.stream(originalTiles).map(p -> {
			return new Point(originalX.indexOf(p.x()), originalY.indexOf(p.y()));
		}).toArray(Point[]::new);

		Layered2DMap<Layered2DMap.Digits> map = new Layered2DMap<>(new Layered2DMap.Digits[originalX.size() + 2][originalY.size() + 2]);
		map.fillLayer(new Point(0, 0), 1);
		for (int i = 0; i < newTiles.length; i++) {
			// we shift everything down by 1 to have a nice border for flooding later...
			map.drawSquareLayer(newTiles[i].applyDirection(SE), newTiles[(i + 1) % newTiles.length].applyDirection(SE), 2);
		}
		map.fillLayer(new Point(0, 0), 0);
		log(map);

		long maxSquare = 0;
		for (int i = 1; i < newTiles.length; i++) {
			nextTile:
			for (int j = 0; j < i; j++) {
				int minx = Math.min(newTiles[i].x(), newTiles[j].x());
				int maxx = Math.max(newTiles[i].x(), newTiles[j].x());
				int miny = Math.min(newTiles[i].y(), newTiles[j].y());
				int maxy = Math.max(newTiles[i].y(), newTiles[j].y());
				long size = (long) (originalX.get(maxx) - originalX.get(minx) + 1) * (originalY.get(maxy) - originalY.get(miny) + 1);

				if (size > maxSquare) {
					for (int xi = minx; xi <= maxx; xi++)
						for (int yi = miny; yi <= maxy; yi++)
							if (map.getLayer(new Point(xi + 1, yi + 1)) == 0) {
//								log("Rejecting [",
//										originalX.get(newTiles[i].x()), ",", originalY.get(newTiles[i].y()), "]-[",
//										originalX.get(newTiles[j].x()), ",", originalY.get(newTiles[j].y()), "], because: [",
//										originalX.get(xi), ",", originalY.get(yi), "]");
								continue nextTile;
							}
					log("Accepting [",
							originalX.get(newTiles[i].x()), ",", originalY.get(newTiles[i].y()), "]-[",
							originalX.get(newTiles[j].x()), ",", originalY.get(newTiles[j].y()), "], size:", size);
					maxSquare = size;
				}
			}
		}
		return maxSquare;
	}

	public static <T extends Comparable<? super T>> List<T> asSortedList(Collection<T> c) {
		// see https://stackoverflow.com/a/740351
		List<T> list = new ArrayList<T>(c);
		java.util.Collections.sort(list);
		return list;
	}
}
