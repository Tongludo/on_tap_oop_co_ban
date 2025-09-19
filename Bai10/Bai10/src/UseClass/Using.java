package UseClass;

import java.util.Scanner;
import BuildClass.QuanLy;

public class Using {
	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		QuanLy ql337 = new QuanLy();
		ql337.nhapDanhSach337(sc337);

		System.out.println("Danh sach bien lai cua cac ho gia dinh la:");
		ql337.hienThiDanhSach337();

		sc337.close();
	}
}
