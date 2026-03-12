package Service;

import java.util.ArrayList;
import java.util.List;

import Dao.SupplierDao;
import Model.Supplier;

public class SupplierServiceImpl implements SupplierService {

    private SupplierDao dao = new SupplierDao();

    public void addSupplier(Supplier supplier) {
        dao.suppliers.put(supplier.getSupplierId(), supplier);
    }

    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(dao.suppliers.values());
    }

    public Supplier getSupplierById(long id) {
        return dao.suppliers.get(id);
    }

    public Supplier deleteSupplier(long id) {
        return dao.suppliers.remove(id);
    }
}