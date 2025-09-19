package Class;

import java.util.Scanner;

public class Bao extends TaiLieu {
	private String ngayPhatHanh337;

	public Bao() {
	}

	public Bao(String maTaiLieu337, String tenNXB337, int soBanPhatHanh337, String ngayPhatHanh337) {
		super(maTaiLieu337, tenNXB337, soBanPhatHanh337);
		this.ngayPhatHanh337 = ngayPhatHanh337;
	}

	public void nhapThongTin(Scanner sc337) {
		super.nhapThongTin(sc337);
		System.out.print("\tNhap ngay phat hanh: ");
		ngayPhatHanh337 = sc337.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tNgay phat hanh: " + ngayPhatHanh337);
	}
}
