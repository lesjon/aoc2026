
sealed interface Button {
	int apply(int i);
}

record Append(int value) implements Button {
	public int apply(int i) {
		return 10*i+value;
	}
}

record Multiply(int value) implements Button {
	public int apply(int i) {
		return i*value;
	}
}

record Divide(int value) implements Button {
	public int apply(int i) {
		return i/value;
	}
}

record Replace(char l, char r) implements Button {
	public int apply(int i) {
		return Integer.parseInt(Integer.toString(i).replace(l,r));
	}
}

record Oct() implements Button {
	public int apply(int i) {
		return Integer.parseInt(String.format("%o", i));
	}
}

record Bksp() implements Button {
	public int apply(int i) {
		return i / 10;
	}
}

Button parse(String s) {
	if(s.charAt(1) == '*') return new Multiply(Integer.parseInt(s.substring(2,s.length()-1)));
	if(s.charAt(1) == '/') return new Divide(Integer.parseInt(s.substring(2,s.length()-1)));
	if(s.contains("->")) return new Replace(s.charAt(1), s.charAt(4));
	if(s.contains("oct")) return new Oct();
	if(s.contains("bksp")) return new Bksp();
	return new Append(s.charAt(1) - '0');
}

Set<Integer> possibilities(List<Button> buttons, Set<Integer> nums) {
	Set<Integer> result;
	boolean foundNew;
	do { 
		foundNew = false;
		result = new HashSet<>();
		for(Button btn : buttons) {
			for(int i : nums) {
				int next = btn.apply(i);
				if(next > 9999) continue;
				if(nums.contains(next)) continue;
				result.add(next);
				foundNew = true;
			}
		}
		result.addAll(nums);
		nums = result;
		IO.println("nums:"+ nums);
	} while (foundNew);
	return result;
}

void main() throws Exception {
	var line = Files.lines(Path.of("input.txt")).findFirst().get();
	var buttons = Arrays.stream(line.split(" ")).map(s -> parse(s)).toList();
	IO.println(buttons);
	var nums = possibilities(buttons, Set.of(0));
	IO.println(nums);

	IO.println(nums.stream().mapToInt(i->i).sum());

}
