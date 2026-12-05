
// [A]: When pressed, appends A to the displayed value. (If the displayed value was 0, it is replaced with A instead.) So, if the screen currently shows 0, pushing [3] once would change the value to 3, and pushing it a second time would change the value to 33.
// [*A]: When pressed, multiplies the displayed value by A. If the screen currently shows 0, pushing [*11] once would leave the value as 0; if the screen currently shows 123, pushing [*11] would change the value to 1353.
// [/A]: When pressed, divides the displayed value by A, rounded down. If the screen currently shows 118, pushing [/7] would change the value to 16; pushing [/7] again would change the value to 2.
// [A->B]: When pressed, replaces all instances of A in the displayed value with B. If the screen currently shows 101, pushing [1->8] would change the value to 808. If the screen currently shows 0, pushing [0->8] would change the value to 8.
// [oct]: When pressed, replaces the displayed value with the digits of its octal representation. If the screen currently shows 123, pushing [oct] would change the value to 173; pushing [oct] a second time would change the value to 255.
// [bksp]: When pressed, removes the rightmost digit of the displayed value. (If the displayed value only had one digit, the value becomes 0 instead.) If the screen currently shows 26, pushing [bksp] would change the value to 2; pushing [bksp] a second time would change the value to 0, and pushing [bksp] again would leave the value as 0.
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

Set<Integer> possibilities(List<Button> buttons, int steps) {
	if (steps == 0) return Set.of(0);
	Set<Integer> start = possibilities(buttons, steps-1);
	Set<Integer> result = new HashSet<>();
	for(Button btn : buttons) {
		for(int i : start) {
			result.add(btn.apply(i));
		}
	}
	result.addAll(start);
	return result;
}

void main() throws Exception {
	var line = Files.lines(Path.of("input.txt")).findFirst().get();
	var buttons = Arrays.stream(line.split(" ")).map(s -> parse(s)).toList();
	IO.println(buttons);
	var nums = possibilities(buttons, 3);
	IO.println(nums);

	IO.println(nums.stream().mapToInt(i->i).sum());

}
