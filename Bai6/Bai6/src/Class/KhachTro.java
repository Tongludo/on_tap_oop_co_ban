package Class;

import java.util.Scanner;

public class KhachTro extends Nguoi {
	// thuộc tính
	private int soNgayTro337;
	private String loaiPhong337;
	private double giaPhong337;

	// hàm khởi tạo
	public KhachTro() {}

	public KhachTro(String hoTen337, int CMND337, int soNgayTro337, String loaiPhong337, double giaPhong337) {
		this.hoTen337 = hoTen337;
		this.CMND337 = CMND337;
		this.soNgayTro337 = soNgayTro337;
		this.loaiPhong337 = loaiPhong337;
		this.giaPhong337 = giaPhong337;
	}

	// nhập
	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro337 = sc337.nextInt();
		sc337.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong337 = sc337.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong337 = sc337.nextDouble();
		sc337.nextLine();
	}

	// hiển thị
	public void hienThiThongTin337() {
		super.hienThiThongTin337();
		System.out.println("\tSo ngay tro: " + soNgayTro337);
		System.out.println("\tLoai phong: " + loaiPhong337);
		System.out.println("\tGia phong: " + giaPhong337);
	}

	// getter
	public int getSoNgayTro337() {
		return soNgayTro337;
	}

	public double getGiaPhong337() {
		return giaPhong337;
	}
}
