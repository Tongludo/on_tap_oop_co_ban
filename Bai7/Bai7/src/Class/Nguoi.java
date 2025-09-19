package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuoc tinh
	protected String hoTen337;
	protected Date ngaySinh337;
	protected String queQuan337;

	// phuong thuc
	// ham khoi tao khong doi so
	public Nguoi() {

	}

	// ham khoi tao co doi so
	public Nguoi(String hoTen337, Date ngaySinh337, String queQuan337) {
		this.hoTen337 = hoTen337;
		this.ngaySinh337 = ngaySinh337;
		this.queQuan337 = queQuan337;
	}

	// ham nhap vao thong tin
	public void nhapThongTin337(Scanner sc337) {
		sc337.nextLine(); // chống trôi lệnh
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();

		System.out.print("\tNhap ngay sinh (dd-MM-yyyy): ");
		String strDate337 = sc337.nextLine();
		ngaySinh337 = strToDate337(strDate337);

		System.out.print("\tNhap que quan: ");
		queQuan337 = sc337.nextLine();
	}

	private Date strToDate337(String strDate337) {
		Date date337 = null;

		SimpleDateFormat sdf337 = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date337 = sdf337.parse(strDate337);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date337;
	}

	// ham hien thi
	public void hienThiThongTin337() {
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tNgay sinh: " + ngaySinh337);
		System.out.println("\tQue quan: " + queQuan337);
	}

	// ham lay ra que quan
	public String getQueQuan337() {
		return queQuan337;
	}

	// ham lay ra thong tin ve ngay sinh
	public Date getNgaySinh337() {
		return ngaySinh337;
	}
}
