package Reportes;

import Datos.Conexion;
import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.awt.Desktop;
import java.io.IOException;
 
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.JRPdfExporter;

/**
 *
 * @author Lamk
 */
public class ReportRelacionMatricula_Curso {
    public void reportePdf()throws JRException,
        ClassNotFoundException, SQLException{
        String reportSrcFile = "C:/Users/Usuario/Desktop/PROYECTO POO/CODIGO/src/Reportes/ReportRelacionMatricula_Curso.jrxml";
        
        // First, compile jrxml file.
        JasperReport jasperReport =    JasperCompileManager.compileReport(reportSrcFile);
 
        Connection conn = Conexion.getInstancia().miConexion();
 
        // Parameters for report
        Map<String, Object> parameters = new HashMap<String, Object>();
 
        JasperPrint print = JasperFillManager.fillReport(jasperReport,
                parameters, conn);
 
        // Make sure the output directory exists.
        File outDir = new File("D:/jasperoutput");
        outDir.mkdirs();
 
        // PDF Exportor.
        JRPdfExporter exporter = new JRPdfExporter();
        
        
        JasperExportManager.exportReportToPdfFile(print, "D:/jasperoutput/ReporteRelacionMatricula_Curso.pdf");

        System.out.print("Done!");
    }
    
    public void abrirArchivo(String Archivo){
        try {
            File path = new File ("D:/jasperoutput/ReporteRelacionMatricula_Curso.pdf");
            Desktop.getDesktop().open(path);
        }catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
