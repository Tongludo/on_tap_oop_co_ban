package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	// thuoc tinh
	private ArrayList<TheMuon> ds337;

	// phuong thuc
	// ham khoi tao khong doi so
	public QuanLy() {
		ds337 = new ArrayList<TheMuon>(10);
	}

	// ham them the muon vao danh sach
	public void themTheMuon337(TheMuon theMuon337) {
		ds337.add(theMuon337);
	}

	// ham nhap vao danh sach
	public void nhapDanhSach337(Scanner sc337) {
		TheMuon theMuon337;

		System.out.print("Nhap vao so luong the muon: ");
		int n337 = sc337.nextInt();
		sc337.nextLine();

		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n337; i++) {
			System.out.println("The muon thu " + (i + 1) + " la:");
			theMuon337 = new TheMuon();
			theMuon337.nhapThongTin337(sc337);
			themTheMuon337(theMuon337);
		}
	}

	// ham hien thi danh sach
	public void hienThiDanhSachTraCuoiThang337() {
		for (TheMuon the337 : ds337) {
			if (the337.getHanTra337().getDate() == 31 || the337.getHanTra337().getDate() == 30) {
				the337.hienThiThongTin337();
			}
		}
	}
}
