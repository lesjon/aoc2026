record Pos(int x, int y){
	List<Pos> neighbors() {
		return List.of(new Pos(x+1, y), new Pos(x, y+1), new Pos(x-1, y), new Pos(x,y-1));
	}
}

record Region(List<String> lines) {
	List<Pos> findRobots() {
		IO.println("findRobots");
		List<Pos> result = new ArrayList<>();
		for(int y = 0; y < lines.size(); y++) {
			for(int x = 0; x < lines.get(y).length(); x++) {
				Pos p = new Pos(x,y);
				if(this.at(p) == '@') result.add(p);
			}
		}
		IO.println(result);
		return result;
	}

	long regionInstructions() {
		IO.println("regionInstructions");
		long result = 0;
		for(Pos robot : this.findRobots()) {
			result += this.robotInstructions(robot);
		}
		return result;
	}

	long robotInstructions(Pos robot) {
		IO.println("robotInstructions");
		PriorityQueue<List<Pos>> paths = new PriorityQueue<>(Comparator.comparing(List::size));
		paths.add(List.of(robot));
		while(paths.size() > 0) {
			IO.println("paths.size(): " +  paths.size());
			List<Pos> path = paths.poll();
			for(Pos n : path.get(path.size()-1).neighbors()){
				IO.println("n: " + n);
				if(n.y < 0 || n.y >= this.lines.size()) {
					IO.println("y is out of bounds");
					continue;
				}
				if(n.x < 0 || n.x >= this.lines.get(n.y).length()) {
					IO.println("x is out of bounds");
					continue;
				}
				if(path.contains(n)) {
					IO.println("n is already in path");
					continue;
				}
				if(this.isShelter(n)) return path.size();
				if(this.isPath(n)) {
					List<Pos> nextPath = new ArrayList<>(path);
					nextPath.add(n);
					paths.add(nextPath);
				}
			}
		}
		throw new RuntimeException("no path found");
	}

	boolean isRobot(Pos pos) {
		if(this.at(pos) == '@') return true;
		return false;
	}

	boolean isShelter(Pos pos) {
		if(this.at(pos) == 'S') return true;
		return false;
	}

	boolean isPath(Pos pos) {
		if(Set.of('.','S','@').contains(this.at(pos))) return true;
		return false;
	}

	char at(Pos pos) {
		return this.lines.get(pos.y).charAt(pos.x);
	}
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt")).toList();

	List<String> regionLines = new ArrayList<>();
	List<Region> regions = new ArrayList<>();
	for(String line : lines) {
		if(line.isBlank()) {
			regions.add(new Region(regionLines));
			regionLines = new ArrayList<>();
		}
		regionLines.add(line);
	}
	regions.add(new Region(regionLines));
	regionLines = new ArrayList<>();
	IO.println(regions);
	var result = regions.stream().mapToLong(Region::regionInstructions).reduce(1l, (l,r) -> l*r);
	IO.println(result);
}
