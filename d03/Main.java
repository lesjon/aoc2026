record Tree(int x, int y){};

void draw(Set<Tree> trees, List<Tree> square, int maxX, int maxY){
	for(int y = 0; y < maxY; y++){
		for(int x = 0; x < maxX; x++){
			if(square.contains(new Tree(x,y))) {
				IO.print('S');
			} else if(trees.contains(new Tree(x,y))) {
				IO.print('#');
			} else IO.print('.');
		}
		IO.println();
	}
}

boolean isTreeSquare(Set<Tree> trees, int x, int y, int xSize, int ySize) {
	// IO.println("x: " + x + ",y: " + y + ", xSize:" + xSize + ", ySize: "+ ySize);
	List<Tree> treeSquare = List.of(new Tree(x,y), new Tree(x+xSize,y+ySize), new Tree(x+xSize-ySize,y+ySize+xSize), new Tree(x-ySize,y+xSize));
	// draw(trees, treeSquare, 5,5);
	return trees.containsAll(treeSquare);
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
			for(int ySize = 0; y+ySize < maxY; ySize++){
				for(int xSize = 1; x+xSize < maxX; xSize++){
					if(!trees.contains(new Tree(x,y))) continue;
					if(isTreeSquare(trees, x, y, xSize, ySize)) {
						result++;
						IO.println("result!");
					}
				}
			}
		}
	}

	IO.println(result);
}
