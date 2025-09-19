package Class;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
	// thuộc tính
	private int soNguoi337;
	private int soNha337;
	private Nguoi[] list337;

	// hàm khởi tạo
	public HoDan() {
		list337 = new Nguoi[10];
	}

	public HoDan(String hoTen337, Date ngaySinh337, String ngheNghiep337, int soNguoi337, int soNha337) {
		super(hoTen337, ngaySinh337, ngheNghiep337);
		this.soNguoi337 = soNguoi337;
		this.soNha337 = soNha337;
	}

	// nhập thông tin
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap so nguoi: ");
		soNguoi337 = sc337.nextInt();
		sc337.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha337 = sc337.nextInt();
		sc337.nextLine();
		System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi337; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list337[i] = new Nguoi();
			list337[i].nhapThongTin337(sc337);
		}
	}

	// hiển thị
	public void hienThiThongTin337() {
		System.out.println("\tSo nguoi: " + soNguoi337);
		System.out.println("\tSo nha: " + soNha337);
		for (int i = 0; i < soNguoi337; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list337[i].hienThiThongTin337();
		}
	}

	// getter
	public Nguoi[] getList337() {
		return list337;
	}

	public int getSoNguoi337() {
		return soNguoi337;
	}
}
