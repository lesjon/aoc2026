int step(int c){
	return  switch(c) {
		case 'r' -> 6;
		case 'o' -> 1;
		case 'y' -> 2;
		case 'g' -> 3;
		case 'b' -> 4;
		case 'v' -> 5;
		default -> throw new RuntimeException("unkown char: " + c);
	};
}

void main() throws Exception {
	var lines = Files.lines(Path.of("test.txt"));
	var line = lines.findFirst().get();

	int current = 0;
	int dist = 0;
	var steps = line.chars().map(c  -> step(c)).sorted().toArray();


	for(int i = steps.length-1; i>= 0; i--) {
		int next = steps[i];
		if(next <= current) dist += 6;
		dist += next - current;
		current = next;
		IO.println("current:" + current);
	}
	var result = dist;

	IO.println(result);
}
