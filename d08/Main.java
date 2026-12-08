record Parsed(String seed, long start, long length, long size){

	static Parsed parse(Stream<String> lines){
		String seed = null;
		long start = 0;
		long length = 0;
		long size = 0;
		for(String line : lines.toList()) {
			if(line.startsWith("Seed: ")) seed = line.substring("Seed: ".length());
			if(line.startsWith("Password start: ")) start = 100000000000000L + Long.parseLong(line.substring("Password start: ".length()));
			if(line.startsWith("Password length: ")) length = Long.parseLong(line.substring("Password length: ".length()));
		}
		size = seed.length();
		return new Parsed(seed, start, length, size);
	}

	char charAt(long at) {
		if(at < size) return seed.charAt((int)at);
		long n = this.prev(at + 1);
		return this.charAt(n-1);
	}

	long prev(long at) {
		long n = 0;
		long dist = size;
		while(true) {
			dist += n;
			if(dist >= at) {
				return dist - at + n;
			}
			n++;
		}
	}
}

// a  b  c  d  e  a  c  b  e  d  c  c  a  e  d  e  b  c  a  e  c  d  e  b  c  a  a  c  c  d  e  b  c  d  e  a  c  c  d  e  b  b  e  d  e  a  c  c  d  e  a  cbedeaccdceacbedeacc
// 1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18
// 1  2  3  4  5  1  3  2  5  4  3  3  1  5  4  5  2  3
// 1  2  3  4  5  1  3  2  5  4  3  7  6  5  4  9  8  7
//
// 0  0  0  0  0  1  2  2  3  3  3  4  4  4  4  5  5  5
//
void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt"));
	Parsed parsed = Parsed.parse(lines);

	IO.println(parsed);
	// for(long i = 6; i < parsed.start+parsed.length; i++) {
	// 	IO.print(" " + i + "=" + parsed.prev(i));
	// }

	for(long i = parsed.start; i < parsed.start+parsed.length; i++) {
		IO.print(parsed.charAt(i-1));
	}
}
