package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
	private ArrayList<CanBo> dscb337;

	public QLCB() {
		dscb337 = new ArrayList<CanBo>(10);
	}

	public void themCanBo337(CanBo cb337) {
		dscb337.add(cb337);
	}

	public void nhapDanhSach337(Scanner sc337) {
		CanBo cb337;
		System.out.print("Nhap vao so luong can bo: ");
		int n337 = sc337.nextInt();
		sc337.nextLine();

		System.out.println("Nhap thong tin chi tiet:");
		for (int i = 0; i < n337; i++) {
			System.out.println("Lan nhap thu " + (i + 1) + ":");
			System.out.print("Chon can bo (1-KySu; 2-NhanVien; 3-CongNhan): ");
			int chon337 = sc337.nextInt();
			sc337.nextLine();

			cb337 = new CanBo();

			switch (chon337) {
				case 1:
					cb337 = new KySu();
					break;
				case 2:
					cb337 = new NhanVien();
					break;
				case 3:
					cb337 = new CongNhan();
					break;
				default:
					cb337 = new KySu();
					break;
			}

			cb337.nhapThongTin337(sc337);
			themCanBo337(cb337);
		}
	}

	public void timKiemCanBo337(String hoTen337) {
		for (CanBo cb337 : dscb337) {
			if (hoTen337.equals(cb337.getHoTen337())) {
				cb337.hienThiThongTin337();
			}
		}
	}
}
