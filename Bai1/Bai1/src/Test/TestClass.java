package Test;

import java.util.Scanner;
import Class.PhanSo;

public class TestClass {

	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		PhanSo ps1337 = new PhanSo();
		PhanSo ps2337 = new PhanSo();
		PhanSo psTong337 = new PhanSo();

		// nhập phân số
		System.out.println("Nhap vao phan so thu nhat:");
		ps1337.nhapPS337(sc337);
		System.out.println("Nhap vao phan so thu hai:");
		ps2337.nhapPS337(sc337);

		// tính tổng
		psTong337 = ps1337.congPS337(ps2337);

		// hiển thị
		System.out.println("\nPhan so thu nhat la:");
		ps1337.hienThiPS337();
		System.out.println("\nPhan so thu hai la:");
		ps2337.hienThiPS337();
		System.out.println("\nPhan so tong la:");
		psTong337.hienThiPS337();

		sc337.close();
	}
}
