package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuộc tính
	protected String hoTen337;
	protected Date ngaySinh337;
	protected int CMND337;

	// hàm khởi tạo không đối số
	public Nguoi() {}

	// hàm khởi tạo có đối số
	public Nguoi(String hoTen337, Date ngaySinh337, int CMND337) {
		this.hoTen337 = hoTen337;
		this.ngaySinh337 = ngaySinh337;
		this.CMND337 = CMND337;
	}

	// nhập
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();
		System.out.print("\tNhap ngay sinh (dd-MM-yyyy): ");
		String strDate337 = sc337.nextLine();
		ngaySinh337 = strToDate337(strDate337);
		System.out.print("\tNhap CMND: ");
		CMND337 = sc337.nextInt();
	}

	private Date strToDate337(String strDate337) {
		Date date337 = null;
		SimpleDateFormat sdf337 = new SimpleDateFormat("dd-MM-yyyy");
		try {
			date337 = sdf337.parse(strDate337);
		} catch (ParseException e337) {
			System.out.println("Loi dinh dang ngay thang!");
		}
		return date337;
	}

	// hiển thị
	public void hienThiThongTin337() {
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tNgay sinh: " + ngaySinh337);
		System.out.println("\tCMND: " + CMND337);
	}

	// getter CMND
	public int getCMND337() {
		return CMND337;
	}
}
