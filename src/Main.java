import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int an;
		System.out.print("Nhap kich thuoc mang a[]: ");
		an = sc.nextInt();
		int[] a = new int[an];
		System.out.println("Nhap vao mang a[]: ");
		for(int i = 0; i < an; i++) {
			System.out.print("a[" + i + "] = ");
			a[i] = sc.nextInt();
		}
		
		int bn;
		System.out.print("Nhap kich thuoc mang b[]: ");
		bn = sc.nextInt();
		int[] b = new int[bn];
		System.out.println("Nhap vao mang b[]: ");
		for(int i = 0; i < bn; i++) {
			System.out.print("b[" + i + "] = ");
			b[i] = sc.nextInt();
		}
		
		
		System.out.println("\nMang a[] vua nhap: ");
		for(int i = 0; i < an; i++) {
			System.out.println("a[" + i + "] = " + a[i] + " ");
		}
		System.out.println("\nMang b[] vua nhap: ");
		for(int i = 0; i < bn; i++) {
			System.out.println("b[" + i + "] = " + b[i] + " ");
		}
		
		int cn = an + bn;
		int[] c = new int[cn];
		for(int i = 0; i < an; i++) {
		    c[i] = a[i];
		}
		for(int i = 0; i < bn; i++) {
		    c[an + i] = b[i];
		}
		
		System.out.println("\nMang c[]: ");
		for(int i = 0; i < cn; i++) {
			System.out.println("c[" + i + "] = " + c[i] + " ");
		}

	}
}
