package com.example.myinventory;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // កំណត់ឈ្មោះ Database និង Table
    private static final String DATABASE_NAME = "inventory.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_PRODUCTS = "products";

    // Constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // បង្កើត Table
        String createTable = "CREATE TABLE " + TABLE_PRODUCTS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "price DOUBLE, " +
                "quantity INTEGER, " +
                "min_threshold INTEGER)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // លុប Table ចាស់ចោលប្រសិនបើមានការ update version
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    // --- ផ្នែកបន្ថែមមុខងារ (CRUD) ដើម្បីកុំឱ្យ Error នៅ File ផ្សេង ---

    // 1. បន្ថែមទំនិញថ្មី (Create)
    public boolean addProduct(String name, double price, int quantity, int minThreshold) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("price", price);
        values.put("quantity", quantity);
        values.put("min_threshold", minThreshold);

        long result = db.insert(TABLE_PRODUCTS, null, values);
        return result != -1; // បើ -1 មានន័យថាបរាជ័យ
    }

    // 2. ទាញយកទិន្នន័យទាំងអស់ (Read) - សម្រាប់បង្ហាញក្នុង RecyclerView
    public List<Product> getAllProducts() {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);

        if (cursor.moveToFirst()) {
            do {
                // ត្រូវប្រាកដថា Class Product របស់អ្នកមាន Constructor នេះ
                Product product = new Product(
                        cursor.getString(0), // id (String or int depending on your model)
                        cursor.getString(1), // name
                        cursor.getInt(3),    // quantity
                        cursor.getInt(4)     // minThreshold
                );
                // ប្រសិនបើ Product model មាន field price, អាចបន្ថែមនៅទីនេះបាន
                productList.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return productList;
    }

    // 3. កែប្រែចំនួនស្តុក (Update) - សម្រាប់ InventoryController ហៅប្រើ
    public boolean updateStock(int id, int newQuantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("quantity", newQuantity);

        // Update តែជួរណាដែលមាន id ត្រូវគ្នា
        int rowsAffected = db.update(TABLE_PRODUCTS, values, "id = ?", new String[]{String.valueOf(id)});
        return rowsAffected > 0;
    }

    // 4. លុបទំនិញ (Delete)
    public void deleteProduct(String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PRODUCTS, "id = ?", new String[]{id});
    }
}