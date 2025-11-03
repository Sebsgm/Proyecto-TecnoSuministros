package Inventarios;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GeneradorReportesPDF {

    private static final String RUTA_ESCRITORIO = System.getProperty("user.home") + File.separator + "Desktop";

    // ? 1. Reporte de Productos Más Vendidos
    public static void generarReporteProductosMasVendidos() {
        String nombreArchivo = "Reporte_Productos_Mas_Vendidos.pdf";
        String sql = "SELECT p.Nombre_producto, SUM(dv.cantidad) AS total_vendido " +
                     "FROM detalle_venta dv " +
                     "JOIN producto p ON dv.idProducto = p.id_producto " +
                     "GROUP BY dv.idProducto " +
                     "ORDER BY total_vendido DESC";

        generarPDF(sql, nombreArchivo, "Reporte de Productos Más Vendidos",
                new String[]{"Producto", "Cantidad Vendida"},
                new String[]{"Nombre_producto", "total_vendido"});
    }

    // ? 2. Reporte de Ventas por Cliente
    public static void generarReporteVentasPorCliente() {
        String nombreArchivo = "Reporte_Ventas_Por_Cliente.pdf";
        String sql = "SELECT CONCAT(c.NombreCliente, ' ', c.ApellidoCliente) AS Cliente, " +
                     "COUNT(cv.idCabeceraVenta) AS Numero_Ventas, " +
                     "SUM(cv.valorPagar) AS Total_Pagado " +
                     "FROM cabecera_venta cv " +
                     "JOIN Clientes c ON cv.idCliente = c.idCliente " +
                     "GROUP BY c.idCliente " +
                     "ORDER BY Total_Pagado DESC";

        generarPDF(sql, nombreArchivo, "Reporte de Ventas por Cliente",
                new String[]{"Cliente", "Número de Ventas", "Total Pagado"},
                new String[]{"Cliente", "Numero_Ventas", "Total_Pagado"});
    }

    // ? 3. Reporte de Stock Bajo Mínimo
    public static void generarReporteStockBajoMinimo() {
        String nombreArchivo = "Reporte_Stock_Bajo_Minimo.pdf";
        String sql = "SELECT Nombre_producto, cantidad, cantidad_minima " +
                     "FROM Producto WHERE cantidad < cantidad_minima ORDER BY cantidad ASC";

        generarPDF(sql, nombreArchivo, "Reporte de Productos con Stock Bajo el Mínimo",
                new String[]{"Producto", "Cantidad Actual", "Cantidad Mínima"},
                new String[]{"Nombre_producto", "cantidad", "cantidad_minima"});
    }

    // ? Método común para generar PDF
    private static void generarPDF(String sql, String nombreArchivo, String tituloReporte, String[] headers, String[] columnasBD) {
        Document documento = new Document();

        try {
            Connection conn = Conexion.conectar();
            if (conn == null) {
                System.out.println("No se pudo conectar a la base de datos.");
                return;
            }

            File archivoPDF = new File(RUTA_ESCRITORIO, nombreArchivo);
            PdfWriter.getInstance(documento, new FileOutputStream(archivoPDF));
            documento.open();
            
            Date date = new Date();
            String fechaActual = new SimpleDateFormat("yyyy/MM/dd").format(date);
            
            Paragraph fecha = new Paragraph();
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN,12,Font.BOLD,BaseColor.BLUE);
            fecha.add(Chunk.NEWLINE);
            fecha.add("REPORTE: 001"+"\nFecha: "+fechaActual+"\n\n");
            documento.add(fecha);
            
            PdfPTable encabezado = new PdfPTable(4);
            encabezado.setWidthPercentage(100);
            encabezado.getDefaultCell().setBorder(0);
            float [] Columnaencabezado = new float[]{20f,30f,70f,40f};
            encabezado.setWidths(Columnaencabezado);
            encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);

            String nombre="TecnoSumunistros";
            String telefono="320 9880205";
            String direccion="Bogotá DC, Colombia";

            PdfPCell celdaEmpresa = new PdfPCell(new Phrase("Nombre: " + nombre + "\nTeléfono: " + telefono + "\nDirección: " + direccion));
            celdaEmpresa.setBorder(0);
            celdaEmpresa.setColspan(4); // ocupa 2 columnas

            encabezado.addCell(celdaEmpresa);
            documento.add(encabezado);
            
            Paragraph espacio2 = new Paragraph();
            espacio2.add(Chunk.NEWLINE);
            espacio2.add("\n");
            espacio2.setAlignment(Element.ALIGN_CENTER);
            documento.add(espacio2);
            

            // Título
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph titulo = new Paragraph(tituloReporte, fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            titulo.setSpacingAfter(20);
            documento.add(titulo);

            // Ejecutar consulta
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // Crear tabla
            PdfPTable tabla = new PdfPTable(headers.length);
            tabla.setWidthPercentage(100);
            Font fontCabecera = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

            // Cabeceras
            for (String header : headers) {
                tabla.addCell(new PdfPCell(new Phrase(header, fontCabecera)));
            }

            // Filas
            while (rs.next()) {
                for (String columna : columnasBD) {
                    tabla.addCell(rs.getString(columna));
                }
            }

            documento.add(tabla);
            documento.close();
            conn.close();

            System.out.println("PDF generado: " + archivoPDF.getAbsolutePath());

            // Abrir automáticamente
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(archivoPDF);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
