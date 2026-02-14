package com.example.myinventory;

import android.content.Context;
import android.widget.Toast;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportGenerator {

    // ត្រូវការ Context ដើម្បីដឹងទីតាំង Save File
    private Context context;

    public ReportGenerator(Context context) {
        this.context = context;
    }

    public void exportToCSV(List<Product> products) {
        // 1. កំណត់ឈ្មោះ File
        String fileName = "Inventory_Report.csv";

        // 2. កំណត់ទីតាំង Save (ក្នុង Folder របស់ App ផ្ទាល់ ដើម្បីកុំឱ្យជាប់ Permission)
        File file = new File(context.getExternalFilesDir(null), fileName);

        try {
            FileWriter writer = new FileWriter(file);

            // 3. សរសេរក្បាលតារាង (Header)
            writer.append("ID,Name,Price,Quantity\n");

            // 4. សរសេរទិន្នន័យទំនិញចូល
            for (Product product : products) {
                writer.append(String.valueOf(product.getId()));
                writer.append(",");
                writer.append(product.getName());
                writer.append(",");
                writer.append(String.valueOf(product.getPrice())); // ត្រូវប្រាកដថាមាន method getPrice()
                writer.append(",");
                writer.append(String.valueOf(product.getQuantity()));
                writer.append("\n");
            }

            writer.flush();
            writer.close();

            // 5. បង្ហាញសារជោគជ័យ
            Toast.makeText(context, "បានរក្សាទុកនៅ: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(context, "បរាជ័យក្នុងការបង្កើតរបាយការណ៍!", Toast.LENGTH_SHORT).show();
        }
    }
}