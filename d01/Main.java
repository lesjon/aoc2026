void main() throws Exception {
	var lines = Files.lines(Path.of("test.txt"));
	Map<String, Long> counts = lines.collect(Collectors.groupingBy(i -> i, Collectors.counting()));
	var result = counts.entrySet().stream().sorted(Map.Entry.comparingByValue())
		.skip(counts.size()-3)
		.map(Map.Entry::getKey)
		.map(Integer::parseInt)
		.reduce(1, (l,r) -> l*r);

	IO.println(result);
}
