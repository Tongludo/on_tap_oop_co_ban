package Testing;

import java.util.Scanner;
import Class.KhuPho;

public class Test {
	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);
		KhuPho qlkp337 = new KhuPho();

		qlkp337.nhapDanhSach337(sc337);

		System.out.println("Danh sach ho dan co nguoi 80 tuoi la:");
		qlkp337.timKiemThongTin337();

		sc337.close();
	}
}
