package rc.business;

import rc.entity.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CustomerBusiness {
private static final CustomerBusiness instance =new CustomerBusiness();
public static CustomerBusiness getInstance(){return instance;}

List<Customer> customers=new ArrayList<>();
// hien thi
    public void displayData(){
        if(customers.isEmpty()){
            System.out.println("Danh sách rỗng!");
            return;
        }
        customers.forEach(Customer::displayData);
    }
//them
    public void add(Customer customer){
        customers.add(customer);
    }
// xoa
 public void deleteCustomer(String id){
        int size =customers.size();
        customers.removeIf(c->c.getCustomerId().equals(id));
     if(customers.size()==size){
         System.out.println("Không tìm thấy khách hàng muốn xóa");
     }else {
         System.out.println("Xóa thành công ");
     }

 }
 // tim kiem
    public void seach(String name){
        List<Customer> customers1=customers.stream().filter(c->c.getCustomerName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
        customers1.forEach(Customer::displayData);
    }
 // sap xep
 public void sort(){
        List<Customer> list =customers.stream().sorted((a,b)->a.getCustomerName().compareTo(b.getCustomerName())).collect(Collectors.toList());
        list.forEach(Customer::displayData);
 }
//loc
    public void filter(int i){
        switch (i){
            case 1:
                List<Customer> customers2=customers.stream().filter(c->c.getCustomerType().equals("Cá nhân")).collect(Collectors.toList());
                customers2.forEach(Customer::displayData);
                break;
            case 2:
                List<Customer> customers3=customers.stream().filter(c->c.getCustomerType().equals("Doanh nghiệp")).collect(Collectors.toList());
                customers3.forEach(Customer::displayData);
                break;
            case 3:
                List<Customer> customers4=customers.stream().filter(c->c.getCustomerType().equals("Ưu đãi")).collect(Collectors.toList());
                customers4.forEach(Customer::displayData);
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }

    }
}
