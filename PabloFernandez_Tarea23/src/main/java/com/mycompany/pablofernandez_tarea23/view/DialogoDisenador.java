/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.pablofernandez_tarea23.view;
import com.mycompany.pablofernandez_tarea23.dto.AcreditacionDTO;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.FocusListener;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.border.Border;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentListener;

/**
 *
 * @author pablo
 */
public class DialogoDisenador extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoDisenador.class.getName());
    private static final String AYUDA_NEUTRA = "Completa los datos para generar la acreditación.";
    private final Border bordeNormal = BorderFactory.createLineBorder(Color.GRAY, 1);
    private final Border bordeResaltado = BorderFactory.createLineBorder(new Color(33, 110, 220), 3);
    private int idActual = -1;   // -1 = acreditación nueva
    /**
     * Creates new form DialogoDisenador
     */
    public DialogoDisenador(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        // Bordes de la vista previa y de la tarjeta
        pnl_vistaPrevia.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Vista previa en vivo"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        pnl_tarjeta.setBorder(bordeNormal);
        
        // Textos de la tarjeta en negro para que se vean también en modo oscuro
        lbl_cabecera.setForeground(Color.WHITE);
        lbl_nombre.setForeground(Color.BLACK);
        lbl_empresa.setForeground(Color.BLACK);
        
        // Personalización FlatLaf
        txt_nombre.putClientProperty("JTextField.placeholderText", "Introduce nombre y apellidos");
        txt_empresa.putClientProperty("JTextField.placeholderText", "Introduce empresa o centro");
        btn_cancelar.putClientProperty("JButton.buttonType", "roundRect");
        btn_confirmar.putClientProperty("JButton.buttonType", "roundRect");
        
        actualizarVistaPrevia();
        setLocationRelativeTo(parent);
    }
    
    // --- DATOS (DTO) ---
    public void setDatos(AcreditacionDTO dto) {
        idActual = dto.getId();
        txt_nombre.setText(dto.getNombre());
        txt_empresa.setText(dto.getEmpresa());
        cbx_categoria.setSelectedItem(dto.getCategoria());
        sld_tamanio.setValue(dto.getTamanioNombre());
        actualizarVistaPrevia();
    }
    
    public AcreditacionDTO getDatos() {
        return new AcreditacionDTO(idActual,
                txt_nombre.getText().trim(),
                txt_empresa.getText().trim(),
                (String) cbx_categoria.getSelectedItem(),
                sld_tamanio.getValue(),
                chx_prensa.isSelected());               //PRENSA
    }
    
    public String getNombre() {
        return txt_nombre.getText();
    }
    
    public String getEmpresa() {
        return txt_empresa.getText();
    }
    
    // --- VISTA PREVIA ---
    public void actualizarVistaPrevia() {
        String nombre = txt_nombre.getText().trim();
        String empresa = txt_empresa.getText().trim();
        lbl_nombre.setText(nombre.isEmpty() ? "NOMBRE Y APELLIDOS" : nombre);
        lbl_empresa.setText(empresa.isEmpty() ? "Empresa / Institución" : empresa);
        
        String categoria = (String) cbx_categoria.getSelectedItem();
        lbl_cabecera.setText(categoria.toUpperCase());
        switch (categoria) {
            case "Ponente":
                lbl_cabecera.setBackground(new Color(33, 110, 220));   // azul
                break;
            case "VIP":
                lbl_cabecera.setBackground(new Color(230, 126, 34));   // naranja
                break;
            default:
                lbl_cabecera.setBackground(new Color(46, 160, 67));    // verde
        }
        
        lbl_nombre.setFont(lbl_nombre.getFont().deriveFont(Font.BOLD, (float) sld_tamanio.getValue()));
        
        if(chx_prensa.isSelected()){
            lbl_nombre.setBackground(Color.yellow);
        }
    }
        
    public void setTarjetaResaltada(boolean resaltada) {
        pnl_tarjeta.setBorder(resaltada ? bordeResaltado : bordeNormal);
    }
    
    // --- AYUDA Y VALIDACIÓN ---
    public void setAyuda(String texto) {
        lbl_ayuda.setText(texto);
    }
    
    public void restaurarAyuda() {
        lbl_ayuda.setText(AYUDA_NEUTRA);
    }
    
    public void setErrorNombre(boolean error) {
        txt_nombre.putClientProperty("JComponent.outline", error ? "error" : null);
    }
    
    public void setErrorEmpresa(boolean error) {
        txt_empresa.putClientProperty("JComponent.outline", error ? "error" : null);
    }
    
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    public void cerrar() {
        dispose();
    }
    
    // --- PUENTES DE EVENTOS PARA EL CONTROLADOR ---
    public void addConfirmarListener(ActionListener l) {
        btn_confirmar.addActionListener(l);
    }
    
    public void addCancelarListener(ActionListener l) {
        btn_cancelar.addActionListener(l);
    }
    
    public void addNombreTextoListener(DocumentListener l) {
        txt_nombre.getDocument().addDocumentListener(l);
    }
    
    public void addEmpresaTextoListener(DocumentListener l) {
        txt_empresa.getDocument().addDocumentListener(l);
    }
    
    public void addNombreFocoListener(FocusListener l) {
        txt_nombre.addFocusListener(l);
    }
    
    public void addEmpresaFocoListener(FocusListener l) {
        txt_empresa.addFocusListener(l);
    }
    
    public void addCategoriaListener(ActionListener l) {
        cbx_categoria.addActionListener(l);
    }
    
    public void addTamanioListener(ChangeListener l) {
        sld_tamanio.addChangeListener(l);
    }
    
    public void addTarjetaRatonListener(MouseListener l) {
        pnl_tarjeta.addMouseListener(l);
    }
    
    //PRENSA
    public void addPrensaListener(ActionListener l){
        chx_prensa.addActionListener(l);
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_columnas = new javax.swing.JPanel();
        pnl_formulario = new javax.swing.JPanel();
        lbl_tituloNombre = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        lbl_tituloEmpresa = new javax.swing.JLabel();
        txt_empresa = new javax.swing.JTextField();
        lbl_tituloCategoria = new javax.swing.JLabel();
        cbx_categoria = new javax.swing.JComboBox<>();
        lbl_tituloTamanio = new javax.swing.JLabel();
        sld_tamanio = new javax.swing.JSlider();
        pnl_botonesDialogo = new javax.swing.JPanel();
        btn_cancelar = new javax.swing.JButton();
        btn_confirmar = new javax.swing.JButton();
        chx_prensa = new javax.swing.JCheckBox();
        pnl_vistaPrevia = new javax.swing.JPanel();
        pnl_tarjeta = new javax.swing.JPanel();
        lbl_cabecera = new javax.swing.JLabel();
        lbl_nombre = new javax.swing.JLabel();
        lbl_empresa = new javax.swing.JLabel();
        lbl_ayuda = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Diseñador de Acreditacion");
        setModal(true);

        pnl_columnas.setLayout(new java.awt.GridLayout(1, 2));

        pnl_formulario.setLayout(new java.awt.GridLayout(9, 1, 0, 5));

        lbl_tituloNombre.setText("Nombre y apellidos:");
        pnl_formulario.add(lbl_tituloNombre);
        pnl_formulario.add(txt_nombre);

        lbl_tituloEmpresa.setText("Empresa / Centro:");
        pnl_formulario.add(lbl_tituloEmpresa);
        pnl_formulario.add(txt_empresa);

        lbl_tituloCategoria.setText("Categoría del pase:");
        pnl_formulario.add(lbl_tituloCategoria);

        cbx_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Asistente", "Ponente", "VIP" }));
        pnl_formulario.add(cbx_categoria);

        lbl_tituloTamanio.setText("Tamaño del Nombre:");
        pnl_formulario.add(lbl_tituloTamanio);

        sld_tamanio.setMaximum(32);
        sld_tamanio.setMinimum(14);
        sld_tamanio.setValue(20);
        pnl_formulario.add(sld_tamanio);

        pnl_botonesDialogo.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btn_cancelar.setText("Cancelar");
        pnl_botonesDialogo.add(btn_cancelar);

        btn_confirmar.setText("Confirmar Pase");
        pnl_botonesDialogo.add(btn_confirmar);

        chx_prensa.setText("Acceso Zona Prensa");
        pnl_botonesDialogo.add(chx_prensa);

        pnl_formulario.add(pnl_botonesDialogo);

        pnl_columnas.add(pnl_formulario);

        pnl_vistaPrevia.setLayout(new java.awt.BorderLayout());

        pnl_tarjeta.setBackground(new java.awt.Color(255, 255, 255));
        pnl_tarjeta.setLayout(new java.awt.BorderLayout());

        lbl_cabecera.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_cabecera.setText("ASISTENTE");
        lbl_cabecera.setOpaque(true);
        pnl_tarjeta.add(lbl_cabecera, java.awt.BorderLayout.NORTH);

        lbl_nombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_nombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_nombre.setText("NOMBRE Y APELLIDOS");
        pnl_tarjeta.add(lbl_nombre, java.awt.BorderLayout.CENTER);

        lbl_empresa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_empresa.setText("Empresa / Institución");
        pnl_tarjeta.add(lbl_empresa, java.awt.BorderLayout.SOUTH);

        pnl_vistaPrevia.add(pnl_tarjeta, java.awt.BorderLayout.CENTER);

        pnl_columnas.add(pnl_vistaPrevia);

        getContentPane().add(pnl_columnas, java.awt.BorderLayout.CENTER);

        lbl_ayuda.setText("Completa los datos para generar la acreditación");
        getContentPane().add(lbl_ayuda, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancelar;
    private javax.swing.JButton btn_confirmar;
    private javax.swing.JComboBox<String> cbx_categoria;
    private javax.swing.JCheckBox chx_prensa;
    private javax.swing.JLabel lbl_ayuda;
    private javax.swing.JLabel lbl_cabecera;
    private javax.swing.JLabel lbl_empresa;
    private javax.swing.JLabel lbl_nombre;
    private javax.swing.JLabel lbl_tituloCategoria;
    private javax.swing.JLabel lbl_tituloEmpresa;
    private javax.swing.JLabel lbl_tituloNombre;
    private javax.swing.JLabel lbl_tituloTamanio;
    private javax.swing.JPanel pnl_botonesDialogo;
    private javax.swing.JPanel pnl_columnas;
    private javax.swing.JPanel pnl_formulario;
    private javax.swing.JPanel pnl_tarjeta;
    private javax.swing.JPanel pnl_vistaPrevia;
    private javax.swing.JSlider sld_tamanio;
    private javax.swing.JTextField txt_empresa;
    private javax.swing.JTextField txt_nombre;
    // End of variables declaration//GEN-END:variables
}
