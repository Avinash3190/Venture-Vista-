package com.example.Venture.Vita.Services;

import org.springframework.stereotype.Service;
import com.example.Venture.Vita.Entity.CustomTripRequest;
import com.example.Venture.Vita.Entity.CustomTripResponse;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import java.io.ByteArrayOutputStream;

@Service
public class EmailService {

	@Autowired
    private JavaMailSender mailSender;

    public void sendResponseEmail(CustomTripRequest request, CustomTripResponse response) throws Exception {
        // --- Generate PDF ---
        ByteArrayOutputStream pdfStream = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(pdfStream);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        document.add(new Paragraph("Custom Trip Response"));
        document.add(new Paragraph("Customer: " + request.getName()));
        document.add(new Paragraph("Email: " + request.getEmail()));
        document.add(new Paragraph("Final Budget: ₹" + response.getFinalBudget()));
        document.add(new Paragraph("Plan Details: " + response.getPlanDetails()));
        document.add(new Paragraph("Notes: " + response.getNotes()));

        document.close();

        // --- Send Email with Attachment ---
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(request.getEmail());
        helper.setSubject("Your Custom Trip Plan & Quote");
        helper.setText("Dear " + request.getName() + ",\n\nPlease find attached your custom trip plan.\n\nThanks,\nVentureVita Team");

        helper.addAttachment("CustomTripPlan.pdf", new ByteArrayResource(pdfStream.toByteArray()));

        mailSender.send(message);
    }

	
}
