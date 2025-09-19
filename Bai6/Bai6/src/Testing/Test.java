package Testing;

import java.util.Scanner;
import Class.KhachSan;

public class Test {
	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		KhachSan ql337 = new KhachSan();

		ql337.nhapDanhSach337(sc337);

		System.out.print("Nhap vao khach tro can tinh tien (CMND): ");
		int cmnd337 = sc337.nextInt();

		System.out.println("==> Tong tien la: " + ql337.tinhTien337(cmnd337));

		sc337.close();
	}
}
