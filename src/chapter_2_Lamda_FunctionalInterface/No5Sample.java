package chapter_2_Lamda_FunctionalInterface;

class No5Sample {
	private int num;

	public No5Sample(int num) {
		this.num = num;
	}

	public boolean equals(Object obj) {
		if (obj instanceof No5Sample == false) {
			return false;
		}

		if (this.num == ((No5Sample) obj).num) {
			return true;
		}
		return false;

	}
}
