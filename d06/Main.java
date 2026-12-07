record Connection(String from, String to) { }

record Vec(int x, int y) {}

Stream<Connection> parse(String line){
	String[] s1 = line.split("-");
	String from = s1[0];
	String[] s2 = s1[1].split(",");
	return Arrays.stream(s2).flatMap(to -> Stream.of(new Connection(from, to), new Connection(to, from)));
}

void main() throws Exception {
	var lines = Files.lines(Path.of("test.txt"));

	Map<String, List<String>> connections = lines.flatMap(line -> parse(line))
		.collect(Collectors.groupingBy(Connection::from, Collectors.mapping(Connection::to, Collectors.toList())));

	Map<String, Vec> coords = new HashMap<>();

	var corners = connections.entrySet().stream()
		.filter(e -> e.getValue().size() == 2)
		.map(Map.Entry::getKey)
		.toList();

	var origin = corners.get(0);
	coords.put(origin, new Vec(0, 0));
	var next = connections.get(origin).get(0);
	int x = 1;
	coords.put(next, new Vec(x, 0));
	while(null != next) {
		var opts = connections.get(next);
		next = null;
		for(var opt : opts){
			if(coords.containsKey(opt)) continue;
			if(connections.get(opt).size() <= 3) {
				next = opt;
				coords.put(opt, new Vec(x+1, 0)); // along the edge
			} else if(connections.get(opt).size() == 4)
				coords.put(opt, new Vec(x, 1)); 
		}
		x++;
	}
	coords.put(connections.get(origin).get(1), new Vec(0, 1));


	IO.println(coords);
}
