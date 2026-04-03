package com.indore.util;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.indore.entity.Order;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;




public class PdfGenerator {

    // Fonts
    private static final Font TITLE_FONT = new Font(Font.HELVETICA, 18, Font.BOLD);
    private static final Font HEADER_FONT = new Font(Font.HELVETICA, 12, Font.BOLD);
    private static final Font NORMAL_FONT = new Font(Font.HELVETICA, 10, Font.NORMAL);

    public static byte[] generate(Order order) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            Document document = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter.getInstance(document, out);

            document.open();

            // ================= HEADER =================
            addHeader(document);

            // ================= ORDER DETAILS =================
            addOrderDetails(document, order);

            // ================= ITEMS TABLE =================
            double subtotal = addItemsTable(document, order.getItems());

            // ================= CALCULATIONS =================
            addCalculations(document, subtotal);

            // ================= FOOTER =================
            addFooter(document);

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return out.toByteArray();
    }

    // ================= HEADER =================
    private static void addHeader(Document document) throws Exception {

        Paragraph title = new Paragraph("🍽️ Food Paradise Restaurant", TITLE_FONT);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        Paragraph details = new Paragraph(
                "Bhopal, Madhya Pradesh\nGST: 22AAAAA0000A1Z5\nPhone: +91 9876543210",
                NORMAL_FONT);
        details.setAlignment(Element.ALIGN_CENTER);
        details.setSpacingAfter(15);
        document.add(details);
    }

    // ================= ORDER DETAILS =================
    private static void addOrderDetails(Document document, Order order) throws Exception {

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setSpacingAfter(15);

        table.addCell(getHeaderCell("Order ID"));
        table.addCell(getNormalCell(String.valueOf(order.getId())));

        table.addCell(getHeaderCell("Date"));
        table.addCell(getNormalCell(formatDate(order.getOrderDate())));

        table.addCell(getHeaderCell("Status"));
        table.addCell(getNormalCell(order.getStatus()));

        document.add(table);
    }

    // ================= ITEMS TABLE =================
    private static double addItemsTable(Document document, List<OrderItem> items) throws Exception {

        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);
        table.setSpacingAfter(15);

        // Headers
        table.addCell(getHeaderCell("Item Name"));
        table.addCell(getHeaderCell("Price"));
        table.addCell(getHeaderCell("Qty"));
        table.addCell(getHeaderCell("Total"));

        double subtotal = 0;

        for (OrderItem item : items) {

            String name = item.getMenuItem().getName();
            double price = item.getPrice();
            int qty = item.getQuantity();
            double total = price * qty;

            subtotal += total;

            table.addCell(getNormalCell(name));
            table.addCell(getNormalCell(String.valueOf(price)));
            table.addCell(getNormalCell(String.valueOf(qty)));
            table.addCell(getNormalCell(String.valueOf(total)));
        }

        document.add(table);

        return subtotal;
    }

    // ================= CALCULATIONS =================
    private static void addCalculations(Document document, double subtotal) throws Exception {

        double tax = subtotal * 0.05;
        double discount = subtotal > 500 ? subtotal * 0.10 : 0;
        double grandTotal = subtotal + tax - discount;

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(40);
        table.setHorizontalAlignment(Element.ALIGN_RIGHT);

        table.addCell(getHeaderCell("Subtotal"));
        table.addCell(getNormalCell(String.format("%.2f", subtotal)));

        table.addCell(getHeaderCell("Tax (5%)"));
        table.addCell(getNormalCell(String.format("%.2f", tax)));

        table.addCell(getHeaderCell("Discount"));
        table.addCell(getNormalCell(String.format("%.2f", discount)));

        table.addCell(getHeaderCell("Grand Total"));
        table.addCell(getNormalCell(String.format("%.2f", grandTotal)));

        document.add(table);
    }

    // ================= FOOTER =================
    private static void addFooter(Document document) throws Exception {

        Paragraph footer = new Paragraph(
                "\nThank you for dining with us!\nVisit Again 😊",
                HEADER_FONT);

        footer.setAlignment(Element.ALIGN_CENTER);
        document.add(footer);
    }

    // ================= HELPER METHODS =================

    private static PdfPCell getHeaderCell(String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, HEADER_FONT));
        cell.setPadding(5);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        return cell;
    }

    private static PdfPCell getNormalCell(String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, NORMAL_FONT));
        cell.setPadding(5);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        return cell;
    }

    private static String formatDate(Date date) {
        if (date == null) {
            return "N/A";
        }
        return new SimpleDateFormat("dd-MM-yyyy HH:mm").format(date);
    }
}