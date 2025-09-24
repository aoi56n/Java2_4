
public class Exp4_2 {

	public static void main(String[] args) {

		int[] num = {12,45,3,67,22,90,15};
		
		int max = num[0];
		
		for(int num2 : num ) {
			if(max < num2) {
				max = num2;
			}
		}
		
		System.out.println("最大値は" + max + "です。");
	}

}
