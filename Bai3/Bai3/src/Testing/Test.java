package Testing;

import java.util.Scanner;
import Class.QuanLySach;

public class Test {

	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		QuanLySach qls337 = new QuanLySach();

		qls337.nhapDanhSachTL(sc337);

		System.out.print("\n\nNhap vao loai tai lieu can tim: ");
		String loai337 = sc337.nextLine();
		qls337.timLoaiTL(loai337);

		System.out.print("\n\nNhap vao ma tai lieu can tim: ");
		String maTL337 = sc337.nextLine();
		qls337.timMaTL(maTL337);

		sc337.close();
	}
}
