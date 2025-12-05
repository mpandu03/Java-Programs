import java.util.Scanner;
public class PrimePalindrome{
	boolean isPrime(int n){
		if (n%2==0 && n!=2 || n==1){
			return false;
		}
		else{
			for(int i=3;i<=Math.sqrt(n);i++){
				if(n%i==0){
					return false;
				}
				return true;
			}
			return true;
		}
	}

		boolean isPalindrome(int n){
			int rev=0;
			int num = n;
			while(num>0){
				int rem=num%10;
				rev=rev*10+rem;
				num/=10;
			}
			if(rev==n){
				return true;
			}
			return false;
		}
		public int primePalindrome(int n){
			if (isPalindrome(n)&&isPrime(n)){
				return n;
			}
			return n++;
		}
		public static void main(String[] args){
			Scanner in = new Scanner (System.in);
			int n = in.nextInt();
			PrimePalindrome Obj = new PrimePalindrome();
			System.out.println(Obj.primePalindrome(n));
		}

}

