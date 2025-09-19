package Class;

import java.util.Scanner;

public class TaiLieu {
	// thuoc tinh
	private String maTaiLieu337;
	private String tenNXB337;
	private int soBanPhatHanh337;

	// phuong thuc
	public TaiLieu() {
	}

	public TaiLieu(String maTaiLieu337, String tenNXB337, int soBanPhatHanh337) {
		this.maTaiLieu337 = maTaiLieu337;
		this.tenNXB337 = tenNXB337;
		this.soBanPhatHanh337 = soBanPhatHanh337;
	}

	public void nhapThongTin(Scanner sc337) {
		System.out.print("\tNhap ma tai lieu: ");
		maTaiLieu337 = sc337.nextLine();
		System.out.print("\tNhap ten nha xuat ban: ");
		tenNXB337 = sc337.nextLine();
		System.out.print("\tNhap so ban phat hanh: ");
		soBanPhatHanh337 = sc337.nextInt();
		sc337.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tMa tai lieu: " + maTaiLieu337);
		System.out.println("\tTen nha xuat ban: " + tenNXB337);
		System.out.println("\tSo ban phat hanh: " + soBanPhatHanh337);
	}

	public String getMaTaiLieu() {
		return maTaiLieu337;
	}
}
