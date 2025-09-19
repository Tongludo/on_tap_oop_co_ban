package Class;

import java.util.Scanner;

public class HocSinh extends Nguoi {
	// thuoc tinh
	private String lop337;
	private String khoaHoc337;
	private String kyHoc337;

	// phuong thuc
	public HocSinh() {

	}

	public HocSinh(String hoTen337, String lop337, String khoaHoc337, String kyHoc337) {
		this.hoTen337 = hoTen337;
		this.lop337 = lop337;
		this.khoaHoc337 = khoaHoc337;
		this.kyHoc337 = kyHoc337;
	}

	// ham nhap
	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);

		System.out.print("\tNhap lop: ");
		lop337 = sc337.nextLine();

		System.out.print("\tNhap khoa hoc: ");
		khoaHoc337 = sc337.nextLine();

		System.out.print("\tNhap ky hoc: ");
		kyHoc337 = sc337.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin337() {
		super.hienThiThongTin337();

		System.out.println("\tLop: " + lop337);
		System.out.println("\tKhoa hoc: " + khoaHoc337);
		System.out.println("\tKy hoc: " + kyHoc337);
	}

	// ham lay ra thong tin ve lop
	public String getLop337() {
		return lop337;
	}
}
