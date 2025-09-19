package Class;

import java.util.Scanner;

public class TapChi extends TaiLieu {
	private int soPhatHanh337;
	private int thangPhatHanh337;

	public TapChi() {
	}

	public TapChi(String maTaiLieu337, String tenNXB337, int soBanPhatHanh337, int soPhatHanh337, int thangPhatHanh337) {
		super(maTaiLieu337, tenNXB337, soBanPhatHanh337);
		this.soPhatHanh337 = soPhatHanh337;
		this.thangPhatHanh337 = thangPhatHanh337;
	}

	public void nhapThongTin(Scanner sc337) {
		super.nhapThongTin(sc337);
		System.out.print("\tNhap so phat hanh: ");
		soPhatHanh337 = sc337.nextInt();
		System.out.print("\tNhap thang phat hanh: ");
		thangPhatHanh337 = sc337.nextInt();
		sc337.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo phat hanh: " + soPhatHanh337);
		System.out.println("\tThang phat hanh: " + thangPhatHanh337);
	}
}
