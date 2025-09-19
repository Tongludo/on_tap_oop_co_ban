package Class;

import java.util.Scanner;

public class NhanVien extends CanBo {
	private String congViec337;

	public NhanVien() {}

	public NhanVien(String hoTen337, String ngaySinh337, String gioiTinh337, String diaChi337, String congViec337) {
		super(hoTen337, ngaySinh337, gioiTinh337, diaChi337);
		this.congViec337 = congViec337;
	}

	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);
		System.out.print("\tNhap cong viec: ");
		congViec337 = sc337.nextLine();
	}

	public void hienThiThongTin337() {
		super.hienThiThongTin337();
		System.out.println("\tCong viec: " + congViec337);
	}
}
