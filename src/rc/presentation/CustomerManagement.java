package rc.presentation;

import rc.business.CustomerBusiness;
import rc.entity.Customer;

import java.util.Scanner;

public class CustomerManagement {
public static void main(String[] args) {
    CustomerBusiness bus =new CustomerBusiness();
    Scanner sc= new Scanner(System.in);

    int choose;

    do{
        System.out.println("*****************Quản lý khách hàng***************");
        System.out.println("1.Hiển thị danh sách toàn bộ khách hàng");
        System.out.println("2.Thêm mới khách hàng ");
        System.out.println("3.Cập nhật thông tin yêu cầu theo mã");
        System.out.println("4.Xóa khách hàng theo mã");
        System.out.println("5.Tìm kiếm khác hàng theo tên ");
        System.out.println("6.Lọc khách hàng theo loai");
        System.out.println("7. Sắp xếp kh hàng theo tên tăng dần");
        System.out.println("8 . Thoát");
          System.out.println("Nhập lựa chọn: ");
          choose=sc.nextInt();
           sc.nextLine();

        switch (choose){
            case 1:
                bus.displayData();
                break;
            case 2:
                Customer c=new Customer();
                c.inputData(sc);
                bus.add(c);
                break;
            case 4:
                System.out.println("Nhập id muốn xóa: ");
                bus.deleteCustomer(sc.nextLine());
                break;
            case 5:
                System.out.println("Nhập tên khách hàng muốn tìm: ");
                bus.seach(sc.nextLine());
                break;
            case 6:
                System.out.println("Nhập loại khách hàng (1.Cá nhân,2.Doanh nghiệp,3.Ưu đãi)");
                bus.filter(sc.nextInt());
                break;
            case 7:
                bus.sort();
                break;
            case 8:
                System.out.println("Chương trình kết thúc");
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ");
                break;
        }
    }while (choose !=8);
}
}
