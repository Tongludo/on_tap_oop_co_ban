package Class;

import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen337;
	protected String ngaySinh337;
	protected String queQuan337;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen337, String ngaySinh337, String queQuan337) {
		this.hoTen337 = hoTen337;
		this.ngaySinh337 = ngaySinh337;
		this.queQuan337 = queQuan337;
	}

	// ham nhap thong tin
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh337 = sc337.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan337 = sc337.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin337() {
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tNgay sinh: " + ngaySinh337);
		System.out.println("\tQue quan: " + queQuan337);
	}
}
