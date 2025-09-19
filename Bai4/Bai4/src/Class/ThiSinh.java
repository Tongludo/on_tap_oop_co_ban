package Class;

import java.util.Scanner;

public class ThiSinh {
	// thuoc tinh
	private int soBD337;
	private String hoTen337;
	private String diaChi337;
	private String dienUuTien337;

	public ThiSinh() {
	}

	public ThiSinh(int soBD337, String hoTen337, String diaChi337, String dienUuTien337) {
		this.soBD337 = soBD337;
		this.hoTen337 = hoTen337;
		this.diaChi337 = diaChi337;
		this.dienUuTien337 = dienUuTien337;
	}

	public void nhapThongTin(Scanner sc337) {
		System.out.print("\tNhap so bao danh: ");
		soBD337 = sc337.nextInt();
		sc337.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi337 = sc337.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien337 = sc337.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD337);
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tDia chi: " + diaChi337);
		System.out.println("\tDien uu tien: " + dienUuTien337);
	}

	public int getSoBD() {
		return soBD337;
	}
}
