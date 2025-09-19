package Testing;

import java.util.Scanner;
import Class.QuanLy;

public class Test {
	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		QuanLy ql337 = new QuanLy();

		ql337.nhapDanhSach337(sc337);

		System.out.println("Danh sach sinh vien tra sach vao cuoi thang:");
		ql337.hienThiDanhSachTraCuoiThang337();

		sc337.close();
	}
}
