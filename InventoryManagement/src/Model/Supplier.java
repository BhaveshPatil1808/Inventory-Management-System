package Model;

public class Supplier {
 
	private long supplierId;
    private String supplierName;
    private String contact;
    private String address;
	public long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(long supplierId) {
		this.supplierId = supplierId;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Supplier(long supplierId, String supplierName, String contact, String address) {
		super();
		this.supplierId = supplierId;
		this.supplierName = supplierName;
		this.contact = contact;
		this.address = address;
	}
	public Supplier() {
		super();
		// TODO Auto-generated constructor stub
	}
    
	public void display() {
        System.out.println("Supplier ID: " + supplierId);
        System.out.println("Name: " + supplierName);
        System.out.println("Contact: " + contact);
        System.out.println("Address: " + address);
    }

}
