package Class;

import java.util.Scanner;

public class PhanSo {
	// thuộc tính
	private int tuSo337;
	private int mauSo337;

	// hàm khởi tạo không đối số
	public PhanSo() {
		tuSo337 = 0;
		mauSo337 = 1;
	}

	// hàm khởi tạo có đối số
	public PhanSo(int tuSo337, int mauSo337) {
		this.tuSo337 = tuSo337;
		this.mauSo337 = mauSo337;
	}

	// hàm nhập phân số
	public void nhapPS337(Scanner sc) {
		int a337;
		int b337;

		do {
			System.out.print("\tNhap vao tu so: ");
			a337 = sc.nextInt();

			System.out.print("\tNhap vao mau so: ");
			b337 = sc.nextInt();

			if (b337 == 0) {
				System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
			} else {
				tuSo337 = a337;
				mauSo337 = b337;
			}
		} while (b337 == 0);
	}

	// hàm hiển thị
	public void hienThiPS337() {
		if (tuSo337 * mauSo337 < 0) {
			System.out.println("\t-" + Math.abs(tuSo337) + "/" + Math.abs(mauSo337));
		} else {
			System.out.println("\t" + Math.abs(tuSo337) + "/" + Math.abs(mauSo337));
		}
	}

	// cộng
	public PhanSo congPS337(PhanSo ps2337) {
		int a337 = tuSo337 * ps2337.mauSo337 + ps2337.tuSo337 * mauSo337;
		int b337 = mauSo337 * ps2337.mauSo337;

		return new PhanSo(a337, b337);
	}

	// trừ
	public PhanSo truPS337(PhanSo ps2337) {
		int a337 = tuSo337 * ps2337.mauSo337 - ps2337.tuSo337 * mauSo337;
		int b337 = mauSo337 * ps2337.mauSo337;

		return new PhanSo(a337, b337);
	}

	// nhân
	public PhanSo nhanPS337(PhanSo ps2337) {
		int a337 = tuSo337 * ps2337.tuSo337;
		int b337 = mauSo337 * ps2337.mauSo337;

		return new PhanSo(a337, b337);
	}

	// chia
	public PhanSo chiaPS337(PhanSo ps2337) {
		int a337 = tuSo337 * ps2337.mauSo337;
		int b337 = mauSo337 * ps2337.tuSo337;

		return new PhanSo(a337, b337);
	}

	// tìm USCLN
	private int timUSCLN337(int a337, int b337) {
		int r337 = a337 % b337;
		while (r337 != 0) {
			a337 = b337;
			b337 = r337;
			r337 = a337 % b337;
		}
		return b337;
	}

	// kiểm tra tối giản
	public boolean kiemTraToiGian337() {
		return timUSCLN337(tuSo337, mauSo337) == 1;
	}

	// rút gọn
	public void toiGianPS337() {
		int x337 = timUSCLN337(tuSo337, mauSo337);
		tuSo337 /= x337;
		mauSo337 /= x337;
	}
}
