
package Utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.List;

import Model.Orders;
import Model.Product;
import Service.OrderService;
import Service.OrderServiceImpl;
import Service.ProductService;
import Service.ProductServiceImpl;

public class MenuUtil {

    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private ProductService service = new ProductServiceImpl();

    private OrderService orderService = new OrderServiceImpl();
    private static long orderCounter = 1;
    public void showMainMenu() throws IOException {

        while (true) {

            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1 Product Management");
            System.out.println("2 Orders");
            System.out.println("3 Reports");
            System.out.println("4 Supplier Management");
            System.out.println("5 Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(br.readLine());

            switch (choice) {

                case 1:
                    productMenu();
                    break;

                case 2:
                    orderMenu();
                    break;

                case 3:
                    reportMenu();
                    break;

                case 4:
                    supplierMenu();
                    break;

                case 5:
                    System.out.println("Exiting Application...");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void productMenu() throws IOException {

        while (true) {

            System.out.println("\n===== Product Management =====");
            System.out.println("1 Add Product");
            System.out.println("2 View All Products");
            System.out.println("3 Get Product By ID");
            System.out.println("4 Update Product");
            System.out.println("5 Delete Product");
            System.out.println("6 Buy Product");
            System.out.println("7 Back");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(br.readLine());

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewAllProducts();
                    break;

                case 3:
                    getProductById();
                    break;

                case 4:
                    updateProduct();
                    break;

                case 5:
                    deleteProduct();
                    break;

                case 6:
                    buyProduct();
                    break;

                case 7:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void viewOrders() {

        List<Orders> orders = orderService.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("No Orders Found");
            return;
        }

        for (Orders o : orders) {
            o.display();
            System.out.println("---------------------------");
        }
    }
    private void orderMenu() throws IOException {

    while (true) {

        System.out.println("\n===== Orders =====");
        System.out.println("1 View All Orders");
        System.out.println("2 Back");

        int choice = Integer.parseInt(br.readLine());

        switch (choice) {

        case 1:
            viewOrders();
            break;

        case 2:
            return;

        default:
            System.out.println("Invalid Choice!");
        }
    }
}

    private void reportMenu() throws IOException {

        while (true) {

            System.out.println("\n===== Reports =====");
            System.out.println("1 Total Inventory Value");
            System.out.println("2 Low Stock Products");
            System.out.println("3 Back");

            int choice = Integer.parseInt(br.readLine());

            switch (choice) {

                case 1:
                    totalInventoryValue();
                    break;

                case 2:
                    lowStockProducts();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void supplierMenu() throws IOException {

        while (true) {

            System.out.println("\n===== Supplier Management =====");
            System.out.println("1 Add Supplier");
            System.out.println("2 View Suppliers");
            System.out.println("3 Delete Supplier");
            System.out.println("4 Back");

            int choice = Integer.parseInt(br.readLine());

            switch (choice) {

                case 1:
                    System.out.println("Supplier feature coming soon...");
                    break;

                case 2:
                    System.out.println("Supplier feature coming soon...");
                    break;

                case 3:
                    System.out.println("Supplier feature coming soon...");
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void addProduct() throws IOException {

        Product product = new Product();

        System.out.print("Enter Product ID: ");
        product.setId(Long.parseLong(br.readLine()));

        System.out.print("Enter Product Name: ");
        product.setProductName(br.readLine());

        System.out.print("Enter Category: ");
        product.setCategory(br.readLine());

        System.out.print("Enter Price: ");
        product.setPrice(Double.parseDouble(br.readLine()));

        System.out.print("Enter Quantity: ");
        product.setQuanitity(Integer.parseInt(br.readLine()));

        System.out.print("Enter Supplier Name: ");
        product.setSupplierName(br.readLine());

        product.setDate(LocalDateTime.now());

        service.addProduct(product);
    }

    private void viewAllProducts() {

        List<Product> products = service.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No Products Found");
            return;
        }

        for (Product p : products) {
            p.display();
        }
    }

    private void getProductById() throws IOException {

        System.out.print("Enter Product ID: ");
        long id = Long.parseLong(br.readLine());

        Product product = service.getProductById(id);

        if (product == null) {
            System.out.println("Product Not Found");
        } else {
            product.display();
        }
    }

    private void updateProduct() throws IOException {

        System.out.print("Enter Product ID to Update: ");
        long id = Long.parseLong(br.readLine());

        if (!service.productExists(id)) {
            System.out.println("Product Not Found");
            return;
        }

        Product product = new Product();

        product.setId(id);

        System.out.print("Enter New Product Name: ");
        product.setProductName(br.readLine());

        System.out.print("Enter New Category: ");
        product.setCategory(br.readLine());

        System.out.print("Enter New Price: ");
        product.setPrice(Double.parseDouble(br.readLine()));

        System.out.print("Enter New Quantity: ");
        product.setQuanitity(Integer.parseInt(br.readLine()));

        System.out.print("Enter New Supplier Name: ");
        product.setSupplierName(br.readLine());

        product.setDate(LocalDateTime.now());

        service.updateProduct(product);

        System.out.println("Product Updated Successfully");
    }

    private void deleteProduct() throws IOException {

        System.out.print("Enter Product ID to Delete: ");
        long id = Long.parseLong(br.readLine());

        Product product = service.deleteProduct(id);

        if (product == null) {
            System.out.println("Product Not Found");
        } else {
            System.out.println("Product Deleted Successfully");
        }
    }

    private void buyProduct() throws IOException {

    System.out.print("Enter Product ID: ");
    long id = Long.parseLong(br.readLine());

    Product product = service.getProductById(id);

    if (product == null) {
        System.out.println("Product Not Found");
        return;
    }

    System.out.println("Available Quantity: " + product.getQuanitity());

    System.out.print("Enter Quantity to Buy: ");
    int qty = Integer.parseInt(br.readLine());

    if (qty > product.getQuanitity()) {
        System.out.println("Not enough stock available!");
        return;
    }

    product.setQuanitity(product.getQuanitity() - qty);

    service.updateProduct(product);

    Orders order = new Orders();
    order.setOrderId(orderCounter++);
    order.setProductId(product.getId());
    order.setQuantity(qty);
    order.setTotalPrice(product.getPrice() * qty);
    order.setDate(LocalDateTime.now());

    orderService.createOrder(order);

    System.out.println("Purchase Successful");
    System.out.println("Order ID: " + order.getOrderId());
    System.out.println("Remaining Stock: " + product.getQuanitity());
}

    private void totalInventoryValue() {

        List<Product> products = service.getAllProducts();

        double total = 0;

        for (Product p : products) {
            total += p.getPrice() * p.getQuanitity();
        }

        System.out.println("Total Inventory Value: " + total);
    }

    private void lowStockProducts() {

        List<Product> products = service.getAllProducts();

        for (Product p : products) {

            if (p.getQuanitity() <= 5) {
                p.display();
            }
        }
    }
}

