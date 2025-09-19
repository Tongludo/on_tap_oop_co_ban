package Testing;

import java.util.Scanner;
import Class.QLHS;

public class Test {
	public static void main(String[] args) {
		Scanner sc337 = new Scanner(System.in);

		QLHS list337 = new QLHS();

		list337.nhapDanhSachHS337(sc337);

		System.out.println("Nhung hoc sinh sinh nam 1985 va que Thai Nguyen la:");
		list337.timKiemThongTin337(1985, "Thai Nguyen");

		System.out.println("Nhung hoc sinh hoc lop 10A1 la:");
		list337.timKiemThongTin337("10A1");

		sc337.close();
	}
}
