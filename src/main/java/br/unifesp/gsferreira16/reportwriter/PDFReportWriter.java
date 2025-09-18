package br.unifesp.gsferreira16.reportwriter;

import br.unifesp.gsferreira16.classmenumanager.ClassMenu;
import br.unifesp.gsferreira16.classmenumanager.ClassMenuManager;
import br.unifesp.gsferreira16.gradcoursemanager.GradCourse;
import br.unifesp.gsferreira16.studentinformation.StudentCourseStatus;
import br.unifesp.gsferreira16.studentinformation.StudentHistoryInterface;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.text.DecimalFormat;

public class PDFReportWriter implements ReportWriter {

    public void writeStudentReportToFile(String filePath,
                                         GradCourse gradCourse,
                                         StudentHistoryInterface historyInterface) {
        int loops = 0;
        int count = 0;
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        int totalHours = historyInterface.compareCompletedTotalHours(gradCourse);
        int totalHoursReq = gradCourse.getTotalHoursReq();
        double totalHoursPercent = Math.min(100, (double) totalHours/totalHoursReq * 100);
        int extensionHours = historyInterface.compareExtensionHours(gradCourse);
        int extensionHoursReq = gradCourse.getExtHoursRequirement();
        double extensionHoursPercent = Math.min(100, (double) extensionHours/extensionHoursReq * 100);
        int compHours = historyInterface.compareComplementaryHours(gradCourse);
        int compHoursReq = gradCourse.getCompHoursRequirement();
        double compHoursPercent = Math.min(100, (double) compHours/compHoursReq * 100);
        try {
            PDDocument document = new PDDocument();
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
            PDType1Font fontBold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            contentStream.setFont(fontBold, 14);

            contentStream.beginText();
            contentStream.newLineAtOffset(25, 725);
            contentStream.showText("Semestres até conclusão: "+historyInterface.semestersUntilCompletion(gradCourse));
            contentStream.endText();
            Map<String, StudentCourseStatus> completionStatus = historyInterface.getCompletionStatus();

            contentStream.setFont(fontBold, 12);
            contentStream.beginText();
            contentStream.newLineAtOffset(25, 690);
            contentStream.showText("Carga horária total: "+totalHours+"/"+totalHoursReq+"; "+decimalFormat.format(totalHoursPercent)+"%");
            contentStream.endText();

            contentStream.beginText();
            contentStream.newLineAtOffset(25, 665);
            contentStream.showText("Carga horária extensionista: "+extensionHours+"/"+extensionHoursReq+"; "+extensionHoursPercent+"%");
            contentStream.endText();

            contentStream.beginText();
            contentStream.newLineAtOffset(25, 640);
            contentStream.showText("Carga horária complementar: "+compHours+"/"+compHoursReq+"; "+compHoursPercent+"%");
            contentStream.endText();

            contentStream.beginText();
            contentStream.newLineAtOffset(25, 600);
            contentStream.showText("Lista de UCs Faltantes");
            contentStream.endText();
            contentStream.setFont(font, 12);

            int offsetY = 600;
            int loopOn = 20;
            for (String code: completionStatus.keySet()) {
                if (completionStatus.get(code).equals(StudentCourseStatus.COMPLETED)) continue;
                ClassMenu classMenu = ClassMenuManager.getClassMenu(code);
                if (classMenu == null) {
                    continue;
                }
                contentStream.beginText();
                contentStream.newLineAtOffset(25, (offsetY - 25) - count * 25);
                contentStream.showText(classMenu.getCode()+" - "+classMenu.getName());
                contentStream.endText();
                count++;
                if (count % loopOn == 0 && count > 0) {
                    offsetY = 750;
                    loopOn = 24;
                    page = new PDPage(PDRectangle.A4);
                    document.addPage(page);
                    contentStream.close();
                    contentStream = new PDPageContentStream(document, page);
                    contentStream.beginText();
                    contentStream.newLineAtOffset(25, offsetY);
                    contentStream.setFont(fontBold, 14);
                    contentStream.showText("Lista de UCs Faltantes");
                    contentStream.endText();
                    contentStream.setFont(font, 12);
                    count = 0;
                    loops++;
                }
            }
            contentStream.close();

            document.save(filePath);
            File file = new File(filePath);
            Desktop.getDesktop().open(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
