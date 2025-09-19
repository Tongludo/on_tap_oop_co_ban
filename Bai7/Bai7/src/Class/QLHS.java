package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QLHS {
	// thuoc tinh
	private ArrayList<HocSinh> dshs337;

	// phuong thuc
	public QLHS() {
		dshs337 = new ArrayList<HocSinh>(10);
	}

	// ham them hoc sinh
	public void themHS337(HocSinh hs337) {
		dshs337.add(hs337);
	}

	// ham nhap danh sach
	public void nhapDanhSachHS337(Scanner sc337) {
		HocSinh hs337;

		System.out.print("Nhap vao so luong hoc sinh: ");
		int n337 = sc337.nextInt();

		System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
		for (int i = 0; i < n337; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");

			hs337 = new HocSinh();
			hs337.nhapThongTin337(sc337);

			themHS337(hs337);
		}
	}

	// ham hien thi
	public void hienThiDanhSach337() {
		int n337 = dshs337.size();
		for (int i = 0; i < n337; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");
			dshs337.get(i).hienThiThongTin337();
		}
	}

	// ham tim kiem thong tin
	public void timKiemThongTin337(int nam337, String que337) {
		for (HocSinh hs337 : dshs337) {
			if ((hs337.getNgaySinh337().getYear() + 1900 == nam337) && (que337.equals(hs337.getQueQuan337()))) {
				hs337.hienThiThongTin337();
			}
		}
	}

	public void timKiemThongTin337(String lop337) {
		for (HocSinh hs337 : dshs337) {
			if (lop337.equals(hs337.getLop337())) {
				hs337.hienThiThongTin337();
			}
		}
	}
}
