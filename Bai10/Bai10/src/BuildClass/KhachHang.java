package BuildClass;

import java.util.Scanner;

public class KhachHang {
	// Thuoc tinh
	protected String tenChuHo337;
	protected int soNha337;
	protected String maCongTo337;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public KhachHang() {

	}

	// Ham khoi tao co doi so
	public KhachHang(String tenChuHo337, int soNha337, String maCongTo337) {
		this.tenChuHo337 = tenChuHo337;
		this.soNha337 = soNha337;
		this.maCongTo337 = maCongTo337;
	}

	// Ham nhap
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo337 = sc337.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha337 = sc337.nextInt();
		sc337.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo337 = sc337.nextLine();
	}

	// Ham hien thi
	public void hienThiThongTin337() {
		System.out.println("\tTen chu ho: " + tenChuHo337);
		System.out.println("\tSo nha: " + soNha337);
		System.out.println("\tMa cong to: " + maCongTo337);
	}
}
