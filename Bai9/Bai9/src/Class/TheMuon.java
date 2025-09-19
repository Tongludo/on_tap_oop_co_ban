package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {
	// thuoc tinh
	private int soMuon337;
	private Date ngayMuon337;
	private Date hanTra337;
	private String soHieu337;

	// phuong thuc
	// ham khoi tao khong doi so
	public TheMuon() {

	}

	// ham khoi tao co doi so
	public TheMuon(int soMuon337, Date ngayMuon337, String soHieu337) {
		this.soMuon337 = soMuon337;
		this.ngayMuon337 = ngayMuon337;
		this.soHieu337 = soHieu337;
	}

	// ham nhap
	public void nhapThongTin337(Scanner sc337) {
		super.nhapThongTin337(sc337);

		System.out.print("\tNhap so muon: ");
		soMuon337 = sc337.nextInt();
		sc337.nextLine();

		System.out.print("\tNhap ngay muon (dd-MM-yyyy): ");
		String strNgayMuon337 = sc337.nextLine();
		ngayMuon337 = strToDate337(strNgayMuon337);

		String strNgayTra337 = "31-12-2020";
		hanTra337 = strToDate337(strNgayTra337);

		System.out.print("\tNhap so hieu: ");
		soHieu337 = sc337.nextLine();
	}

	private Date strToDate337(String strNgayMuon337) {
		Date date337 = null;
		SimpleDateFormat sdf337 = new SimpleDateFormat("dd-MM-yyyy");
		try {
			date337 = sdf337.parse(strNgayMuon337);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}
		return date337;
	}

	// ham hien thi
	public void hienThiThongTin337() {
		super.hienThiThongTin337();
		System.out.println("\tSo phieu muon: " + soMuon337);
		System.out.println("\tNgay muon: " + ngayMuon337);
		System.out.println("\tHan tra: " + hanTra337);
		System.out.println("\tSo hieu: " + soHieu337);
	}

	// ham lay ra thong tin ve han tra
	public Date getHanTra337() {
		return hanTra337;
	}
}
