package Class;

import java.util.Scanner;

public class CBGV extends Nguoi {
	// thuoc tinh
	private double luongCung337;
	private double thuong337;
	private double phat337;
	private double luongThucLinh337;

	// phuong thuc
	public CBGV() {

	}

	// ham nhap
	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);

		System.out.print("\tNhap luong cung: ");
		luongCung337 = sc337.nextDouble();
		sc337.nextLine();

		System.out.print("\tNhap thuong: ");
		thuong337 = sc337.nextDouble();
		sc337.nextLine();

		System.out.print("\tNhap phat: ");
		phat337 = sc337.nextDouble();
		sc337.nextLine();

		// tinh luong
		luongThucLinh337 = luongCung337 + thuong337 - phat337;
	}

	// ham hien thi thong tin
	public void hienThiThongTin337() {
		super.hienThiThongTin337();

		System.out.println("\tLuong cung: " + luongCung337);
		System.out.println("\tThuong: " + thuong337);
		System.out.println("\tPhat: " + phat337);
		System.out.println("\tLuong thuc linh: " + luongThucLinh337);
	}

	// ham lay ra thong tin ve luong thuc linh
	public double getLuongThucLinh337() {
		return luongThucLinh337;
	}
}
