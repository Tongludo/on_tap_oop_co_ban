package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class TuyenSinh {
	private ArrayList<ThiSinh> dsts337;

	public TuyenSinh() {
		dsts337 = new ArrayList<ThiSinh>(10);
	}

	public void themThiSinh(ThiSinh ts337) {
		dsts337.add(ts337);
	}

	public void nhapDanhSach(Scanner sc337) {
		ThiSinh ts337;
		int chon337;

		System.out.print("Nhap vao so luong thi sinh: ");
		int n337 = sc337.nextInt();
		sc337.nextLine();

		for (int i337 = 0; i337 < n337; i337++) {
			System.out.println("Thi sinh thuoc khoi nao (1-KhoiA; 2-KhoiB; 3-KhoiC): ");
			chon337 = sc337.nextInt();

			switch (chon337) {
				case 1:
					ts337 = new KhoiA("Toan", "Ly", "Hoa");
					break;
				case 2:
					ts337 = new KhoiB("Toan", "Hoa", "Sinh");
					break;
				case 3:
					ts337 = new KhoiC("Van", "Su", "Dia");
					break;
				default:
					ts337 = new KhoiA("Toan", "Ly", "Hoa");
					break;
			}

			ts337.nhapThongTin(sc337);
			themThiSinh(ts337);
		}
	}

	public void hienThiDanhSach() {
		int n337 = dsts337.size();
		for (int i337 = 0; i337 < n337; i337++) {
			System.out.println("Thi sinh thu " + (i337 + 1) + " la:");
			dsts337.get(i337).hienThiThongTin();
		}
	}

	public void timKiemThiSinh(int soBaoDanh337) {
		for (ThiSinh ts337 : dsts337) {
			if (ts337.getSoBD() == soBaoDanh337) {
				ts337.hienThiThongTin();
			}
		}
	}
}
