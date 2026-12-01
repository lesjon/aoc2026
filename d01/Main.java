void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt"));
	Map<String, Long> counts = lines.collect(Collectors.groupingBy(i -> i, Collectors.counting()));
	var result = counts.entrySet().stream().sorted(Map.Entry.comparingByValue())
		.limit(3)
		.map(Map.Entry::getKey)
		.map(Integer::parseInt)
		.reduce(1, (l,r) -> l*r);

	IO.println(result);
}
