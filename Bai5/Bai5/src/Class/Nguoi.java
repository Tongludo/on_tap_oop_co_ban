package Class;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	// thuộc tính
	private String hoTen337;
	private Date ngaySinh337;
	private String ngheNghiep337;

	// hàm khởi tạo không đối số
	public Nguoi() {}

	// hàm khởi tạo có đối số
	public Nguoi(String hoTen337, Date ngaySinh337, String ngheNghiep337) {
		this.hoTen337 = hoTen337;
		this.ngaySinh337 = ngaySinh337;
		this.ngheNghiep337 = ngheNghiep337;
	}

	// nhập thông tin
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();
		System.out.print("\tNhap ngay sinh (dd-MM-yyyy): ");
		String strDate337 = sc337.nextLine();
		ngaySinh337 = strToDate337(strDate337);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep337 = sc337.nextLine();
	}

	// chuyển String sang Date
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

	// hiển thị thông tin
	public void hienThiThongTin337() {
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tNgay sinh: " + dateToString337(ngaySinh337));
		System.out.println("\tNghe nghiep: " + ngheNghiep337);
	}

	// chuyển Date sang String
	private String dateToString337(Date date337) {
		SimpleDateFormat sdf337 = new SimpleDateFormat("dd-MM-yyyy");
		return sdf337.format(date337);
	}

	// getter ngày sinh
	public Date getNgaySinh337() {
		return ngaySinh337;
	}
}
