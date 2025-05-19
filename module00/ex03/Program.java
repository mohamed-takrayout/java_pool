package module00.ex03;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Program{
	public static void main(String[] args){
		Integer minNumber = 0;
		Integer temp;
		Integer j = 1;
		String str = new String();
		Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);
		Map<Integer, String> resultData = new HashMap<>();

		while (true){
			System.out.print("-> ");
			str = sc1.nextLine();
			if (str.equals("42") || j > 18)
				break ;
			String[] weeks = str.split(" ");
			if (!weeks[0].equals("Week") || !weeks[1].equals(j.toString()))
			{

				// System.out.println("week[0] : "+ weeks[0]+ " sssss "+ weeks[0].equals("Week"));
				// System.out.println("week[1] : "+ weeks[1]+ " sssss "+ weeks[1] == j.toString());
				System.err.println("IllegalArgument");
				sc.close();
				sc1.close();
				System.exit(-1);
			}
			System.out.print("-> ");
			for (int i = 0; i < 5; i++){
				temp = sc.nextInt();
				// System.out.println("number " + i + " : " + temp);
				if (i == 0){
					minNumber = temp;
				}
				else if (temp < minNumber) {
					minNumber = temp;
				}
			}
			System.out.println("str : " + str);
			resultData.put(j, "=========".substring(0,minNumber));
			j++;
		}
		sc.close();
		sc1.close();
		for (int i = 0; i < resultData.size(); i++){
			System.out.println("Week "+ resultData.get(i + 1)+ ">");
		}
	}
}