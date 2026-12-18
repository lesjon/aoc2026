void main() throws Exception {
	var lines = Files.lines(Path.of("input.txt")).toList();
	long acc = 2026;
	for(String line : lines) {
		int conditionI = line.indexOf(" if");
		Optional<String> conditionSO = conditionI > 0 ? Optional.of(line.substring(conditionI)) : Optional.empty();
		String op;
		if(conditionI > 0) {
			op = line.substring(6, conditionI);
		}else {
			op = line.substring(6);
		}
		if(conditionSO.isPresent()) {
			String conditionS = conditionSO.get();
			IO.println(conditionS);
			if(conditionS.contains(" > ")) {
				String n = conditionS.split(" ")[4];
				IO.println(n);
				if(!(acc > Long.parseLong(n))){
					continue;
				}
			} else if(conditionS.contains(" < ")) {
				String n = conditionS.split(" ")[4];
				IO.println(n);
				if(!(acc < Long.parseLong(n))){
					continue;
				}
			}
		}

		if(op.contains(" + ")) {
			int i = op.indexOf("+");
			acc += Long.parseLong(op.substring(i+2));
		} else if(op.contains(" - ")) {
			String i = op.split(" ")[0];
			acc = Long.parseLong(i) - acc;
		}
	}

	IO.println(acc);
}
