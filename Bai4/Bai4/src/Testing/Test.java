package Testing;

import java.util.Scanner;
import Class.TuyenSinh;

public class Test {

	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		TuyenSinh dsTuyenSinh337 = new TuyenSinh();

		System.out.println("Nhap vao danh sach thi sinh: ");
		dsTuyenSinh337.nhapDanhSach(sc337);

		System.out.println("Danh sach thi sinh du thi la:");
		dsTuyenSinh337.hienThiDanhSach();

		System.out.print("Nhap so bao danh can tim: ");
		int soBaoDanh337 = sc337.nextInt();
		sc337.nextLine();

		dsTuyenSinh337.timKiemThiSinh(soBaoDanh337);

		sc337.close();
	}
}
