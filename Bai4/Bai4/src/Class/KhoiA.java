package Class;

import java.util.Scanner;

public class KhoiA extends ThiSinh {
	private String mon1337;
	private String mon2337;
	private String mon3337;

	public KhoiA() {
	}

	public KhoiA(String mon1337, String mon2337, String mon3337) {
		this.mon1337 = mon1337;
		this.mon2337 = mon2337;
		this.mon3337 = mon3337;
	}

	public void nhapThongTin(Scanner sc337) {
		super.nhapThongTin(sc337);
		System.out.print("\tNhap mon 1: ");
		mon1337 = sc337.nextLine();
		System.out.print("\tNhap mon 2: ");
		mon2337 = sc337.nextLine();
		System.out.print("\tNhap mon 3: ");
		mon3337 = sc337.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTo hop mon thi: " + mon1337 + " - " + mon2337 + " - " + mon3337);
	}
}
