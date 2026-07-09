import java.util.Scanner;

public class FiboNumber {
    	public static int fibo(int n)
	{	

		if(n==1 || n==2)
		{
			return 1;
		}
		return fibo(n-1)+fibo(n-2); 

	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int ans = fibo(n);
		System.out.println(ans);


//-------------without function or recursion--------------->>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>


        		
		// Scanner sc = new Scanner(System.in);
		// int n = sc.nextInt();
		// int a=1;
		// int b=1;
		// if(n==1 || n==2)
		// {
		// 	System.out.println("1");
		// 	return;
		// } 
		// int ans=0;
		// for(int i=3;i<=n;i++)
		// {
		// 	ans=a+b;
		// 	a=b;
		// 	b=ans;
		// }
		// System.out.println(ans);
	}
}
