package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
	private ArrayList<TaiLieu> dstl337;

	public QuanLySach() {
		dstl337 = new ArrayList<TaiLieu>(10);
	}

	public void themTaiLieu(TaiLieu tl337) {
		dstl337.add(tl337);
	}

	public void nhapDanhSachTL(Scanner sc337) {
		int chon337;
		String stop337;
		TaiLieu tl337;

		do {
			System.out.print("Chon loai tai lieu (1-Sach; 2-TapChi; 3-Bao): ");
			chon337 = sc337.nextInt();
			sc337.nextLine();

			switch (chon337) {
				case 1:
					tl337 = new Sach();
					break;
				case 2:
					tl337 = new TapChi();
					break;
				case 3:
					tl337 = new Bao();
					break;
				default:
					tl337 = new Sach();
					break;
			}

			tl337.nhapThongTin(sc337);
			themTaiLieu(tl337);

			System.out.print("\nBan co muon nhap vao nua hay khong (c/k): ");
			stop337 = sc337.nextLine();
		} while (stop337.equals("c"));
	}

	public void timMaTL(String maTL337) {
		for (TaiLieu tl337 : dstl337) {
			if (maTL337.equals(tl337.getMaTaiLieu())) {
				tl337.hienThiThongTin();
			}
		}
	}

	public void timLoaiTL(String loai337) {
		for (TaiLieu tl337 : dstl337) {
			if (loai337.equals("Sach") && (tl337 instanceof Sach)) {
				tl337.hienThiThongTin();
			} else if (loai337.equals("TapChi") && (tl337 instanceof TapChi)) {
				tl337.hienThiThongTin();
			} else if (loai337.equals("Bao") && (tl337 instanceof Bao)) {
				tl337.hienThiThongTin();
			}
		}
	}
}
