boolean test(String line, String instructions){
	for(int i = 0; i < line.length(); i++) {
		if(line.charAt(i)=='?') continue;
		if(line.charAt(i)!=instructions.charAt(i % instructions.length())) return false;
	}
	return true;
}

Optional<Character> allSameOrQuestion(List<Character> cs){
	var set = new HashSet<>(cs);
	set.remove('?');
	if(set.size() == 1) return set.stream().findAny();
	if(set.size() == 0) return Optional.of('?');
	return Optional.empty();
}

Optional<String> possibleInstrsWithGaps(String line, int sublength) {
	StringBuilder sb = new StringBuilder();
	for(int i = 0; i < sublength; i++) {
		List<Character> cs = new ArrayList<>();
		for(int j = 0; j <= (line.length() / sublength); j++) {
			try{
				cs.add(line.charAt(i+(j*sublength)));
			} catch (IndexOutOfBoundsException e) {
				// IO.println(e.getMessage());
			}
		}
		var allSameOrQuestion = allSameOrQuestion(cs);
		if(allSameOrQuestion.isEmpty()) return Optional.empty();
		sb.append(allSameOrQuestion.get());
	}
	return Optional.of(sb.toString());
}

Stream<String> possibleInstrs(String instrsWithGaps){
	if(!instrsWithGaps.contains("?")) return Stream.of(instrsWithGaps);
	// List<String> result = new ArrayList<>();
	// for(int i = 0; i < instrsWithGaps.length(); i++) {
	// 	if(instrsWithGaps.charAt(i) != '?') continue;
	//
	// 	for(char opt : List.of('r', 'o', 'y', 'g', 'b', 'v')) {
	// 		for(String rest : possibleInstrs(instrsWithGaps.substring(i+1)).toList()) {
	// 			result.add(instrsWithGaps.substring(0,i) + opt + rest);
	// 		}
	// 	}
	// }
	//
	// return result.stream();

	int i = instrsWithGaps.indexOf('?');
	return Stream.of(instrsWithGaps.substring(0,i)).parallel()
		.flatMap(s -> Stream.of('r', 'o', 'y', 'g', 'b', 'v').map(c -> s+c))
		.flatMap(s -> possibleInstrs(instrsWithGaps.substring(i+1)).map(s2 -> s+s2));

}

int shortest(String line){
	IO.println("shortest: " + line);
	for(int sublength = 1; sublength <= line.length(); sublength++) {
		IO.println("sublength: " + sublength);
		Optional<String> instrsWithGaps = possibleInstrsWithGaps(line, sublength);
		IO.println("instrsWithGaps: " + instrsWithGaps);
		if(instrsWithGaps.isEmpty()) continue;
		
		OptionalInt shortest = instrsWithGaps.stream()
			.flatMap(s -> possibleInstrs(s))
			.filter(s -> test(line, s))
			.mapToInt(String::length)
			.min();
		if(shortest.isPresent()) return shortest.getAsInt();
	}
	throw new RuntimeException("no shortest found");
}

void main() throws Exception {
	String line = Files.lines(Path.of("input.txt")).collect(Collectors.joining());

	IO.println(shortest(line));
}
