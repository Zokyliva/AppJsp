/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.util;


import src.model.Client;
import src.model.Operation;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.List;
/**
 *
 * @author Zoky_liva
 */
public class PDFGenerator {
    public static void generateReleve(Client client, List<Operation> operations, 
                                 int totalDebit, int totalCredit, 
                                 String mois, HttpServletResponse response) throws Exception {
    
    Document document = new Document(PageSize.A4, 50, 50, 50, 50);
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    PdfWriter.getInstance(document, baos);
    
    document.open();
    
    // Polices personnalisées
    Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, new BaseColor(26, 35, 126)); // Bleu foncé
    Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, BaseColor.WHITE);
    Font normalFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);
    Font boldFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.BLACK);
    
    // En-tête avec logo
    Paragraph title = new Paragraph("RELEVÉ D'OPÉRATION", titleFont);
    title.setAlignment(Element.ALIGN_CENTER);
    document.add(title);
    
    Paragraph month = new Paragraph("Période : " + formatMois(mois), normalFont);
    month.setAlignment(Element.ALIGN_CENTER);
    document.add(month);
    document.add(new Paragraph(" "));
    
    // Séparateur
    Paragraph separator = new Paragraph("_________________________________________________________________________________", normalFont);
    separator.setAlignment(Element.ALIGN_CENTER);
    document.add(separator);
    document.add(new Paragraph(" "));
    
    // Informations client
    PdfPTable infoTable = new PdfPTable(2);
    infoTable.setWidthPercentage(100);
    infoTable.setWidths(new float[]{30, 70});
    
    addInfoCell(infoTable, "📞 Contact :", client.getNumtel(), boldFont, normalFont);
    addInfoCell(infoTable, "👤 Nom :", client.getNom(), boldFont, normalFont);
    addInfoCell(infoTable, "🎂 Âge :", client.getAge() + " ans", boldFont, normalFont);
    addInfoCell(infoTable, "⚥ Sexe :", client.getSexeLibelle(), boldFont, normalFont);
    addInfoCell(infoTable, "💰 Solde actuel :", String.format("%,d Ar", client.getSolde()), boldFont, normalFont);
    
    document.add(infoTable);
    document.add(new Paragraph(" "));
    
    // Tableau des opérations
    PdfPTable operationTable = new PdfPTable(4);
    operationTable.setWidthPercentage(100);
    operationTable.setWidths(new float[]{20, 45, 17, 18});
    
    // En-têtes du tableau
    String[] headers = {"Date", "Raison / Description", "Débit (Ar)", "Crédit (Ar)"};
    for (String header : headers) {
        PdfPCell cell = new PdfPCell(new Phrase(header, headerFont));
        cell.setBackgroundColor(new BaseColor(26, 35, 126));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(8);
        operationTable.addCell(cell);
    }
    
    // Données
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    if (operations != null && !operations.isEmpty()) {
        for (Operation op : operations) {
            // Date
            PdfPCell dateCell = new PdfPCell(new Phrase(sdf.format(op.getDate()), normalFont));
            dateCell.setPadding(6);
            operationTable.addCell(dateCell);
            
            // Raison
            PdfPCell raisonCell = new PdfPCell(new Phrase(op.getRaison(), normalFont));
            raisonCell.setPadding(6);
            operationTable.addCell(raisonCell);
            
            // Débit
            String debitStr = op.getDebit() > 0 ? String.format("%,d", op.getDebit()) : "-";
            PdfPCell debitCell = new PdfPCell(new Phrase(debitStr, normalFont));
            debitCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            debitCell.setPadding(6);
            if (op.getDebit() > 0) {
                debitCell.setPhrase(new Phrase(debitStr, new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, new BaseColor(220, 53, 69))));
            }
            operationTable.addCell(debitCell);
            
            // Crédit
            String creditStr = op.getCredit() > 0 ? String.format("%,d", op.getCredit()) : "-";
            PdfPCell creditCell = new PdfPCell(new Phrase(creditStr, normalFont));
            creditCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            creditCell.setPadding(6);
            if (op.getCredit() > 0) {
                creditCell.setPhrase(new Phrase(creditStr, new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, new BaseColor(40, 167, 69))));
            }
            operationTable.addCell(creditCell);
        }
    } else {
        PdfPCell emptyCell = new PdfPCell(new Phrase("Aucune opération sur cette période", normalFont));
        emptyCell.setColspan(4);
        emptyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        emptyCell.setPadding(20);
        operationTable.addCell(emptyCell);
    }
    
    document.add(operationTable);
    document.add(new Paragraph(" "));
    
    // Totaux
    PdfPTable totalTable = new PdfPTable(2);
    totalTable.setWidthPercentage(50);
    totalTable.setHorizontalAlignment(Element.ALIGN_RIGHT);
    
    addTotalRow(totalTable, "Total Débit :", String.format("%,d Ar", totalDebit), new BaseColor(220, 53, 69));
    addTotalRow(totalTable, "Total Crédit :", String.format("%,d Ar", totalCredit), new BaseColor(40, 167, 69));
    addTotalRow(totalTable, "Solde net :", String.format("%,d Ar", (totalCredit - totalDebit)), new BaseColor(26, 35, 126));
    
    document.add(totalTable);
    
    // Pied de page
    document.add(new Paragraph(" "));
    Paragraph footer = new Paragraph("Document généré le " + new SimpleDateFormat("dd/MM/yyyy à HH:mm").format(new java.util.Date()), new Font(Font.FontFamily.HELVETICA, 8, Font.ITALIC, BaseColor.GRAY));
    footer.setAlignment(Element.ALIGN_CENTER);
    document.add(footer);
    
    document.close();
    
    // Envoi au navigateur
    response.setContentType("application/pdf");
    response.setHeader("Content-Disposition", "attachment; filename=releve_" + client.getNumtel() + "_" + mois + ".pdf");
    response.setContentLength(baos.size());
    response.getOutputStream().write(baos.toByteArray());
    response.getOutputStream().flush();
}

private static String formatMois(String mois) {
    String[] parts = mois.split("-");
    if (parts.length == 2) {
        String[] moisNoms = {"Janvier", "Février", "Mars", "Avril", "Mai", "Juin", 
                             "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"};
        int moisIndex = Integer.parseInt(parts[1]) - 1;
        if (moisIndex >= 0 && moisIndex < 12) {
            return moisNoms[moisIndex] + " " + parts[0];
        }
    }
    return mois;
}

private static void addInfoCell(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
    PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
    labelCell.setBorder(Rectangle.NO_BORDER);
    labelCell.setBackgroundColor(new BaseColor(240, 240, 240));
    labelCell.setPadding(5);
    table.addCell(labelCell);
    
    PdfPCell valueCell = new PdfPCell(new Phrase(value, valueFont));
    valueCell.setBorder(Rectangle.NO_BORDER);
    valueCell.setPadding(5);
    table.addCell(valueCell);
}

private static void addTotalRow(PdfPTable table, String label, String value, BaseColor valueColor) {
    PdfPCell labelCell = new PdfPCell(new Phrase(label, new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD)));
    labelCell.setBorder(Rectangle.NO_BORDER);
    labelCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
    labelCell.setPadding(5);
    table.addCell(labelCell);
    
    PdfPCell valueCell = new PdfPCell(new Phrase(value, new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, valueColor)));
    valueCell.setBorder(Rectangle.NO_BORDER);
    valueCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
    valueCell.setPadding(5);
    table.addCell(valueCell);
}
    
    private static void addInfoCell(PdfPTable table, String label, String value, Font font) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, font));
        labelCell.setBorder(Rectangle.NO_BORDER);
        labelCell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        table.addCell(labelCell);
        
        PdfPCell valueCell = new PdfPCell(new Phrase(value, font));
        valueCell.setBorder(Rectangle.NO_BORDER);
        table.addCell(valueCell);
    }
}
