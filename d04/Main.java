boolean test(String line, String instructions){
	var chars = line.toCharArray();
	for(int i = 0; i < chars.length; i++) {
		if(chars[i]=='?') continue;
		if(chars[i]!=instructions.charAt(i % instructions.length())) return false;
	}
	return true;
}

Stream<String> possibleInstrs(String instrsWithGaps){
	if(!instrsWithGaps.contains("?")) return Stream.of(instrsWithGaps);
	List<String> result = new ArrayList<>();
	for(int i = 0; i < instrsWithGaps.length(); i++) {
		if(instrsWithGaps.charAt(i) != '?') continue;

		for(char opt : List.of('r', 'o', 'y', 'g', 'b', 'v')) {
			for(String rest : possibleInstrs(instrsWithGaps.substring(i+1)).toList()) {
				result.add(instrsWithGaps.substring(0,i) + opt + rest);
			}
		}
	}
	
	return result.stream();
}

int shortest(String line){
	for(int sublength = 1; sublength <= line.length(); sublength++) {
		String instrsWithGaps = line.substring(0, sublength);
		// IO.println("instrsWithGaps: "+ instrsWithGaps);
		OptionalInt shortest = possibleInstrs(instrsWithGaps)
			.filter(s -> test(line, s))
			.mapToInt(String::length)
			.min();
		if(shortest.isPresent()) return shortest.getAsInt();
	}
	throw new RuntimeException("no shortest found");
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt")).toList();
	var result = 0;

	for(String line : lines) {
		// IO.println(line);
		result += shortest(line);
		// IO.println(result);
	}
	IO.println(result);
}
