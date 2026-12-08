record Parsed(String seed, int start, int length){}

Parsed parse(Stream<String> lines){
	String seed = null;
	int start = 0;
	int length = 0;
	for(String line : lines.toList()) {
		if(line.startsWith("Seed: ")) seed = line.substring("Seed: ".length());
		if(line.startsWith("Password start: ")) start = Integer.parseInt(line.substring("Password start: ".length()));
		if(line.startsWith("Password length: ")) length = Integer.parseInt(line.substring("Password length: ".length()));
	}
	return new Parsed(seed, start, length);
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt"));
	Parsed parsed = parse(lines);

	IO.println(parsed);

	StringBuilder sb = new StringBuilder(parsed.seed());
	int n = 1;
	while(sb.length() < parsed.start + parsed.length) {
		IO.println(sb);
		for(int i = 2 * n-1; i >= n; i--) {
			IO.println("i: " + i);
			sb.append(sb.charAt(i-1));
		}
		n++;
	}

	IO.println(sb.substring(parsed.start-1, parsed.start-1 + parsed.length));

}
