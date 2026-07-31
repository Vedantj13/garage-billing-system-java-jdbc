package service;

import entity.Customer;
import entity.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingService {

    public CustomerService customerService = new CustomerService();

    public VehicleService vehicleService = new VehicleService();

    public InvoiceService invoiceService = new InvoiceService();

    public void createInvoice(int customerId, int vehicleId, List<Integer> serviceIds) throws SQLException
    {
        for (Integer sid : serviceIds)
        {
            invoiceService.addInvoice(new Invoice(0,customerId,vehicleId,sid));
        }
        System.out.println("Invoice generated successfully....");
    }

    public void showAllInvoices() throws SQLException
    {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        for (Invoice invoice:invoices)
        {
            System.out.println(invoice);
        }
    }
}
