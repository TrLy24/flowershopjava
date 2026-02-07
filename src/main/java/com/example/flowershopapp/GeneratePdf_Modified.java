package com.example.flowershopapp;

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.pdf.extgstate.PdfExtGState;
import com.itextpdf.layout.Canvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.layout.element.Image;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class GeneratePdf_Modified {

    public void generatePdf(String pdfPath, String customerId) {
        try {
            // Kết nối với cơ sở dữ liệu
            Connection connect = Database.connectDB();
            Statement statement = connect.createStatement();

            // Truy vấn để lấy thông tin khách hàng
            String customerInfoQuery = "SELECT * FROM customer_info WHERE customerID = " + customerId;
            ResultSet customerInfoResultSet = statement.executeQuery(customerInfoQuery);

            String saleDate = "";
            String totalPrice = "";

            if (customerInfoResultSet.next()) {
                saleDate = customerInfoResultSet.getString("date");
                totalPrice = customerInfoResultSet.getString("total");
            }

            // Truy vấn để lấy chi tiết hoa của khách hàng
            String flowerDetailsQuery = "SELECT * FROM customers WHERE customerID = " + customerId;
            ResultSet flowerDetailsResultSet = statement.executeQuery(flowerDetailsQuery);

            // Tạo file PDF và tài liệu PDF
            PdfWriter writer = new PdfWriter(pdfPath);
            PdfDocument pdfDocument = new PdfDocument(writer);
            pdfDocument.setDefaultPageSize(PageSize.A4);
            Document document = new Document(pdfDocument);

            // Đặt hình nền
            String imagePath = "src/main/resources/com/example/flowershopapp/D (1).png";
            ImageData imageData = ImageDataFactory.create(imagePath);
            Image logo = new Image(imageData);

            // Lấy kích thước của trang
            float x = (pdfDocument.getDefaultPageSize().getWidth() - logo.getImageScaledWidth()) / 2;
            float y = (pdfDocument.getDefaultPageSize().getHeight() - logo.getImageScaledHeight()) / 2;

            // Tạo canvas để vẽ hình nền
            PdfCanvas pdfCanvas = new PdfCanvas(pdfDocument.addNewPage());
            PdfExtGState gs1 = new PdfExtGState().setFillOpacity(0.5f); // Set the opacity to 50%
            pdfCanvas.saveState();
            pdfCanvas.setExtGState(gs1);
            Canvas canvas = new Canvas(pdfCanvas, pdfDocument, pdfDocument.getDefaultPageSize());
            canvas.add(logo.setFixedPosition(x, y));
            pdfCanvas.restoreState();

            // Tiêu đề
            Paragraph title = new Paragraph("Fresh Flower Shop DL")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(20);
            document.add(title);

            // Thông tin khách hàng
            Paragraph customerInfo = new Paragraph("Customer ID: " + customerId + "\nDate: " + saleDate)
                    .setTextAlignment(TextAlignment.LEFT)
                    .setMarginTop(20);
            document.add(customerInfo);

            // Bảng chi tiết hoa
            float[] columnWidths = {4, 1, 2}; // Tên, Số lượng, Giá
            Table table = new Table(UnitValue.createPercentArray(columnWidths));
            table.setWidth(UnitValue.createPercentValue(100));

            // Header của bảng
            table.addHeaderCell(new Cell().add(new Paragraph("Flower Name")).setBackgroundColor(ColorConstants.GRAY));
            table.addHeaderCell(new Cell().add(new Paragraph("Quantity")).setBackgroundColor(ColorConstants.GRAY));
            table.addHeaderCell(new Cell().add(new Paragraph("Price(VND)")).setBackgroundColor(ColorConstants.GRAY));

            // Thêm chi tiết hoa vào bảng
            while (flowerDetailsResultSet.next()) {
                String flowerName = flowerDetailsResultSet.getString("name");
                String quantity = flowerDetailsResultSet.getString("quantity");
                String price = flowerDetailsResultSet.getString("price");

                table.addCell(new Cell().add(new Paragraph(flowerName)));
                table.addCell(new Cell().add(new Paragraph(quantity)));
                table.addCell(new Cell().add(new Paragraph(price)));
            }

            document.add(table);
            Paragraph line = new Paragraph(new String(new char[80]).replace("\0", "-"))
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMarginTop(20);
            document.add(line);

            // Tổng giá
            Paragraph totalPriceParagraph = new Paragraph("Total: " + totalPrice)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBold()
                    .setFontSize(12)
                    .setMarginTop(20);
            document.add(totalPriceParagraph);

            // Đường kẻ ngang
            Paragraph linen = new Paragraph(new String(new char[80]).replace("\0", "-"))
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMarginTop(20);
            document.add(linen);

            // Lời cảm ơn
            Paragraph thankYouMessage = new Paragraph("Thank you for your purchase!")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(14)
                    .setMarginTop(10);
            document.add(thankYouMessage);

            document.close();

            // Đóng kết nối cơ sở dữ liệu
            connect.close();

            System.out.println("Hóa đơn đã được tạo tại: " + pdfPath);
        } catch (SQLException | IOException e) {
            e.printStackTrace();
        }
    }
}
