
public class Exp5_2 {

	public static void main(String[] args) {
		
		if( 3 > args.length) {
			System.out.println("整数を３つ指定してください");
			System.out.println("プログラムを終了します");
			return;
		}
		
		
		
		int sum =0;
		for(int i=0;i<args.length;i++) {
			sum = sum + Integer.parseInt(args[i]);
		}
		
		System.out.println(sum);
		
	}

}
