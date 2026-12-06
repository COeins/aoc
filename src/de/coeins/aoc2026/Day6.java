package de.coeins.aoc2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import de.coeins.aoc2023.Day;
import de.coeins.aoc2025.Layered2DMap.Direction;
import de.coeins.aoc2025.Layered2DMap.Point;

class Day6 implements Day<Integer> {
	@Override
	public Integer task1(String[] in) {
		Map<Integer, Node> nodes = parse(in);
		log("Initial nodes:", nodes.size());
		while (nodes.size() > 1) {
			List<Node> remove = new ArrayList<>();
			for (Node n : nodes.values()) {
				if (n.totalLinks() < 4) {
					remove.add(n);
				}
			}
			if (remove.isEmpty()) {
				throw new RuntimeException("Did not find anything to remove");
			}
			log("removing", remove.size(), "entries");
			for (Node n : remove) {
				n.removeAllLinks();
				nodes.remove(n.id);
			}
		}
		return nodes.keySet().iterator().next();
	}

	@Override
	public Integer task2(String[] in) {
		Map<Integer, Node> nodes = parse(in);
		Node corner = null;
		for (Node n : nodes.values()) {
			if (n.totalLinks() == 2) {
				corner = n;
				break;
			}
		}

		if (corner == null)
			throw new RuntimeException("No corner found");
		corner.coordinates = new Point(0, 0);
		Iterator<Node> it = corner.links.values().iterator();
		Node e = it.next();
		Node s = it.next();
		if (it.hasNext()) {
			throw new RuntimeException(corner + " s not a corner");
		}
		//log("Setting corner", corner, "e:", e, "s:", s);
		corner.setDirectionOf(Direction.E, e);
		corner.setDirectionOf(Direction.S, s);
		// first line
		Node cur = e;
		Node nextLine = s;
		boolean isCorner = false;
		while (!isCorner) {
			e = null;
			s = null;
			for (Node next : cur.links.values()) {
				if (next.directions.containsKey(Direction.E)) {
					continue;
				} else if (next.totalLinks() == 2) {
					e = next;
					isCorner = true;
				} else if (next.totalLinks() == 3) {
					e = next;
				} else {
					s = next;
				}
			}
			//log("Setting node", cur, "e:", e, "s:", s);
			cur.setDirectionOf(Direction.E, e);
			cur.setDirectionOf(Direction.S, s);
			cur = e;
		}
		// last element
		s = null;
		for (Node next : cur.links.values()) {
			if (next.directions.containsKey(Direction.E)) {
				continue;
			} else {
				s = next;
			}
		}
		//log("Setting e-border", cur, "s:", s);
		cur.setDirectionOf(Direction.S, s);

		// next line(s):
		while (nextLine != null) {
			cur = nextLine;
			e = null;
			s = null;
			isCorner = false;
			nextLine = null;
			for (Node next : cur.links.values()) {
				if (next.directions.containsKey(Direction.S)) {
					continue;
				} else if (next.totalLinks() == 2) {
					s = next;
					isCorner = true;
				} else if (next.totalLinks() == 3) {
					s = next;
				} else {
					e = next;
				}
			}
			//log("Setting w-border", cur, "e:", e, "s:", s);
			cur.setDirectionOf(Direction.E, e);
			cur.setDirectionOf(Direction.S, s);
			cur = e;
			if (!isCorner)
				nextLine = s;

			isCorner = false;
			while (!isCorner) {
				e = null;
				s = null;
				for (Node next : cur.links.values()) {
					if (next.directions.containsKey(Direction.E) || next.directions.containsKey(Direction.S)) {
						continue;
					} else if (next.totalLinks() == 2) {
						log("unexpected:", cur, next);
					} else if (next.totalLinks() == 3 && next.freeLinks() == 2) {
						e = next;
						isCorner = true;
					} else if (next.totalLinks() == 3 && next.freeLinks() == 3) {
						// last line
						s = next;
					} else if (next.totalLinks() == 4 && next.freeLinks() == 3) {
						e = next;
					} else {
						s = next;
					}
				}
				//log("Setting node", cur, "e:", e, "s:", s);
				cur.setDirectionOf(Direction.E, e);
				cur.setDirectionOf(Direction.S, s);
				cur = e;
			}
			// last element
			s = null;
			for (Node next : cur.links.values()) {
				if (next.directions.containsKey(Direction.E) || next.directions.containsKey(Direction.S)) {
					continue;
				} else {
					s = next;
				}
			}
			//log("Setting e-border", cur, "s:", s);
			cur.setDirectionOf(Direction.S, s);
		}

		for (int flipx = 1; flipx > -2; flipx -= 2) {
			for (int flipy = 1; flipy > -2; flipy -= 2) {
				int dx = 11 - flipx * nodes.get(1).coordinates.x();
				int dy = 20 - flipy * nodes.get(1).coordinates.y();
				if (
						flipx * nodes.get(2).coordinates.x() + dx == 10
								&& flipy * nodes.get(2).coordinates.y() + dy == 22
								&& flipx * nodes.get(3).coordinates.x() + dx == 12
								&& flipy * nodes.get(3).coordinates.y() + dy == 20
				) {
					log("Found transform", flipx, flipy, dx, dy);
					log("Target 7 at ", flipx * nodes.get(7).coordinates.x() + dx, ",",
							flipy * nodes.get(7).coordinates.y() + dy);
					return flipx * nodes.get(7).coordinates.x() + dx;
				}
			}
		}
		for (int flipx = 1; flipx > -2; flipx -= 2) {
			for (int flipy = 1; flipy > -2; flipy -= 2) {
				int dx = 11 - flipx * nodes.get(1).coordinates.y();
				int dy = 20 - flipy * nodes.get(1).coordinates.x();
				if (
						flipx * nodes.get(2).coordinates.y() + dx == 10
								&& flipy * nodes.get(2).coordinates.x() + dy == 22
								&& flipx * nodes.get(3).coordinates.y() + dx == 12
								&& flipy * nodes.get(3).coordinates.x() + dy == 20
				) {
					log("Found transform", flipx, flipy, dx, dy);
					log("Target 7 at ", flipx * nodes.get(7).coordinates.y() + dx, ",",
							flipy * nodes.get(7).coordinates.x() + dy);
					return flipx * nodes.get(7).coordinates.y() + dx;
				}
			}
		}
		log("(1)", nodes.get(1).coordinates);
		log("(2)", nodes.get(2).coordinates);
		log("(3)", nodes.get(3).coordinates);
		log("(2026)", nodes.get(2026).coordinates);

		for (int flipx = 1; flipx > -2; flipx -= 2) {
			for (int flipy = 1; flipy > -2; flipy -= 2) {
				int dx = 47 - flipx * nodes.get(1).coordinates.x();
				int dy = 30 - flipy * nodes.get(1).coordinates.y();
				if (
						flipx * nodes.get(2).coordinates.x() + dx == 29
						&& flipy * nodes.get(2).coordinates.y() + dy == 59
						&& flipx * nodes.get(3).coordinates.x() + dx == 56
						&& flipy * nodes.get(3).coordinates.y() + dy == 35
				) {
					log("Found transform", flipx, flipy, dx, dy);
					log("Target 2026 at ", flipx * nodes.get(2026).coordinates.x() + dx, ",",
							flipy * nodes.get(2026).coordinates.y() + dy);
					return flipx * nodes.get(2026).coordinates.x() + dx;
				}
			}
		}
		for (int flipx = 1; flipx > -2; flipx -= 2) {
			for (int flipy = 1; flipy > -2; flipy -= 2) {
				int dx = 47 - flipx * nodes.get(1).coordinates.y();
				int dy = 30 - flipy * nodes.get(1).coordinates.x();
				if (
						flipx * nodes.get(2).coordinates.y() + dx == 29
						&& flipy * nodes.get(2).coordinates.x() + dy == 59
						&& flipx * nodes.get(3).coordinates.y() + dx == 56
						&& flipy * nodes.get(3).coordinates.x() + dy == 35
				) {
					log("Found transform", flipx, flipy, dx, dy);
					log("Target 2026 at ", flipx * nodes.get(2026).coordinates.y() + dx, ",",
							flipy * nodes.get(2026).coordinates.x() + dy);
					return flipx * nodes.get(2026).coordinates.y() + dx;
				}
			}
		}
		throw new RuntimeException("No transformation found");
	}

	static Map<Integer, Node> parse(String[] in) {
		Map<Integer, Node> nodes = new HashMap<>();
		for (String l : in) {
			int[] parts = Arrays.stream(l.split("[-,]")).mapToInt(Integer::parseInt).toArray();
			Node a = nodes.computeIfAbsent(parts[0], Node::new);
			for (int i = 1; i < parts.length; i++) {
				Node b = nodes.computeIfAbsent(parts[i], Node::new);
				a.addLink(b);
			}
		}
		return nodes;
	}

	static class Node {
		final int id;
		final Map<Integer, Node> links;
		final Map<Direction, Integer> directions;
		Point coordinates;

		Node(int id) {
			this.id = id;
			links = new HashMap<>();
			directions = new EnumMap<>(Direction.class);
		}

		void addLink(Node x) {
			if (links.containsKey(x.id))
				return;
			if (links.size() >= 4)
				throw new RuntimeException("Node " + id + " has already 4 links, would get another " + x.id);
			links.put(x.id, x);
			x.addLink(this);
		}

		void removeLink(int x) {
			if (!links.containsKey(x))
				return;
			Node other = links.remove(x);
			other.removeLink(id);
		}

		void removeAllLinks() {
			Integer[] ids = links.keySet().toArray(new Integer[0]);
			for (int n : ids)
				removeLink(n);
		}

		int totalLinks() {
			return links.size();
		}

		int freeLinks() {
			return links.size() - directions.size();
		}

		public String toString() {
			StringBuilder sb = new StringBuilder();
			for (int i : links.keySet()) {
				if (!sb.isEmpty())
					sb.append(",");
				sb.append(i);
			}
			if (coordinates != null)
				return id + "(" + coordinates.x() + "," + coordinates.y() + ")-" + sb.toString();
			else
				return id + "(...)-" + sb.toString();
		}

		public void setDirectionOf(Direction d, Node target) {
			if (!links.containsKey(target.id))
				throw new RuntimeException(this.id + ":" + target.id + " is not a valid link");
			if (directions.containsKey(d))
				throw new RuntimeException(this.id + ":" + "Direction " + d + " is already set");
			if (target.coordinates != null && !target.coordinates.equals(this.coordinates.applyDirection(d)))
				throw new RuntimeException(target.id + ":" + "Coordinates already set to " + target.coordinates);

			this.directions.put(d, target.id);
			target.directions.put(d.inverse(), this.id);
			target.coordinates = this.coordinates.applyDirection(d);
		}
	}
}
