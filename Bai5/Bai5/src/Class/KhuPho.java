package Class;

import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class KhuPho {
	private ArrayList<HoDan> dshd337;

	public KhuPho() {
		dshd337 = new ArrayList<HoDan>(10);
	}

	public void themHoDan337(HoDan hoDan337) {
		dshd337.add(hoDan337);
	}

	public void nhapDanhSach337(Scanner sc337) {
		HoDan hoDan337;
		System.out.print("Nhap vao so ho dan: ");
		int soHoDan337 = sc337.nextInt();
		sc337.nextLine();
		for (int i = 0; i < soHoDan337; i++) {
			System.out.println("Ho dan thu " + (i + 1) + " la:");
			hoDan337 = new HoDan();
			hoDan337.nhapThongTin337(sc337);
			themHoDan337(hoDan337);
		}
	}

	public void hienThiDanhSach337() {
		int n337 = dshd337.size();
		for (int i = 0; i < n337; i++) {
			System.out.println("Ho dan thu " + (i + 1) + " la:");
			dshd337.get(i).hienThiThongTin337();
		}
	}

	public void timKiemThongTin337() {
		Date now337 = new Date();
		int namHienTai337 = now337.getYear() + 1900;
		for (HoDan hoDan337 : dshd337) {
			Nguoi[] dstv337 = hoDan337.getList337();
			for (int i = 0; i < hoDan337.getSoNguoi337(); i++) {
				if (namHienTai337 - (dstv337[i].getNgaySinh337().getYear() + 1900) == 80) {
					hoDan337.hienThiThongTin337();
				}
			}
		}
	}
}
