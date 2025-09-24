import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {

	public static void main(String[] args) {

		System.out.println("サイコロを振りますか？");
		Scanner sc = new Scanner(System.in);
		Random ran = new Random();
		System.out.println("振る(Y)　振らない(N)");
		int ransu =0;
		
		
		while(true) {
			String input = sc.nextLine();
			if(input.equals("Y")) {
				ransu = ran.nextInt(6)+1;
				break;
			}else if(input.equals("N")) {
				System.out.println("サイコロを振らずに終了します");
				return;
			}else {
				System.out.println("YかNを入力してください");
			}
		}	
		
		System.out.println("出た目は"+ransu+"です");
		
		
		sc.close();
	}
}
