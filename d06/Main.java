record Connection(String from, String to) {
}

Stream<Connection> parse(String line){
	String[] s1 = line.split("-");
	String from = s1[0];
	String[] s2 = s1[1].split(",");
	return Arrays.stream(s2).flatMap(to -> Stream.of(new Connection(from, to), new Connection(to, from)));
}

int calcCenterScore(String id, Map<String, Set<String>> connections, Map<String, Integer> scores) {
	IO.println("calcCenterScore: " + id);
	if(scores.containsKey(id)) return scores.get(id);
	if(connections.get(id).size() == 2) {
		scores.put(id, 0);
		return 0;
	}
	var neighborScores = connections.get(id).stream().mapToInt(i -> calcCenterScore(i, connections, scores));

	int score = neighborScores.min().getAsInt()+1;
	scores.put(id, score);
	return score;
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt"));

	Map<String, Set<String>> connections = lines.flatMap(line -> parse(line))
		.collect(Collectors.groupingBy(Connection::from, Collectors.mapping(Connection::to, Collectors.toSet())));

	Map<String, Integer> scores = new HashMap<>();


	while(connections.size()>1){
		int lowestConnections = connections.values().stream().mapToInt(Set::size).min().getAsInt();
		IO.println("lowestConnections: " + lowestConnections);
		var corners = connections.entrySet().stream()
			.filter(e -> e.getValue().size() == lowestConnections)
			.map(Map.Entry::getKey)
			.toList();
		IO.println("corners: " + corners);
		for(var corner : corners) { 
			connections.remove(corner);
			for(var connection : connections.values()) {
				connection.remove(corner);
			}
		}

	}
	var centerLight = connections.keySet().stream().findAny().get();

	IO.println(centerLight);
}
