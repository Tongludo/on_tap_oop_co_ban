package BuildClass;

import java.util.Scanner;

public class BienLai extends KhachHang {
	// Thuoc tinh
	private int chiSoMoi337;
	private int chiSoCu337;
	private double tien337;

	// Phuong thuc
	// Ham khoi tao khong doi so
	public BienLai() {

	}

	// Ham khoi tao co doi so
	public BienLai(int chiSoMoi337, int chiSoCu337, double tien337) {
		this.chiSoMoi337 = chiSoMoi337;
		this.chiSoCu337 = chiSoCu337;
		this.tien337 = tien337;
	}

	public BienLai(String tenChuHo337, int chiSoMoi337, int chiSoCu337, double tien337) {
		this.tenChuHo337 = tenChuHo337;
		this.chiSoMoi337 = chiSoMoi337;
		this.chiSoCu337 = chiSoCu337;
		this.tien337 = tien337;
	}

	// Ham nhap
	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi337 = sc337.nextInt();
		sc337.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu337 = sc337.nextInt();
		sc337.nextLine();
		tien337 = (chiSoMoi337 - chiSoCu337) * 750;
	}

	// Ham hien thi
	public void hienThiThongTin337() {
		super.hienThiThongTin337();
		System.out.println("\tChi so moi: " + chiSoMoi337);
		System.out.println("\tChi so cu: " + chiSoCu337);
		System.out.println("\tTien: " + tien337);
	}
}
