package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static void saveReceipt (Order order){
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";
        new File("receipts").mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("receipts/" + dateTime))) {

            writer.write("Receipt");
            writer.newLine();
            for (OrderItem item : order.getItems()) {
                writer.write(item.getDescription() + " - $" + item.getPrice());
                writer.newLine();
            }
            writer.write("Total: $" + order.getTotal());
        }
        catch (IOException e) {
            System.out.println("Could not save the receipt.");
        }
    }
}
