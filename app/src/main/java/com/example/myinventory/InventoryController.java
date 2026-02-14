package com.example.myinventory;

import android.content.Context;
import android.widget.Toast;

public class InventoryController {

    private DatabaseHelper dbHelper;
    private Context context;

    public InventoryController(Context context) {
        this.context = context;
        this.dbHelper = new DatabaseHelper(context);
    }

    /**
     * មុខងារសម្រាប់ធ្វើបច្ចុប្បន្នភាពស្តុក (Stock-In / Stock-Out)
     * ផ្អែកតាមចំណុចទី ៤ នៃគោលការណ៍របស់អ្នក
     */
    public void updateStock(Product product, int amount, boolean isStockIn) {
        int currentQty = product.getQuantity();
        int newQty;

        if (isStockIn) {
            // ករណីបញ្ចូលស្តុក (Stock-In)
            newQty = currentQty + amount;
        } else {
            // ករណីដកស្តុក (Stock-Out)
            if (currentQty >= amount) {
                newQty = currentQty - amount;
            } else {
                // បង្ហាញ Error បើស្តុកមិនគ្រប់គ្រាន់ (Edge-case handling)
                Toast.makeText(context, "កំហុស៖ ស្តុកមិនគ្រប់គ្រាន់សម្រាប់ដកចេញទេ!", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // 1. Update តម្លៃក្នុង Object
        product.setQuantity(newQty);

        // 2. Save ចូលក្នុង Database ផ្ទាល់ (Fix: បន្ថែម Logic នេះ)
        boolean isUpdated = dbHelper.updateStock(Integer.parseInt(product.getId()), newQty);

        if (isUpdated) {
            Toast.makeText(context, "ធ្វើបច្ចុប្បន្នភាពស្តុកជោគជ័យ!", Toast.LENGTH_SHORT).show();

            // 3. ឆែកមើល Reorder Alert ភ្លាមៗ (ចំណុចទី ៥)
            if (product.isLowStock()) {
                showLowStockWarning(product.getName());
            }
        } else {
            Toast.makeText(context, "ការរក្សាទុកទិន្នន័យបរាជ័យ!", Toast.LENGTH_SHORT).show();
        }
    }

    private void showLowStockWarning(String productName) {
        // អ្នកអាចដាក់ជា Notification ឬ Dialog នៅទីនេះ
        Toast.makeText(context, "ប្រយ័ត្ន៖ " + productName + " ជិតអស់ពីស្តុកហើយ!", Toast.LENGTH_LONG).show();
    }
}