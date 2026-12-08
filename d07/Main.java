record Vec(int x, int y) {
	Vec add(Vec o) {
		return new Vec(x+o.x, y+o.y);
	}
	Vec middle(Vec o) {
		return new Vec(x+(o.x-x)/2, y+(o.y-y)/2);

	}
}
sealed interface Location {
	String id();
	Vec vec();
	static Map<String, List<Location>> locations = new HashMap<>();
}

record Coordinates(String id, Vec vec) implements Location {}

record DistanceFrom(String id, Vec diff, String to) implements Location {
	public Vec vec() {
		IO.println(this);
		for(Location l : locations.get(to)) {
			try {
				return l.vec().add(diff);
			} catch (Exception e) {
				IO.println(e);
			}
		}
		throw new IllegalStateException();
	}
}

record Between(String id, String start, String end) implements Location {
	public Vec vec() {
		IO.println(this);
		for(Location s : locations.get(start)) {
			try{
				for(Location e : locations.get(end)) {
					try {
						return s.vec().middle(e.vec());
					} catch (Exception ex) {
						IO.println(ex);
					}
				}
			} catch (Exception e) {
				IO.println(e);
			}
		}
		throw new IllegalStateException();
	}
}

Location parse(String line){
	String[] s1 = line.split(" is ");
	String id = s1[0];
	if(s1[1].startsWith("at")) {
		String[] coordinates = s1[1].substring(3).split(",");
		Vec vec = new Vec(Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1]));
		return new Coordinates(id, vec);
	} else if(s1[1].startsWith("between")) {
		String[] ids = s1[1].substring(8).split(" and ");
		return new Between(id, ids[0], ids[1]);
	}
	String[] s2 = s1[1].split(" from ");
	String[] coordinates = s2[0].split(",");
	Vec dist = new Vec(Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1]));
	return new DistanceFrom(id, dist, s2[1]);
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt"));

	Location.locations.putAll(lines.map(s -> parse(s)).collect(Collectors.groupingBy(Location::id)));

	for(Location l : Location.locations.get("X")){
		IO.println(l);
		try {
			IO.println(l.vec());
		} catch (Exception e) {
			IO.println(e);
		}
	}
}
