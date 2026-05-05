package service;

import model.Seller;
import util.FileDatabase;

import java.util.ArrayList;
import java.util.List;

public class SellerService {

    private static final String FILE_NAME = "seller.txt";

    // Create Seller
    public boolean createSeller(Seller seller) {
        seller.setId(FileDatabase.getNextId(FILE_NAME));
        String[] record = {
                String.valueOf(seller.getId()),
                seller.getName(),
                seller.getEmail(),
                seller.getPassword(),
                seller.getStoreName(),
                String.valueOf(seller.isApproved())
        };
        return FileDatabase.addRecord(FILE_NAME, record);
    }
    
    // Method to authenticate a seller during login
    public Seller login(String email, String password) {
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (record[2].equals(email) && record[3].equals(password)) {
                return mapToSeller(record);
            }
        }
        return null;
    }

    // Get Seller by ID
    public Seller getSellerById(int id) {
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (Integer.parseInt(record[0]) == id) {
                return mapToSeller(record);
            }
        }
        return null;
    }

    // Get Seller by Email
    public Seller getSellerByEmail(String email) {
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (record[2].equals(email)) {
                return mapToSeller(record);
            }
        }
        return null;
    }

    // Get All Sellers
    public List<Seller> getAllSellers() {
        List<Seller> sellers = new ArrayList<>();
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            sellers.add(mapToSeller(record));
        }
        return sellers;
    }

    // Update Seller Info
    public boolean updateSeller(Seller seller) {
        String[] record = {
                String.valueOf(seller.getId()),
                seller.getName(),
                seller.getEmail(),
                seller.getPassword(),
                seller.getStoreName(),
                String.valueOf(seller.isApproved())
        };
        return FileDatabase.updateRecord(FILE_NAME, String.valueOf(seller.getId()), record);
    }

    // Approve Seller
    public boolean approveSeller(int sellerId) {
        Seller seller = getSellerById(sellerId);
        if (seller != null) {
            seller.setApproved(true);
            return updateSeller(seller);
        }
        return false;
    }

    // Delete Seller
    public boolean deleteSeller(int sellerId) {
        return FileDatabase.deleteRecord(FILE_NAME, String.valueOf(sellerId));
    }

    // Helper method to map record to Seller object
    private Seller mapToSeller(String[] record) {
        Seller seller = new Seller();
        seller.setId(Integer.parseInt(record[0]));
        seller.setName(record[1]);
        seller.setEmail(record[2]);
        seller.setPassword(record[3]);
        seller.setStoreName(record[4]);
        seller.setApproved(Boolean.parseBoolean(record[5]));
        return seller;
    }
}

