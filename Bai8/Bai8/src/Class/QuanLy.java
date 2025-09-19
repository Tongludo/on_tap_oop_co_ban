package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// thuoc tinh
	private ArrayList<CBGV> ds337;

	// phuong thuc
	public QuanLy() {
		ds337 = new ArrayList<CBGV>(10);
	}

	// ham them can bo vao danh sach
	public void themCBGV337(CBGV canBo337) {
		ds337.add(canBo337);
	}

	// ham nhap vao danh sach
	public void nhapDanhSach337(Scanner sc337) {
		CBGV canBo337;

		System.out.print("Nhap vao so luong can bo: ");
		int n337 = sc337.nextInt();
		sc337.nextLine();

		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n337; i++) {
			System.out.println("Can bo thu " + (i + 1) + " la:");
			canBo337 = new CBGV();
			canBo337.nhapThongTin337(sc337);
			themCBGV337(canBo337);
		}
	}

	// ham hien thi danh sach
	public void hienThiDanhSach337() {
		for (CBGV cb337 : ds337) {
			cb337.hienThiThongTin337();
		}
	}

	// ham tim kiem
	public void timKiem337(double luong337) {
		for (CBGV cb337 : ds337) {
			if (cb337.getLuongThucLinh337() >= luong337) {
				cb337.hienThiThongTin337();
			}
		}
	}
}
