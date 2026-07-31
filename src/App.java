import entity.Customer;
import entity.Vehicle;
import service.BillingService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();

        while (true)
        {
            System.out.println("\n================== GARAGE BILLING SYSTEM ==================");
            System.out.println("1. Add Customer & Vehicle");
            System.out.println("2. Generate Invoice");
            System.out.println("3. Show All Invoices");
            System.out.println("4. Exit");
            System.out.println("==================================================");
            System.out.print("Enter Your Choice : \n");
            int ch = sc.nextInt();
            switch (ch)
            {
                case 1:
                    System.out.println("============= ADD CUSTOMER =============");
                    System.out.print("Customer name: ");
                    String name = sc.next();
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    Customer customerBasesOnNum = service.customerService.getCustomersBasesOnNum(phone);

                    if (customerBasesOnNum.getId() != 0) {
                        System.out.println("Customer already exists with this phone number.");
                        break;
                    }

                    service.customerService.addCustomer(new Customer(0, name, phone));
                    customerBasesOnNum = service.customerService.getCustomersBasesOnNum(phone);

                    System.out.println("============= VEHICLE DETAILS =============");
                    System.out.print("Enter vehicle number: ");
                    String vehiclenum = sc.next();
                    System.out.print("Enter vehicle model: ");
                    String model = sc.next();
                    service.vehicleService.addVehicle(
                            new Vehicle(0, customerBasesOnNum.getId(), vehiclenum, model));
                    System.out.println("\nCustomer & Vehicle Added Successfully.");
                    break;

                case 2:
                    System.out.println("\n============= GENERATE INVOICE =============");
                    System.out.println("Enter customer ID:");
                    int cid=sc.nextInt();
                    System.out.println("Enter vechicle ID:");
                    int vid=sc.nextInt();
                    System.out.println("Enter number of services:");
                    int n = sc.nextInt();
                    List<Integer> sids = new ArrayList<>();
                    for (int i=0;i<n;i++)
                    {
                        System.out.println("Enter the service id:");
                        sids.add(sc.nextInt());
                    }
                    service.createInvoice(cid,vid,sids);
                    break;

                case 3:
                    System.out.println("\n============= ALL INVOICES =============");
                    service.showAllInvoices();
                    break;
                case 4:
                    System.out.println("\nThank You For Using Garage Billing System.");
                    System.exit(0);
                default:
                    System.out.println("Not a valid choice");
            }
        }
    }

}
