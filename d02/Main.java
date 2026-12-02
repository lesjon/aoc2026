int step(char c){
	return  switch(c) {
		case 'r' -> 0;
		case 'o' -> 1;
		case 'y' -> 2;
		case 'g' -> 3;
		case 'b' -> 4;
		case 'v' -> 5;
		default -> throw new RuntimeException("unkown char: " + c);
	};
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt"));
	var line = lines.findFirst().get();
	int current = 0;
	int dist = 0;
	for(char c : line.toCharArray()) {
		IO.println("c: " + c);
		int next = step(c);
		if(next <= current) dist += 6;
		dist += next - current;
		current = next;
		IO.println("current:" + current);
	}
	var result = dist;

	IO.println(result);
}
