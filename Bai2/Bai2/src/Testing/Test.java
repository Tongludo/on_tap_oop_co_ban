package Testing;

import java.util.Scanner;
import Class.QLCB;

public class Test {
	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		QLCB qlcb337 = new QLCB();

		qlcb337.nhapDanhSach337(sc337);

		System.out.print("Nhap vao ho ten can tim kiem: ");
		String name337 = sc337.nextLine();

		qlcb337.timKiemCanBo337(name337);

		sc337.close();
	}
}
