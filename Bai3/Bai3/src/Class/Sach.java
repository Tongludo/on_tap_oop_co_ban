package Class;

import java.util.Scanner;

public class Sach extends TaiLieu {
	private String tacGia337;
	private int soTrang337;

	public Sach() {
	}

	public Sach(String maTaiLieu337, String tenNXB337, int soBanPhatHanh337, String tacGia337, int soTrang337) {
		super(maTaiLieu337, tenNXB337, soBanPhatHanh337);
		this.tacGia337 = tacGia337;
		this.soTrang337 = soTrang337;
	}

	public void nhapThongTin(Scanner sc337) {
		super.nhapThongTin(sc337);
		System.out.print("\tNhap tac gia: ");
		tacGia337 = sc337.nextLine();
		System.out.print("\tNhap so trang: ");
		soTrang337 = sc337.nextInt();
		sc337.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTac gia: " + tacGia337);
		System.out.println("\tSo trang: " + soTrang337);
	}
}
