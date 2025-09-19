package BuildClass;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// Thuoc tinh
	private ArrayList<BienLai> ds337;

	// Phuong thuc
	// Ham khoi tao
	public QuanLy() {
		ds337 = new ArrayList<BienLai>(10);
	}

	// Ham them bien lai vao danh sach
	public void themBienLai337(BienLai bienLai337) {
		ds337.add(bienLai337);
	}

	// Ham nhap danh sach
	public void nhapDanhSach337(Scanner sc337) {
		BienLai bienLai337;
		System.out.print("Nhap vao so luong bien lai: ");
		int n337 = sc337.nextInt();
		sc337.nextLine();
		System.out.println("Nhap vao danh sach bien lai:");
		for (int i = 0; i < n337; i++) {
			System.out.println("Bien lai thu " + (i + 1) + " la:");
			bienLai337 = new BienLai();
			bienLai337.nhapThongTin337(sc337);
			themBienLai337(bienLai337);
		}
	}

	// Ham hien thi danh sach
	public void hienThiDanhSach337() {
		for (int i = 0; i < ds337.size(); i++) {
			System.out.println("Bien lai thu " + (i + 1) + " la:");
			ds337.get(i).hienThiThongTin337();
			System.out.println();
		}
	}
}
