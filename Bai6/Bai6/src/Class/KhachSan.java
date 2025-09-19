package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	// thuộc tính
	private ArrayList<KhachTro> ds337;

	// hàm khởi tạo
	public KhachSan() {
		ds337 = new ArrayList<KhachTro>(10);
	}

	// thêm khách trọ
	public void themKhachTro337(KhachTro kt337) {
		ds337.add(kt337);
	}

	// nhập danh sách
	public void nhapDanhSach337(Scanner sc337) {
		KhachTro khach337;

		System.out.print("Nhap vao so luong khach: ");
		int n337 = sc337.nextInt();
		sc337.nextLine();

		System.out.println("Nhap vao thong tin khach tro:");
		for (int i337 = 0; i337 < n337; i337++) {
			System.out.println("Khach tro thu " + (i337 + 1) + " la:");
			khach337 = new KhachTro();
			khach337.nhapThongTin337(sc337);
			themKhachTro337(khach337);
		}
	}

	// hiển thị
	public void hienThiDanhSach337() {
		for (KhachTro khach337 : ds337) {
			khach337.hienThiThongTin337();
		}
	}

	// tính tiền
	public double tinhTien337(int CMND337) {
		double tien337 = 0;

		for (KhachTro khach337 : ds337) {
			if (khach337.getCMND337() == CMND337) {
				tien337 = khach337.getSoNgayTro337() * khach337.getGiaPhong337();
			}
		}

		return tien337;
	}
}
