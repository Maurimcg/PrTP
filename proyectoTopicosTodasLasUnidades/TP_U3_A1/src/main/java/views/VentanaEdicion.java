package views;

import controller.AlumnoController;
import controller.CatalogoController;
import exception.AppException;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import model.Alumno;
import model.Domicilio;
import model.ItemCatalogo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import validaciones.ValidadorAlumno;

public class VentanaEdicion extends javax.swing.JFrame
{

    private AlumnoController controllerEdicion;
    private Alumno alumno;
    private static final Logger log = LoggerFactory.getLogger(VentanaEdicion.class);

    public VentanaEdicion(AlumnoController controller, Alumno alumnoEncontrado)
    {
        initComponents();
        scrollFormulario.setBorder(null);
        scrollFormulario.getVerticalScrollBar().setUnitIncrement(18);
        setTitle("Alta de alumno");
        setSize(800, 650);
        setResizable(false);
        setLocationRelativeTo(null);
        controllerEdicion = controller;
        alumno = alumnoEncontrado;
        cargarCatalogo();
        cargarDatosAlumno();
        configurarMenuPestañas();
    }

    private void configurarMenuPestañas()
    {
        jButtonAlta.setOpaque(true);
        jButtonAlta.setBackground(new java.awt.Color(70, 100, 170));
        jButtonAlta.setForeground(java.awt.Color.WHITE);
        jButtonAlta.setBorderPainted(false);
        jButtonAlta.setFocusPainted(false);
        estiloBotonInactivo(jButtonInicio);
        estiloBotonInactivo(jButtonConsulta);
    }

    private void estiloBotonInactivo(javax.swing.JButton boton)
    {
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setForeground(new java.awt.Color(230, 230, 230));
        boton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

//------------------------------------------------------------------------------
    private void cargarCatalogo()
    {
        // Las materias se acomodan en 2 columnas de 6 renglones
        jListMaterias.setLayoutOrientation(javax.swing.JList.VERTICAL_WRAP);
        jListMaterias.setVisibleRowCount(6);
        jListMaterias.setFixedCellWidth(320);

        CatalogoController catalogo = new CatalogoController();
        try
        {
            jCbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(catalogo.obtenerEstados().toArray(new ItemCatalogo[0])));
            jCbSexo.setModel(new javax.swing.DefaultComboBoxModel<>(catalogo.obtenerSexo().toArray(new ItemCatalogo[0])));
            jCbCarrera.setModel(new javax.swing.DefaultComboBoxModel<>(catalogo.obtenerCarrera().toArray(new ItemCatalogo[0])));
            jListMaterias.setListData(catalogo.obtenerMaterias().toArray(new ItemCatalogo[0]));
        } catch (AppException e)
        {
            log.error("Error al cargar los catálogos", e);
            jButtonGuardar.setEnabled(false);
            SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE));
        }
    }
    
    private void cargarDatosAlumno()
    {
        jTxtNombre.setText(alumno.getNombre());
        jTxtApPaterno.setText(alumno.getApPaterno());
        jTxtApMaterno.setText(alumno.getApMaterno());
        // Los combos seleccionan por ID (ItemCatalogo.equals compara el ID)
        jCbSexo.setSelectedItem(alumno.getSexo());
        jDCFechaNac.setDate(alumno.getFechaNacimiento());
        jTxtNoControl.setText(alumno.getNoControl());
        // El No. de control identifica al alumno en la base: no se edita
        jTxtNoControl.setEditable(false);
        jTxtCorreo.setText(alumno.getCorreo());
        jCbCarrera.setSelectedItem(alumno.getCarrera());
        jTxtSemestre.setText(String.valueOf(alumno.getSemestre()));
        jTxtPromedio.setText(String.valueOf(alumno.getPromedio()));
        // MATERIAS: se seleccionan en la lista las que tiene el alumno
        List<ItemCatalogo> materiasAlumno = alumno.getMaterias();
        List<Integer> indices = new java.util.ArrayList<>();
        for (int i = 0; i < jListMaterias.getModel().getSize(); i++)
        {
            if (materiasAlumno != null && materiasAlumno.contains(jListMaterias.getModel().getElementAt(i)))
            {
                indices.add(i);
            }
        }
        jListMaterias.setSelectedIndices(indices.stream().mapToInt(Integer::intValue).toArray());
        // DOMICILIO
        Domicilio domicilio = alumno.getDomicilio();
        if (domicilio != null)
        {
            jCbEstado.setSelectedItem(domicilio.getEstado());
            jTxtCiudad.setText(domicilio.getCiudad());
            jTxtMunicipio.setText(domicilio.getMunicipio());
            jTxtCodigoPostal.setText(domicilio.getCodigoPostal());
            jTxtColonia.setText(domicilio.getColonia());
            jTxtCalle.setText(domicilio.getCalle());
            jTxtNumExterior.setText(domicilio.getNumExterior());
            jTxtNumInterior.setText(domicilio.getNumInterior() == null ? "" : domicilio.getNumInterior());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        panelFormulario = new javax.swing.JPanel();
        scrollFormulario = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jButtonInicio = new javax.swing.JButton();
        jButtonAlta = new javax.swing.JButton();
        jButtonConsulta = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jButtonGuardar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPnlDatosPersonales = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTxtNombre = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jTxtApPaterno = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jTxtApMaterno = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jCbSexo = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jDCFechaNac = new com.toedter.calendar.JDateChooser();
        jPnlDatosAcademicos = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jTxtCorreo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTxtNoControl = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jCbCarrera = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jTxtPromedio = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPnlMaterias = new javax.swing.JPanel();
        jScrollMaterias = new javax.swing.JScrollPane();
        jListMaterias = new javax.swing.JList<>();
        jLabel29 = new javax.swing.JLabel();
        jTxtSemestre = new javax.swing.JTextField();
        jPnlDomicilio = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jTxtCiudad = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jTxtCodigoPostal = new javax.swing.JTextField();
        jCbEstado = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        jTxtColonia = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jTxtCalle = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jTxtNumInterior = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        jTxtNumExterior = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jTxtMunicipio = new javax.swing.JTextField();
        jButtonCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(102, 153, 255));

        jButtonInicio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonInicio.setText("Inicio");
        jButtonInicio.setOpaque(false);
        jButtonInicio.setBorderPainted(false);
        jButtonInicio.setFocusPainted(false);
        jButtonInicio.setContentAreaFilled(false);
        jButtonInicio.setForeground(new java.awt.Color(230, 230, 230));
        jButtonInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonInicioActionPerformed(evt);
            }
        });

        jButtonAlta.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonAlta.setText("Registrar alumnos");
        jButtonAlta.setOpaque(true);
        jButtonAlta.setBorderPainted(false);
        jButtonAlta.setFocusPainted(false);
        jButtonAlta.setContentAreaFilled(true);
        jButtonAlta.setForeground(new java.awt.Color(255, 255, 255));
        jButtonAlta.setBackground(new java.awt.Color(70, 100, 170));
        jButtonAlta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAltaActionPerformed(evt);
            }
        });

        jButtonConsulta.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonConsulta.setText("Consultar alumnos");
        jButtonConsulta.setOpaque(false);
        jButtonConsulta.setBorderPainted(false);
        jButtonConsulta.setFocusPainted(false);
        jButtonConsulta.setContentAreaFilled(false);
        jButtonConsulta.setForeground(new java.awt.Color(230, 230, 230));
        jButtonConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonConsultaActionPerformed(evt);
            }
        });

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/s3.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel13)
                .addGap(18, 18, 18)
                .addComponent(jButtonInicio)
                .addGap(18, 18, 18)
                .addComponent(jButtonAlta)
                .addGap(18, 18, 18)
                .addComponent(jButtonConsulta)
                .addContainerGap(647, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButtonInicio)
                        .addComponent(jButtonAlta)
                        .addComponent(jButtonConsulta))
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButtonGuardar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonGuardar.setText("Guardar");
        jButtonGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonGuardarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Registro de alumno");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Complete la información del estudiante.");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user01.png"))); // NOI18N

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setText("DATOS PERSONALES");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Nombre");

        jTxtNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setText("Apellido Paterno");

        jTxtApPaterno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel18.setText("Apellido Materno");

        jTxtApMaterno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setText("Sexo");

        jCbSexo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Fecha de Nacimiento");

        jDCFechaNac.setDateFormatString("dd/MM/yyyy");
        jDCFechaNac.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPnlDatosPersonalesLayout = new javax.swing.GroupLayout(jPnlDatosPersonales);
        jPnlDatosPersonales.setLayout(jPnlDatosPersonalesLayout);
        jPnlDatosPersonalesLayout.setHorizontalGroup(
            jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPnlDatosPersonalesLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtApMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16)
                            .addComponent(jCbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtApPaterno, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17)))
                    .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                        .addGap(272, 272, 272)
                        .addComponent(jLabel15)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jDCFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPnlDatosPersonalesLayout.setVerticalGroup(
            jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPnlDatosPersonalesLayout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtApPaterno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addComponent(jLabel18))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPnlDatosPersonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTxtApMaterno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDCFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setText("DATOS ACADÉMICOS");

        jTxtCorreo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Correo Electrónico");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("No. de Control");

        jTxtNoControl.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Semestre");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Carrera");

        jCbCarrera.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Promedio");

        jTxtPromedio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("(Rango de 0 a 10)");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Materias");

        jListMaterias.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jScrollMaterias.setViewportView(jListMaterias);

        javax.swing.GroupLayout jPnlMateriasLayout = new javax.swing.GroupLayout(jPnlMaterias);
        jPnlMaterias.setLayout(jPnlMateriasLayout);
        jPnlMateriasLayout.setHorizontalGroup(
            jPnlMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlMateriasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPnlMateriasLayout.setVerticalGroup(
            jPnlMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlMateriasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel29.setForeground(new java.awt.Color(102, 102, 102));
        jLabel29.setText("(Máximo 7 materias. Ctrl + clic para seleccionar varias)");

        jTxtSemestre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPnlDatosAcademicosLayout = new javax.swing.GroupLayout(jPnlDatosAcademicos);
        jPnlDatosAcademicos.setLayout(jPnlDatosAcademicosLayout);
        jPnlDatosAcademicosLayout.setHorizontalGroup(
            jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPnlDatosAcademicosLayout.createSequentialGroup()
                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPnlMaterias, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPnlDatosAcademicosLayout.createSequentialGroup()
                                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel3)
                                    .addComponent(jTxtNoControl, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTxtCorreo)
                                    .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(188, 188, 188))))
                            .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTxtPromedio, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jCbCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel8))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTxtSemestre, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPnlDatosAcademicosLayout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPnlDatosAcademicosLayout.createSequentialGroup()
                        .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPnlDatosAcademicosLayout.createSequentialGroup()
                                .addGap(276, 276, 276)
                                .addComponent(jLabel19))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPnlDatosAcademicosLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel11)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel29)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPnlDatosAcademicosLayout.setVerticalGroup(
            jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel19)
                .addGap(18, 18, 18)
                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtNoControl, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addGroup(jPnlDatosAcademicosLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPnlDatosAcademicosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jCbCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTxtSemestre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtPromedio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPnlMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel29)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setText("DOMICILIO");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setText("Estado");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel22.setText("Ciudad");

        jTxtCiudad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel23.setText("Código Postal");

        jTxtCodigoPostal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jCbEstado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel24.setText("Colonia");

        jTxtColonia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel25.setText("Calle");

        jTxtCalle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel26.setText("Número interior");

        jTxtNumInterior.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setText("Número exterior");

        jTxtNumExterior.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setText("Municipio / Alcaldía");

        jTxtMunicipio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPnlDomicilioLayout = new javax.swing.GroupLayout(jPnlDomicilio);
        jPnlDomicilio.setLayout(jPnlDomicilioLayout);
        jPnlDomicilioLayout.setHorizontalGroup(
            jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel21)
                            .addComponent(jCbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22)))
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addGap(307, 307, 307)
                        .addComponent(jLabel20)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPnlDomicilioLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtNumInterior, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel26))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtNumExterior, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPnlDomicilioLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtColonia, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtCalle, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPnlDomicilioLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtMunicipio, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel28))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtCodigoPostal, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel23))))
                .addContainerGap())
        );
        jPnlDomicilioLayout.setVerticalGroup(
            jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel20)
                .addGap(18, 18, 18)
                .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21)
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTxtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtCodigoPostal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel28)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtMunicipio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel25)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtCalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtColonia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPnlDomicilioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel27)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtNumExterior, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPnlDomicilioLayout.createSequentialGroup()
                        .addComponent(jLabel26)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTxtNumInterior, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButtonCancelar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonCancelar.setText("Cancelar");
        jButtonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCancelarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(panelFormulario);
        panelFormulario.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPnlDomicilio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButtonCancelar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButtonGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPnlDatosPersonales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPnlDatosAcademicos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addComponent(jLabel12))
                .addGap(37, 37, 37)
                .addComponent(jPnlDatosPersonales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPnlDatosAcademicos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPnlDomicilio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonGuardar)
                    .addComponent(jButtonCancelar))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel2, java.awt.BorderLayout.NORTH);
        scrollFormulario.setHorizontalScrollBarPolicy(31);
        scrollFormulario.setVerticalScrollBarPolicy(20);
        scrollFormulario.setViewportView(panelFormulario);
        getContentPane().add(scrollFormulario, java.awt.BorderLayout.CENTER);
        pack();
    }// </editor-fold>//GEN-END:initComponents

//------------------------------------------------------------------------------
    private void jButtonGuardarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonGuardarActionPerformed
    {//GEN-HEADEREND:event_jButtonGuardarActionPerformed
        //----------------------------------------------------------------------
        // DECLARACIONES
        //----------------------------------------------------------------------
        String nombre = jTxtNombre.getText().trim();
        String apPaterno = jTxtApPaterno.getText().trim();
        String apMaterno = jTxtApMaterno.getText().trim();
        ItemCatalogo sexo = (ItemCatalogo) jCbSexo.getSelectedItem();
        Date fechaNacimiento = jDCFechaNac.getDate();
        String noControl = jTxtNoControl.getText().trim();
        String correo = jTxtCorreo.getText().trim();
        ItemCatalogo carrera = (ItemCatalogo) jCbCarrera.getSelectedItem();
        String semestreTexto = jTxtSemestre.getText().trim();
        String promedioTexto = jTxtPromedio.getText().trim();
        List<ItemCatalogo> materiasSeleccionadas = jListMaterias.getSelectedValuesList();
        ItemCatalogo estado = (ItemCatalogo) jCbEstado.getSelectedItem();
        String ciudad = jTxtCiudad.getText().trim();
        String municipio = jTxtMunicipio.getText().trim();
        String codigoPostal = jTxtCodigoPostal.getText().trim();
        String colonia = jTxtColonia.getText().trim();
        String calle = jTxtCalle.getText().trim();
        String numInterior = jTxtNumInterior.getText().trim();
        String numExterior = jTxtNumExterior.getText().trim();

        //----------------------------------------------------------------------
        // VALIDACIONES
        //---------------------------------------------------------------------- 
        // VALIDA NOMBRE
        if (ValidadorAlumno.esVacio(nombre))
        {
            JOptionPane.showMessageDialog(this,
                    "El nombre es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        // VALIDA QUE EL NOMBRE NO TENGA NUMEROS
        if (!ValidadorAlumno.nombreValido(nombre))
        {
            JOptionPane.showMessageDialog(this,
                    "El nombre no puede contener números.",
                    "Nombre incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------   
        // VALIDA APELLIDO PATERNO
        if (ValidadorAlumno.esVacio(apPaterno))
        {
            JOptionPane.showMessageDialog(this,
                    "El apellido paterno es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        // VALIDA QUE EL APELLIDO PATERNO NO TENGA NUMEROS
        if (!ValidadorAlumno.nombreValido(apPaterno))
        {
            JOptionPane.showMessageDialog(this,
                    "El apellido paterno no puede contener números.",
                    "Nombre incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------   
        // VALIDA APELLIDO MATERNO
        if (ValidadorAlumno.esVacio(apMaterno))
        {
            JOptionPane.showMessageDialog(this,
                    "El apellido materno es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        // VALIDA QUE EL APELLIDO MATERNO NO TENGA NUMEROS
        if (!ValidadorAlumno.nombreValido(apMaterno))
        {
            JOptionPane.showMessageDialog(this,
                    "El apellido materno no puede contener números.",
                    "Nombre incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA SEXO
        if (!ValidadorAlumno.comboBoxValido(jCbSexo.getSelectedItem()))
        {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un sexo válido.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------  
        // VALIDA FECHA DE NACIMIENTO
        String fechaTexto = jDCFechaNac.getDateEditor()
                .getUiComponent() instanceof javax.swing.JTextField
                        ? ((javax.swing.JTextField) jDCFechaNac.getDateEditor()
                                .getUiComponent()).getText().trim()
                        : "";
        // 1. VALIDAR FECHA OBLIGATORIA
        if (fechaTexto.isEmpty())
        {
            JOptionPane.showMessageDialog(this,
                    "La fecha es obligatoria.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        // 2. VALIDAR FECHA INVÁLIDA
        if (fechaNacimiento == null)
        {
            JOptionPane.showMessageDialog(this,
                    "Ingrese una fecha válida.\nFormato: dd/MM/yyyy",
                    "Fecha incorrecta",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        // 3. VALIDAR FECHA FUTURA
        if (!ValidadorAlumno.fechaValida(fechaNacimiento))
        {
            JOptionPane.showMessageDialog(this,
                    "La fecha de nacimiento no puede ser futura.",
                    "Fecha incorrecta",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA NUMERO DE CONTROL
        if (ValidadorAlumno.esVacio(noControl))
        {
            JOptionPane.showMessageDialog(this,
                    "El número de control es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------  
        // VALIDA CORREO
        if (ValidadorAlumno.esVacio(correo))
        {
            JOptionPane.showMessageDialog(this,
                    "El correo es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        // VALIDA FORMATO DEL CORREO
        if (!ValidadorAlumno.correoValido(correo))
        {
            JOptionPane.showMessageDialog(this,
                    "El correo no tiene un formato válido.",
                    "Correo incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA CARRERA
        if (!ValidadorAlumno.comboBoxValido(jCbCarrera.getSelectedItem()))
        {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar una carrera válida.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //--------------------------------------------------------------------------
        // VALIDA SEMESTRE
        if (ValidadorAlumno.esVacio(semestreTexto))
        {
            JOptionPane.showMessageDialog(this,
                    "El semestre es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int semestre = ValidadorAlumno.semestreValido(semestreTexto);
        if (semestre < 0)
        {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un semestre numérico entre 0 y 12.",
                    "Semestre incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------    
        // VALIDA PROMEDIO
        if (ValidadorAlumno.esVacio(promedioTexto))
        {
            JOptionPane.showMessageDialog(this,
                    "El promedio es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        double promedio = ValidadorAlumno.promedioValido(promedioTexto);
        if (promedio < 0)
        {
            JOptionPane.showMessageDialog(this,
                    "Ingrese un promedio numérico entre 0 y 10.",
                    "Promedio incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------    
        // VALIDA MATERIAS
        if (!ValidadorAlumno.maxListaValida(materiasSeleccionadas))
        {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar al menos una materia y máximo 7.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA ESTADO
        if (!ValidadorAlumno.comboBoxValido(estado))
        {
            JOptionPane.showMessageDialog(this,
                    "Debe seleccionar un estado.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA CIUDAD
        if (ValidadorAlumno.esVacio(ciudad))
        {
            JOptionPane.showMessageDialog(this,
                    "La ciudad es obligatoria.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA MUNICIPIO
        if (ValidadorAlumno.esVacio(municipio))
        {
            JOptionPane.showMessageDialog(this,
                    "El municipio o alcaldía es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA CODIGO POSTAL
        if (!codigoPostal.matches("\\d{5}"))
        {
            JOptionPane.showMessageDialog(this,
                    "El código postal debe tener 5 dígitos.",
                    "Código postal incorrecto",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA COLONIA
        if (ValidadorAlumno.esVacio(colonia))
        {
            JOptionPane.showMessageDialog(this,
                    "La colonia es obligatoria.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA CALLE
        if (ValidadorAlumno.esVacio(calle))
        {
            JOptionPane.showMessageDialog(this,
                    "La calle es obligatoria.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        //----------------------------------------------------------------------
        // VALIDA NUMERO INTERIOR (es opcional, no se valida)
        //----------------------------------------------------------------------
        // VALIDA NUMERO EXTERIOR
        if (ValidadorAlumno.esVacio(numExterior))
        {
            JOptionPane.showMessageDialog(this,
                    "El número exterior es obligatorio.",
                    "Campo requerido",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        //----------------------------------------------------------------------
        // CREACIÓN DE ALUMNO
        //----------------------------------------------------------------------
        Domicilio domicilio = new Domicilio(
                estado,
                municipio,
                ciudad,
                colonia,
                calle,
                numExterior,
                numInterior.isEmpty() ? null : numInterior,
                codigoPostal
        );
        Alumno nuevoAlumno = new Alumno(
                nombre,
                apPaterno,
                apMaterno,
                sexo,
                fechaNacimiento,
                noControl,
                correo,
                carrera,
                semestre,
                promedio,
                materiasSeleccionadas,
                domicilio
        );
        //----------------------------------------------------------------------
        // GUARDA ALUMNO (alumno, domicilio y materias en una sola transacción)
        boolean edicionEstudiante;
        try
        {
            edicionEstudiante = controllerEdicion.actualizarAlumno(nuevoAlumno);
        } catch (AppException e)
        {
            log.warn("Edición rechazada, No. control {}: {}", noControl, e.getMessage());
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "No se pudo guardar",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!edicionEstudiante)
        {
            log.warn("Edición rechazada, el alumno ya no está activo: {}", noControl);
            JOptionPane.showMessageDialog(this,
                    "El alumno ya no se encuentra registrado.",
                    "Alumno no encontrado",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Alumno actualizado correctamente.",
                "Alumno actualizado ",
                JOptionPane.INFORMATION_MESSAGE);
        VentanaConsulta ventana = new VentanaConsulta(controllerEdicion);
        ventana.setVisible(true);
        log.info("Datos actualizados correctamente para el alumno con Control: {}", noControl);
        this.dispose();
        //----------------------------------------------------------------------
        // LIMPIA TODOS LOS CAMPOS
        limpiar();
    }//GEN-LAST:event_jButtonGuardarActionPerformed

//------------------------------------------------------------------------------
    private void limpiar()
    {
        jTxtNombre.setText("");
        jTxtApPaterno.setText("");
        jTxtApMaterno.setText("");
        jCbSexo.setSelectedIndex(0);
        jCbEstado.setSelectedIndex(0);
        jDCFechaNac.setDate(null);
        jTxtNoControl.setText("");
        jTxtCorreo.setText("");
        jCbCarrera.setSelectedIndex(0);
        jTxtSemestre.setText("");
        jTxtPromedio.setText("");
        jListMaterias.clearSelection();
        jTxtCiudad.setText("");
        jTxtMunicipio.setText("");
        jTxtCodigoPostal.setText("");
        jTxtColonia.setText("");
        jTxtCalle.setText("");
        jTxtNumInterior.setText("");
        jTxtNumExterior.setText("");
    }

    private void jButtonInicioActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonInicioActionPerformed
    {//GEN-HEADEREND:event_jButtonInicioActionPerformed
        VentanaInicio ventana = new VentanaInicio(controllerEdicion);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonInicioActionPerformed

    private void jButtonAltaActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonAltaActionPerformed
    {//GEN-HEADEREND:event_jButtonAltaActionPerformed
        VentanaAlta ventana = new VentanaAlta(controllerEdicion);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonAltaActionPerformed

    private void jButtonConsultaActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonConsultaActionPerformed
    {//GEN-HEADEREND:event_jButtonConsultaActionPerformed
        VentanaConsulta ventana = new VentanaConsulta(controllerEdicion);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonConsultaActionPerformed

    private void jButtonCancelarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonCancelarActionPerformed
    {//GEN-HEADEREND:event_jButtonCancelarActionPerformed
        //----------------------------------------------------------------------
        // CONFIRMACIÓN ANTES DE CANCELAR EDICIÓN
        int respuesta = JOptionPane.showConfirmDialog(this,
            "¿Está seguro que desea cancelar la edición del alumno?",
            "Cancelar edición",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        //----------------------------------------------------------------------
        // CANCELAR
        if (respuesta != JOptionPane.YES_OPTION)
        {
            return;
        }
        //----------------------------------------------------------------------
        // CONFIRMAR
        VentanaConsulta ventana = new VentanaConsulta(controllerEdicion);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonCancelarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JScrollPane scrollFormulario;
    private javax.swing.JButton jButtonAlta;
    private javax.swing.JButton jButtonCancelar;
    private javax.swing.JButton jButtonConsulta;
    private javax.swing.JButton jButtonGuardar;
    private javax.swing.JButton jButtonInicio;
    private javax.swing.JComboBox<ItemCatalogo> jCbCarrera;
    private javax.swing.JComboBox<ItemCatalogo> jCbEstado;
    private javax.swing.JComboBox<ItemCatalogo> jCbSexo;
    private com.toedter.calendar.JDateChooser jDCFechaNac;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JList<ItemCatalogo> jListMaterias;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPnlDatosAcademicos;
    private javax.swing.JPanel jPnlDatosPersonales;
    private javax.swing.JPanel jPnlDomicilio;
    private javax.swing.JPanel jPnlMaterias;
    private javax.swing.JScrollPane jScrollMaterias;
    private javax.swing.JTextField jTxtApMaterno;
    private javax.swing.JTextField jTxtApPaterno;
    private javax.swing.JTextField jTxtCalle;
    private javax.swing.JTextField jTxtCiudad;
    private javax.swing.JTextField jTxtCodigoPostal;
    private javax.swing.JTextField jTxtColonia;
    private javax.swing.JTextField jTxtCorreo;
    private javax.swing.JTextField jTxtMunicipio;
    private javax.swing.JTextField jTxtNoControl;
    private javax.swing.JTextField jTxtNombre;
    private javax.swing.JTextField jTxtNumExterior;
    private javax.swing.JTextField jTxtNumInterior;
    private javax.swing.JTextField jTxtPromedio;
    private javax.swing.JTextField jTxtSemestre;
    // End of variables declaration//GEN-END:variables
}
