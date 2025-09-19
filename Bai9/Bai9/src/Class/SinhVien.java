package Class;

import java.util.Scanner;

public class SinhVien {
	// thuoc tinh
	protected String hoTen337;
	protected String maSV337;
	protected String ngaySinh337;
	protected String lop337;

	// phuong thuc
	// ham khoi tao khong doi so
	public SinhVien() {

	}

	// ham khoi tao co doi so
	public SinhVien(String hoTen337, String maSV337, String ngaySinh337, String lop337) {
		this.hoTen337 = hoTen337;
		this.maSV337 = maSV337;
		this.ngaySinh337 = ngaySinh337;
		this.lop337 = lop337;
	}

	// ham nhap
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();

		System.out.print("\tNhap ma sinh vien: ");
		maSV337 = sc337.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		ngaySinh337 = sc337.nextLine();

		System.out.print("\tNhap lop: ");
		lop337 = sc337.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin337() {
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tNgay sinh: " + ngaySinh337);
		System.out.println("\tMa sinh vien: " + maSV337);
		System.out.println("\tLop: " + lop337);
	}
}
