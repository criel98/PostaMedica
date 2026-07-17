package Package_Clases;

import com.lowagie.text.Document;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.File;
import java.awt.Color;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import javax.swing.JOptionPane;
import java.io.IOException;
import com.lowagie.text.DocumentException;

public class GeneradorTicketPDF {

    // ---------------------------------------------------------------
    // Colores institucionales
    // ---------------------------------------------------------------
    private static final Color COLOR_AZUL = new Color(21, 101, 192);
    private static final Color COLOR_GRIS = new Color(240, 240, 240);
    private static final Color COLOR_NEGRO = new Color(22, 30, 64);

    /**
     * Genera el PDF del ticket y devuelve la ruta del archivo creado.
     *
     * @param ticket Ticket de atención a imprimir
     * @param posicion Posición del paciente en la cola
     * @param tiempoEspera Tiempo estimado de espera en minutos
     * @param totalEnCola Total de pacientes en espera
     * @return Ruta absoluta del PDF generado, o null si ocurre un error
     * @throws Exception si ocurre algún error durante la generación
     */
    public static String generarPDF(
            String codigoTicket,
            Paciente p,
            String especialidad,
            String medico,
            int posicion,
            int tiempo,
            int total) {

        Document doc = null;
        PdfWriter writer = null;
        FileOutputStream fos = null;
        String rutaCompleta = null;

        try {
            // --- Ruta de salida en el escritorio del usuario ---
            String escritorio = System.getProperty("user.home") + File.separator + "Desktop";
            String nombreArchivo = "Ticket_" + codigoTicket + ".pdf";
            rutaCompleta = escritorio + File.separator + nombreArchivo;

            // --- Tamaño del "ticket": ancho 8 cm, alto 14 cm (en puntos) ---
            float anchoPt = cmAPuntos(8f);
            float altoPt = cmAPuntos(14f);
            Rectangle tamano = new Rectangle(anchoPt, altoPt);

            doc = new Document(tamano, 10, 10, 10, 10);
            fos = new FileOutputStream(rutaCompleta);
            writer = PdfWriter.getInstance(doc, fos);

            doc.open();

            PdfContentByte cb = writer.getDirectContent();

            // === CABECERA AZUL ===
            cb.setColorFill(COLOR_AZUL);
            cb.rectangle(0, altoPt - 55, anchoPt, 55);
            cb.fill();

            // Título
            BaseFont bfBold = BaseFont.createFont(
                    BaseFont.HELVETICA_BOLD,
                    BaseFont.WINANSI, false);
            BaseFont bfNormal = BaseFont.createFont(
                    BaseFont.HELVETICA,
                    BaseFont.WINANSI, false);

            cb.beginText();
            cb.setColorFill(Color.WHITE);
            cb.setFontAndSize(bfBold, 10);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "TICKET DE ATENCION", anchoPt / 2, altoPt - 22, 0);
            cb.setFontAndSize(bfNormal, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "Centro de Salud", anchoPt / 2, altoPt - 35, 0);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "Sistema de Citas Medicas", anchoPt / 2, altoPt - 46, 0);
            cb.endText();

            // === NÚMERO DE TICKET (grande) ===
            float yNumero = altoPt - 90;
            cb.setColorFill(COLOR_GRIS);
            cb.roundRectangle(10, yNumero - 10, anchoPt - 20, 38, 5);
            cb.fill();

            cb.beginText();
            cb.setColorFill(COLOR_AZUL);
            cb.setFontAndSize(bfBold, 22);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    codigoTicket, 
                    anchoPt / 2, yNumero + 8, 0);
            cb.endText();

            // Código ticket
            cb.beginText();
            cb.setColorFill(COLOR_NEGRO);
            cb.setFontAndSize(bfNormal, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "Codigo: " + codigoTicket,
                    anchoPt / 2, yNumero - 5, 0);
            cb.endText();

            // === LÍNEA DIVISORIA ===
            float yLinea = yNumero - 18;
            cb.setColorStroke(COLOR_AZUL);
            cb.setLineWidth(0.5f);
            cb.moveTo(10, yLinea);
            cb.lineTo(anchoPt - 10, yLinea);
            cb.stroke();

            // === DATOS DEL PACIENTE ===
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            LocalDateTime horaActual = LocalDateTime.now();

            // Validación para evitar NullPointerException
            String nombreCompleto = "";
            String codigoPaciente = String.valueOf(p.getIdPaciente());
            String TipoDocumento = p.getTipoDocumento();
            String numeroDocumento = p.getNumeroDocumento();
            if (p != null) {
                nombreCompleto = p.getNombre() + " "
                        + p.getApellidoPaterno() + " "
                        + p.getApellidoMaterno();
            }

            String[][] datos = {
                {"Codigo de Paciente:", codigoPaciente},
                {"Paciente:", nombreCompleto},
                {"Tipo de Documento:", TipoDocumento},
                {"Numero de Documento:", numeroDocumento},
                {"Fecha/Hora:", horaActual.format(fmt)}
            };

            float yDatos = yLinea - 8;
            for (String[] fila : datos) {
                cb.beginText();
                cb.setColorFill(COLOR_AZUL);
                cb.setFontAndSize(bfBold, 6.5f);
                cb.showTextAligned(PdfContentByte.ALIGN_LEFT,
                        fila[0], 12, yDatos, 0);
                cb.setColorFill(COLOR_NEGRO);
                cb.setFontAndSize(bfNormal, 6.5f);
                // Truncar texto largo para que no se salga del ticket
                String valor = truncar(fila[1], 30);
                cb.showTextAligned(PdfContentByte.ALIGN_LEFT,
                        valor, 12, yDatos - 10, 0);
                cb.endText();
                yDatos -= 24;
            }

            // === SECCIÓN POSICIÓN EN COLA ===
            float ySeccion = yDatos - 6;
            cb.setColorFill(COLOR_AZUL);
            cb.rectangle(0, ySeccion - 2, anchoPt, 14);
            cb.fill();

            cb.beginText();
            cb.setColorFill(Color.WHITE);
            cb.setFontAndSize(bfBold, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "INFORMACION DE ESPERA", anchoPt / 2, ySeccion + 4, 0);
            cb.endText();

            // Posición y tiempo
            float yInfo = ySeccion - 20;
            cb.beginText();
            cb.setColorFill(COLOR_NEGRO);
            cb.setFontAndSize(bfBold, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_LEFT,
                    "Posicion en cola:", 12, yInfo, 0);
            cb.setFontAndSize(bfNormal, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_LEFT,
                    posicion + " de " + total + " pacientes", 80, yInfo, 0);

            yInfo -= 12;
            cb.setFontAndSize(bfBold, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_LEFT,
                    "Tiempo estimado:", 12, yInfo, 0);
            cb.setFontAndSize(bfNormal, 7);
            cb.showTextAligned(PdfContentByte.ALIGN_LEFT,
                    tiempo + " minutos aproximadamente", 80, yInfo, 0);
            cb.endText();

            // === PIE DE PÁGINA ===
            cb.setColorFill(COLOR_GRIS);
            cb.rectangle(0, 0, anchoPt, 20);
            cb.fill();

            cb.beginText();
            cb.setColorFill(COLOR_NEGRO);
            cb.setFontAndSize(bfNormal, 5.5f);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "Por favor espere a ser llamado. Gracias por su paciencia.",
                    anchoPt / 2, 12, 0);
            cb.showTextAligned(PdfContentByte.ALIGN_CENTER,
                    "Conserve este ticket durante su atencion.",
                    anchoPt / 2, 5, 0);
            cb.endText();

            doc.close();

            // Mostrar mensaje de éxito
            JOptionPane.showMessageDialog(null,
                    "Ticket generado exitosamente en:\n" + rutaCompleta,
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

            return rutaCompleta;

        } catch (IOException e) {
            // Error de entrada/salida
            JOptionPane.showMessageDialog(null,
                    "Error al crear el archivo PDF:\n" + e.getMessage(),
                    "Error de Archivo",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;

        } catch (DocumentException e) {
            // Error en la generación del documento PDF
            JOptionPane.showMessageDialog(null,
                    "Error al generar el documento PDF:\n" + e.getMessage(),
                    "Error de Documento",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;

        } catch (Exception e) {
            // Error general
            JOptionPane.showMessageDialog(null,
                    "Error inesperado al generar el ticket:\n" + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;

        } finally {
            // Cerrar recursos en orden inverso
            if (doc != null && doc.isOpen()) {
                doc.close();
            }
            if (writer != null) {
                writer.close();
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // ---------------------------------------------------------------
    // Utilidades
    // ---------------------------------------------------------------
    private static float cmAPuntos(float cm) {
        return cm * 28.3465f;   // 1 cm = 28.3465 puntos
    }

    private static String truncar(String texto, int maxCaracteres) {
        if (texto == null) {
            return "";
        }
        return texto.length() <= maxCaracteres
                ? texto
                : texto.substring(0, maxCaracteres - 2) + "..";
    }
}
