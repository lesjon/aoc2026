record Tree(int x, int y){};

boolean isTreeSquare(Set<Tree> trees, int x, int y, int xSize, int ySize) {
	return trees.contains(new Tree(x,y)) && trees.contains(new Tree(x,y+ySize))
		&& trees.contains(new Tree(x+xSize,y))&& trees.contains(new Tree(x+xSize,y+ySize));
}

void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt")).toList();
	int maxX = 0;
	int maxY = 0;
	Set<Tree> trees = new HashSet<>();

	for(String line : lines) {
		var chars = line.toCharArray();
		for(int x = 0; x < chars.length; x++) {
			if(chars[x] == '#') {
				trees.add(new Tree(x, maxY));
			}
		}
		maxX = Math.max(maxX, chars.length);
		maxY++;
	}
	var result = 0;
	for(int y = 0; y < maxY-1; y++){
		for(int x = 0; x < maxX-1; x++){
			for(int size = 1; y+size < maxY && x+size < maxX; size++){
				if(isTreeSquare(trees, x,y, size, size)) {
					result++;
					IO.println("x: " + x + ",y: " + y + ", size:" + size);
				}
			}
		}
	}

	IO.println(result);
}
