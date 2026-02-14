package com.example.myinventory;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private DatabaseHelper dbHelper;
    private TextView txtTotalItems, txtLowStockAlert;
    private FloatingActionButton btnAddProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // ត្រូវប្រាកដថាមាន file នេះក្នុង layout

        // 1. ចាប់ផ្ដើមស្វែងរក UI Components ពី XML
        initViews();

        // 2. បង្កើត Database Object
        dbHelper = new DatabaseHelper(this);

        // 3. កំណត់ទម្រង់ RecyclerView (បង្ហាញជាបញ្ជីរាយចុះក្រោម)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 4. បង្ហាញទិន្នន័យនៅលើ Dashboard
        refreshDashboard();

        // 5. ប៊ូតុងសម្រាប់ទៅបន្ថែមទំនិញថ្មី
        btnAddProduct.setOnClickListener(v -> {
            // កូដសម្រាប់បើកផ្ទាំង Add Product (បើអ្នកមាន)
            // startActivity(new Intent(MainActivity.this, AddProductActivity.class));
        });
    }

    // មុខងារសម្រាប់ទាញទិន្នន័យថ្មីមកបង្ហាញ (ហៅប្រើរាល់ពេលមានការប្រែប្រួលស្តុក)
    private void refreshDashboard() {
        List<Product> productList = dbHelper.getAllProducts();

        // កំណត់ Adapter ទៅឱ្យ RecyclerView
        adapter = new ProductAdapter(productList);
        recyclerView.setAdapter(adapter);

        // បង្ហាញសង្ខេបនៅលើ Dashboard (Real-time Summary)
        updateSummary(productList);
    }

    private void updateSummary(List<Product> list) {
        int total = list.size();
        int lowStockCount = 0;

        for (Product p : list) {
            if (p.isLowStock()) lowStockCount++;
        }

        txtTotalItems.setText("ទំនិញសរុប: " + total);
        txtLowStockAlert.setText("ជិតអស់ពីស្តុក: " + lowStockCount);
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        txtTotalItems = findViewById(R.id.txtTotalItems);
        txtLowStockAlert = findViewById(R.id.txtLowStockAlert);
        btnAddProduct = findViewById(R.id.fabAdd);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshDashboard(); // ឱ្យវា Update ទិន្នន័យថ្មីរាល់ពេលត្រឡប់មកផ្ទាំងនេះវិញ
    }
}