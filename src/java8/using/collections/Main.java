package java8.using.collections;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(5);
		list.add(22);
		list.add(2);
		list.add(44);
		list.add(33);
		list.forEach((n)->{System.out.println(n);});
	}
}

