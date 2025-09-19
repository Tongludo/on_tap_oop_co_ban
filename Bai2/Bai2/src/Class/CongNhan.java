package Class;

import java.util.Scanner;

public class CongNhan extends CanBo {
	private String bac337;

	public CongNhan() {}

	public CongNhan(String hoTen337, String ngaySinh337, String gioiTinh337, String diaChi337, String bac337) {
		super(hoTen337, ngaySinh337, gioiTinh337, diaChi337);
		this.bac337 = bac337;
	}

	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);
		System.out.print("\tNhap bac: ");
		bac337 = sc337.nextLine();
	}

	public void hienThiThongTin337() {
		super.hienThiThongTin337();
		System.out.println("\tBac: " + bac337);
	}
}
