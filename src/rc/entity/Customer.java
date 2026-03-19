package rc.entity;

import java.time.LocalDate;
import java.util.Scanner;

public class Customer {
    private String customerId;
    private String customerName;
    private String email;
    private String phone;
    private String customerType;
    private String registrationDate;
 public Customer(){};
    public Customer(String customerId, String customerName, String customerType, String email, String phone,String registrationDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerType = customerType;
        this.email = email;
        this.phone = phone;
       this.registrationDate = registrationDate;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
   }


    public void inputData(Scanner sc){
        // id
        while (true){
            System.out.println("Nhập Id: ");
            String id=sc.nextLine();

            if(id.matches("^C\\d{3}$")){
                this.customerId=id;
                break;
            }
            System.out.println("ID không đúng định dạng");
        }
        // name
        while(true){
            System.out.println("Nhập tên khách hàng: ");
            String name=sc.nextLine();
            if(name.length()>0){
                this.customerName=name;
                break;
            }
            System.out.println("Tên không được để trống");
        }
        //email
        while (true){
            System.out.println("Nhập email: ");
            String email =sc.nextLine();
            if(email.contains("@")&&email.contains(".")){
                this.email=email;
                break;
            }
        System.out.println("Email phải chứa @ và .");
        }
        //phone
        while (true){
            System.out.println("Nhập số điện thoai: ");
            String phone=sc.nextLine();
            if(phone.length()>9){
                this.phone=phone;
                break;
            }
            System.out.println("Số điện thoại phải 10-11 số");
        }
        //Type
        while (true){
            System.out.println("Nhập loại khách hàng(Cá nhân,Doanh nghiệp,Ưu đãi): ");
            String type=sc.nextLine();
            if(type.equals("Cá nhân")||type.equals("Doanh nghiêp")||type.equals("Ưu đãi")){
                this.customerType=type;
                break;
            }
            System.out.println("Loại khách hàng không hợp lệ!");
        }
        //date
        System.out.println("Nhập ngày: ");
        this.registrationDate=sc.nextLine();

        }

    public void displayData(){
        System.out.printf("| %5s | %15s |%30s|%12s|%11s|%9s |\n ",customerId,customerName,email,phone,customerType,registrationDate);
    }
}
