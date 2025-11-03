package Inventarios;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VentaPDF {
    
    private String nombreCliente;
    private String cedulaCliente;
    private String telefonoCliente;
    private String mailCliente;
    
    private String fechaActual = "";
    private String nombreArchivoPDFVenta = "";
    
    // obtener datos del cliente
    
    public void DatosCliente(int idCliente){
        Connection cn = Conexion.conectar();
        String sql = "SELECT * FROM Clientes WHERE idCliente = '"+idCliente+"'";
            Statement st;

            try {
                st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);
                while (rs.next()) {
                    nombreCliente = (rs.getString("NombreCliente")+" "+rs.getString("ApellidoCliente"));
                    cedulaCliente = rs.getString("cedula");
                    telefonoCliente  = rs.getString("Telefono");
                    mailCliente = rs.getString("Mail");
                }
                cn.close();
            } catch (SQLException e) {
                System.out.println("Error al consultar cliente");
            }
    }
    
    public void generarFacturaPDF(){
        try{
            //cargar fecha actual 
            
            Date date = new Date();
            fechaActual = new SimpleDateFormat("yyyy/MM/dd").format(date);
            //cambiar formato
            
            String fechaNueva = "";
            for(int i=0; i<fechaActual.length();i++){
                if(fechaActual.charAt(i)=='/'){
                    fechaNueva = fechaActual.replace("/", "_");
                }
            }
            
            nombreArchivoPDFVenta = "Venta_"+nombreCliente+"_"+fechaNueva+".pdf";
            
            String userHome = System.getProperty("user.home");

            // Usa "Desktop" o "Escritorio" según el idioma del sistema operativo
            String desktopPath = userHome + File.separator + "Desktop";
            // String desktopPath = userHome + File.separator + "Escritorio"; // si es en español

            File file = new File(desktopPath + File.separator + nombreArchivoPDFVenta);
            FileOutputStream archivo = new FileOutputStream(file);

            
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();
            
            Paragraph fecha = new Paragraph();
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN,12,Font.BOLD,BaseColor.BLUE);
            fecha.add(Chunk.NEWLINE);
            fecha.add("Factura: 001"+"\nFecha: "+fechaActual+"\n\n");
            doc.add(fecha);
            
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
            doc.add(encabezado);
            
            Paragraph espacio2 = new Paragraph();
            espacio2.add(Chunk.NEWLINE);
            espacio2.add("\n");
            espacio2.setAlignment(Element.ALIGN_CENTER);
            doc.add(espacio2);

            
            //Datos cliente
            
            PdfPTable tablaCliente = new PdfPTable(4);
            tablaCliente.setWidthPercentage(100);
            tablaCliente.getDefaultCell().setBorder(0);
            float [] ColumnaCliente = new float[]{25f,45f,30f,40f};
            tablaCliente.setWidths(ColumnaCliente);
            tablaCliente.setHorizontalAlignment(Element.ALIGN_LEFT);
            
            PdfPCell cliente1 = new PdfPCell(new Phrase("Cedula",negrita));
            PdfPCell cliente2 = new PdfPCell(new Phrase("Nombre",negrita));
            PdfPCell cliente3 = new PdfPCell(new Phrase("Telefono",negrita));
            PdfPCell cliente4 = new PdfPCell(new Phrase("Mail",negrita));
            
            cliente1.setBorder(0);
            cliente2.setBorder(0);
            cliente3.setBorder(0);
            cliente4.setBorder(0);
            
            
            
            tablaCliente.addCell(cliente1);
            tablaCliente.addCell(cliente2);
            tablaCliente.addCell(cliente3);
            tablaCliente.addCell(cliente4);
            tablaCliente.addCell(cedulaCliente);
            tablaCliente.addCell(nombreCliente);
            tablaCliente.addCell(telefonoCliente);
            tablaCliente.addCell(mailCliente);
            
            doc.add(tablaCliente);
            
            Paragraph espacio = new Paragraph();
            espacio.add(Chunk.NEWLINE);
            espacio.add("\n\n");
            espacio.setAlignment(Element.ALIGN_CENTER);
            doc.add(espacio);
            
            PdfPTable tablaProducto = new PdfPTable(4);
            tablaProducto.setWidthPercentage(100);
            tablaProducto.getDefaultCell().setBorder(0);
            float [] ColumnaProducto = new float[]{15f,50f,15f,20f};
            tablaProducto.setWidths(ColumnaProducto);
            tablaProducto.setHorizontalAlignment(Element.ALIGN_CENTER);
            PdfPCell producto1 = new PdfPCell(new Phrase("Cantidad: ",negrita));
            PdfPCell producto2 = new PdfPCell(new Phrase("Descripcion: ",negrita));
            PdfPCell producto3 = new PdfPCell(new Phrase("Precio Unitario: ",negrita));
            PdfPCell producto4 = new PdfPCell(new Phrase("Precio Total: ",negrita));
            
            producto1.setBorder(0);
            producto2.setBorder(0);
            producto3.setBorder(0);
            producto4.setBorder(0);
            
            producto1.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto2.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto3.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto4.setBackgroundColor(BaseColor.LIGHT_GRAY);
            
            tablaProducto.addCell(producto1);
            tablaProducto.addCell(producto2);
            tablaProducto.addCell(producto3);
            tablaProducto.addCell(producto4);
            
            for(int i = 0; i<InterRegistrarVenta.jTable_Productos.getRowCount();i++){
                String producto = InterRegistrarVenta.jTable_Productos.getValueAt(i, 1).toString();
                String cantidad = InterRegistrarVenta.jTable_Productos.getValueAt(i, 2).toString();
                String precio = InterRegistrarVenta.jTable_Productos.getValueAt(i, 3).toString();
                String total = InterRegistrarVenta.jTable_Productos.getValueAt(i, 7).toString();
                
                tablaProducto.addCell(cantidad);
                tablaProducto.addCell(producto);
                tablaProducto.addCell(precio);
                tablaProducto.addCell(total);
            }
            
            doc.add(tablaProducto);
            
            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("Total a pagar: "+InterRegistrarVenta.txtTotalPagar.getText());
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);
            
            Paragraph firma = new Paragraph();   
            firma.add(Chunk.NEWLINE);
            firma.add("Cancelacion y firma\n\n");
            firma.add("________________________");
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);
            
            Paragraph mensaje = new Paragraph();   
            mensaje.add(Chunk.NEWLINE);
            mensaje.add("Gracias por su compra!");
            mensaje.setAlignment(Element.ALIGN_CENTER);
            doc.add(mensaje);
            
            doc.close();
            archivo.close();
            
            Desktop.getDesktop().open(file);
            
        }catch(DocumentException | IOException e){
            
        }
    }
    
}
