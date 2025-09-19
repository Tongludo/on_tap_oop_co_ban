package Class;

import java.util.Scanner;

public class KySu extends CanBo {
	private String nganhDaoTao337;

	public KySu() {}

	public KySu(String hoTen337, String ngaySinh337, String gioiTinh337, String diaChi337, String nganhDaoTao337) {
		super(hoTen337, ngaySinh337, gioiTinh337, diaChi337);
		this.nganhDaoTao337 = nganhDaoTao337;
	}

	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);
		System.out.print("\tNhap nganh dao tao: ");
		nganhDaoTao337 = sc337.nextLine();
	}

	public void hienThiThongTin337() {
		super.hienThiThongTin337();
		System.out.println("\tNganh dao tao: " + nganhDaoTao337);
	}
}
