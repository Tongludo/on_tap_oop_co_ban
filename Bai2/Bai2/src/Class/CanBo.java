package Class;

import java.util.Scanner;

public class CanBo {
	// thuộc tính
	private String hoTen337;
	private String ngaySinh337;
	private String gioiTinh337;
	private String diaChi337;

	// hàm khởi tạo không đối số
	public CanBo() {}

	// hàm khởi tạo có đối số
	public CanBo(String hoTen337, String ngaySinh337, String gioiTinh337, String diaChi337) {
		this.hoTen337 = hoTen337;
		this.ngaySinh337 = ngaySinh337;
		this.gioiTinh337 = gioiTinh337;
		this.diaChi337 = diaChi337;
	}

	// nhập
	public void nhapThongTin337(Scanner sc337) {
		System.out.print("\tNhap ho ten: ");
		hoTen337 = sc337.nextLine();
		System.out.print("\tNhap ngay sinh (dd/MM/yyyy): ");
		ngaySinh337 = sc337.nextLine();
		System.out.print("\tNhap gioi tinh: ");
		gioiTinh337 = sc337.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi337 = sc337.nextLine();
	}

	// hiển thị
	public void hienThiThongTin337() {
		System.out.println("\tHo ten: " + hoTen337);
		System.out.println("\tNgay sinh: " + ngaySinh337);
		System.out.println("\tGioi tinh: " + gioiTinh337);
		System.out.println("\tDia chi: " + diaChi337);
	}

	// getter
	public String getHoTen337() {
		return this.hoTen337;
	}
}
