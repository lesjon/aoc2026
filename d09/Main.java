char[][] parse(Stream<String> lines){
	return lines.map(String::toCharArray).toArray(char[][]::new);
}

long time(char[][] pcb) {
	long result = 0;
	for(int y = 0; y < pcb.length; y++) {
		for(int x = 0; x < pcb[y].length; x++) {
			result += switch(pcb[y][x]) {
				case '|' -> (x * 1000 + y+1) * 2;
				case '-' -> (x * 1000 + y+1) * 3;
				case 'F' -> (x * 1000 + y+1) * 5;
				case '7' -> (x * 1000 + y+1) * 7;
				case 'L' -> (x * 1000 + y+1) * 11;
				case 'J' -> (x * 1000 + y+1) * 13;
				case '.' -> 0;
				case '#' -> 0;
				default -> throw new IllegalStateException("unkown: " + pcb[y][x]);
			};
		}
	}
	return result;
}

enum Connect {
	No,
	Yes,
	Possible;
}

Connect left(char[][] pcb, int x, int y) {
	if(x == 0) return Connect.No;
	if(Set.of('#', 'J', '7', '|').contains(pcb[y][x-1])) return Connect.No;
	if(Set.of('L', 'F', '-').contains(pcb[y][x-1])) return Connect.Yes;
	return Connect.Possible;
}

Connect right(char[][] pcb, int x, int y) {
	if(x == pcb[y].length-1) return Connect.No;
	if(Set.of('#', 'L', 'F', '|').contains(pcb[y][x+1])) return Connect.No;
	if(Set.of('J', '7', '-').contains(pcb[y][x+1])) return Connect.Yes;
	return Connect.Possible;
}

Connect top(char[][] pcb, int x, int y) {
	if(y == 0) return Connect.No;
	if(Set.of('#', 'J', 'L', '-').contains(pcb[y-1][x])) return Connect.No;
	if(Set.of('F', '7', '|').contains(pcb[y-1][x])) return Connect.Yes;
	return Connect.Possible;
}

Connect bottom(char[][] pcb, int x, int y) {
	if(y == pcb.length-1) return Connect.No;
	if(Set.of('#', '7', 'F', '-').contains(pcb[y+1][x])) return Connect.No;
	if(Set.of('J', 'L', '|').contains(pcb[y+1][x])) return Connect.Yes;
	return Connect.Possible;
}


boolean fixKnownIssues(char[][] pcb){
	boolean fixedAny = false;
	for(int y = 0; y < pcb.length; y++) {
		for(int x = 0; x < pcb[y].length; x++) {
			if(pcb[y][x] != '.') continue;
			Connect left = left(pcb, x, y);
			Connect right = right(pcb, x, y);
			Connect top = top(pcb, x, y);
			Connect bottom = bottom(pcb, x, y);
			if(top == Connect.Yes && bottom == Connect.Yes) pcb[y][x] = '|';
			if(left == Connect.Yes && right == Connect.Yes) pcb[y][x] = '-';
			if(bottom == Connect.Yes && right == Connect.Yes) pcb[y][x] = 'F';
			if(bottom == Connect.Yes && left == Connect.Yes) pcb[y][x] = '7';
			if(top == Connect.Yes && right == Connect.Yes) pcb[y][x] = 'L';
			if(top == Connect.Yes && left == Connect.Yes) pcb[y][x] = 'J';

			if((top == Connect.Yes || top == Connect.Possible) && (bottom == Connect.Yes || bottom == Connect.Possible) && left == Connect.No && right == Connect.No) pcb[y][x] = '|';
			if((left == Connect.Yes || left == Connect.Possible) && (right == Connect.Yes || right == Connect.Possible) && top == Connect.No && bottom == Connect.No) pcb[y][x] = '-';

			if((right == Connect.Yes || right == Connect.Possible) && (bottom == Connect.Yes || bottom == Connect.Possible) && left == Connect.No && top == Connect.No) pcb[y][x] = 'F';
			if((left == Connect.Yes || left == Connect.Possible) && (bottom == Connect.Yes || bottom == Connect.Possible) && top == Connect.No && right == Connect.No) pcb[y][x] = '7';

			if((top == Connect.Yes || top == Connect.Possible) && (right == Connect.Yes || right == Connect.Possible) && left == Connect.No && bottom == Connect.No) pcb[y][x] = 'L';
			if((left == Connect.Yes || left == Connect.Possible) && (top == Connect.Yes || top == Connect.Possible) && right == Connect.No && bottom == Connect.No) pcb[y][x] = 'J';
			fixedAny |= pcb[y][x] != '.';
		}
	}
	return fixedAny;
}

void display(char[][] pcb) {
	for(char[] cs : pcb) {
		IO.println(new String(cs));
	}
	IO.println();
}

void main() throws Exception {
	var lines = Files.lines(Path.of("test.txt"));
	char[][] pcb = parse(lines);

	boolean anyFixed = false;
	do {

		display(pcb);
		anyFixed = fixKnownIssues(pcb);
	} while(anyFixed);

	display(pcb);
	IO.println(time(pcb));
}
