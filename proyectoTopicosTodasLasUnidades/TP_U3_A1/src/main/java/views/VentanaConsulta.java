package views;

import controller.AlumnoController;
import controller.CatalogoController;
import java.awt.Component;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import model.Alumno;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import validaciones.ValidadorAlumno;
import javax.swing.table.DefaultTableCellRenderer;

public class VentanaConsulta extends javax.swing.JFrame
{

    private AlumnoController controllerConsulta;
    private static final Logger log = LoggerFactory.getLogger(VentanaConsulta.class);

    public VentanaConsulta(AlumnoController controller)
    {
        initComponents();
        setTitle("Consulta de alumnos");
        setSize(800, 650);
        setResizable(false);
        setLocationRelativeTo(null);
        controllerConsulta = controller;
        cargarCatalogo();
        configurarFiltros();
        jTableAlumnos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTableAlumnos.getTableHeader().setReorderingAllowed(false);
        int[] anchos={115,250,210,80,80,75,65,65,150,150,230,100,150};
        for(int i=0;i<anchos.length;i++) jTableAlumnos.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        limpiarResultados();
        permiteClickEnTabla();
        configurarIconosTabla();
        configurarMenuPestañas();
    }


    private void configurarFiltros() {
        CatalogoController catalogo = new CatalogoController();
        filtroSexo.addItem("Todos");
        catalogo.obtenerSexo().stream().skip(1).forEach(filtroSexo::addItem);
        filtroEstado.addItem("Todos");
        catalogo.obtenerEstados().stream().skip(1).forEach(filtroEstado::addItem);
        for (javax.swing.JComboBox<?> combo : new javax.swing.JComboBox<?>[]{jCbCarrera,jCbSemestre,filtroSexo,filtroEstado})
            combo.addActionListener(e -> limpiarResultados());
        javax.swing.event.DocumentListener escucha = new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { limpiarResultados(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { limpiarResultados(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { limpiarResultados(); }
        };
        for (javax.swing.JTextField campo : new javax.swing.JTextField[]{jTxtBusqueda,filtroApellido,filtroCorreo,filtroPromedio})
            campo.getDocument().addDocumentListener(escucha);
        panelFiltros.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 16));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    }

    private void limpiarResultados() {
        ((javax.swing.table.DefaultTableModel) jTableAlumnos.getModel()).setRowCount(0);
        mostrarTabla();
    }

    private boolean contiene(String valor, String filtro) {
        return valor.toLowerCase(java.util.Locale.ROOT).contains(filtro.trim().toLowerCase(java.util.Locale.ROOT));
    }

    private void configurarMenuPestañas()
    {
        jButtonConsulta.setOpaque(true);
        jButtonConsulta.setBackground(new java.awt.Color(70, 100, 170));
        jButtonConsulta.setForeground(java.awt.Color.WHITE);
        jButtonConsulta.setBorderPainted(false);
        jButtonConsulta.setFocusPainted(false);
        estiloBotonInactivo(jButtonInicio);
        estiloBotonInactivo(jButtonAlta);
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
    private void permiteClickEnTabla()
    {
        jTableAlumnos.addMouseListener(new java.awt.event.MouseAdapter()
        {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt)
            {
                int fila = jTableAlumnos.rowAtPoint(evt.getPoint());
                int columna = jTableAlumnos.columnAtPoint(evt.getPoint());
                if (fila == -1 || columna == -1)
                {
                    return;
                }
                // Ignorar filas que contienen mensajes
                Object valor = jTableAlumnos.getValueAt(fila, 0);
                if (valor == null || !valor.toString().matches("\\d+"))
                {
                    return;
                }
                // Columna 5: Más informacion
                if (columna == 5)
                {
                    mostrarInfo(fila);
                } // Columna 6: Editar
                else if (columna == 6)
                {
                    editarAlumno(fila);
                } // Columa 7: Eliminar
                else if (columna == 7)
                {
                    eliminarAlumno(fila);
                }
            }
        });
    }
//------------------------------------------------------------------------------

    private void cargarCatalogo()
    {
        CatalogoController catalogo = new CatalogoController();
        List<String> carreras = new ArrayList<>(catalogo.obtenerCarrera());
        List<String> semestres = new ArrayList<>(catalogo.obtenerSemestres());
        carreras.set(0, "Todas las carreras");
        semestres.set(0, "Todos los semestres");
        jCbCarrera.setModel(new javax.swing.DefaultComboBoxModel<>(carreras.toArray(new String[0])));
        jCbSemestre.setModel(new javax.swing.DefaultComboBoxModel<>(semestres.toArray(new String[0])));
    }

//------------------------------------------------------------------------------
    public void cargarTabla(List<Alumno> alumno, String filtroCarrera, String filtroSemestre)
    {
        mostrarTabla();
        javax.swing.table.DefaultTableModel modelo = (javax.swing.table.DefaultTableModel) jTableAlumnos.getModel();
        modelo.setRowCount(0);
        // Alumno encontrado
        if (alumno != null)
        {
            agregarFila(modelo, alumno);
            return;
        }
        // Filtros
        List<Alumno> lista = controllerConsulta.consultaAlumnos();
        for (Alumno a : lista)
        {
            boolean coincideCarrera = "Todas las carreras".equals(filtroCarrera) || a.getCarrera().equals(filtroCarrera);
            boolean coincideSemestre = "Todos los semestres".equals(filtroSemestre) || jCbSemestre.getSelectedIndex() == a.getSemestre();
            if (coincideCarrera && coincideSemestre)
            {
                agregarFila(modelo, java.util.Collections.singletonList(a));
            }
        }
        // Sin resultados por filtro
        if (modelo.getRowCount() == 0)
        {
            modelo.addRow(new Object[]
            {
                "Sin resultados", "", "", "", "", "", "", ""
            });
        }
    }

//------------------------------------------------------------------------------
    private void agregarFila(javax.swing.table.DefaultTableModel modelo, List<Alumno> alumno)
    {
        for (Alumno a : alumno)
        {
            modelo.addRow(new Object[]
            {
                a.getNoControl(),
                a.getNombreCompleto(),
                a.getCarrera(),
                a.getSemestre(),
                a.getPromedio(), null, null, null, a.getApPaterno(), a.getApMaterno(), a.getCorreo(), a.getSexo(), a.getEstado(),
            });
        }
    }

//------------------------------------------------------------------------------
    private void mostrarInfo(int fila)
    {
        String noControl = jTableAlumnos.getValueAt(fila, 0).toString();
        List<Alumno> alumno = controllerConsulta.consultaPorNumControlONombre(noControl);
        if (alumno == null || alumno.isEmpty())
        {
            JOptionPane.showMessageDialog(
                    this,
                    "No se encontró al alumno.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        String materiasTexto = "";
        if (alumno.getFirst().getMateriasSeleccionadas() != null)
        {
            String limpia = alumno.getFirst().getMateriasSeleccionadas().toString()
                    .replace("[", "")
                    .replace("]", "")
                    .trim();
            if (!limpia.isEmpty())
            {
                materiasTexto = "\n- " + limpia.replace(", ", "\n- ").replace(",", "\n- ");
            }
        }
        String fechaTexto = (alumno.getFirst().getFechaNacimiento() != null)
                ? new java.text.SimpleDateFormat("dd/MM/yyyy").format(alumno.getFirst().getFechaNacimiento())
                : "";
        JOptionPane.showMessageDialog(this,
                "Información adicional de " + alumno.getFirst().getNombre() + "\n\n"
                + "Correo: " + alumno.getFirst().getCorreo() + "\n"
                + "Fecha de nacimiento: " + fechaTexto + "\n"
                + "Materias: " + materiasTexto,
                "Información adicional",
                JOptionPane.INFORMATION_MESSAGE);
    }

//------------------------------------------------------------------------------
    private void editarAlumno(int fila)
    {
        String noControl = jTableAlumnos.getValueAt(fila, 0).toString();
        List<Alumno> alumno = controllerConsulta.consultaPorNumControlONombre(noControl);
        if (alumno == null || alumno.isEmpty())
        {
            JOptionPane.showMessageDialog(
                    this,
                    "No se encontró al alumno.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        VentanaEdicion ventana = new VentanaEdicion(controllerConsulta, alumno.getFirst());
        ventana.setVisible(true);
        this.dispose();
    }

//------------------------------------------------------------------------------
    private void eliminarAlumno(int fila)
    {
        // SE OBTIENE EL ALUMNO DE LA FILA
        String noControl = jTableAlumnos.getValueAt(fila, 0).toString();
        List<Alumno> alumno = controllerConsulta.consultaPorNumControlONombre(noControl);
        if (alumno == null || alumno.isEmpty())
        {
            JOptionPane.showMessageDialog(this,
                    "No se encontró al alumno.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // CONFIRMACIÓN 
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea dar de baja al alumno?\n\n"
                + "No. Control: " + alumno.getFirst().getNoControl() + "\n"
                + "Nombre: " + alumno.getFirst().getNombre() + " " + alumno.getFirst().getApPaterno() + " " + alumno.getFirst().getApMaterno() + "\n",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        //----------------------------------------------------------------------
        // CANCELAR BAJA
        if (respuesta != JOptionPane.YES_OPTION)
        {
            return;
        }
        //----------------------------------------------------------------------
        //  BAJA DEL ALUMNO
        boolean eliminarEstudiante = controllerConsulta.eliminaAlumno(alumno.getFirst());
        if (!eliminarEstudiante)
        {
            JOptionPane.showMessageDialog(this,
                    "Error en la eliminación",
                    "Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this,
                "ALUMNO ELIMINADO CORRECTAMENTE",
                "Alumno eliminado",
                JOptionPane.INFORMATION_MESSAGE);
        jButtonMostrarActionPerformed(null);
    }

    private void mostrarMensaje(String mensaje)
    {
        JLabel etiqueta = new JLabel(mensaje, JLabel.CENTER);
        etiqueta.setFont(new java.awt.Font("Segoe UI", 0, 16));
        jScrollPane1.setViewportView(etiqueta);
    }

    private void mostrarTabla()
    {
        jScrollPane1.setViewportView(jTableAlumnos);
    }

    private void configurarIconosTabla()
    {
        ImageIcon iconoInfo = new ImageIcon(getClass().getResource("/images/info32px.png"));
        ImageIcon iconoEditar = new ImageIcon(getClass().getResource("/images/edit32px.png"));
        ImageIcon iconoEliminar = new ImageIcon(getClass().getResource("/images/delete32px.png"));
        // Redimensionar las imágenes
        Image imagenInfo = iconoInfo.getImage()
                .getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        Image imagenEditar = iconoEditar.getImage()
                .getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        Image imagenEliminar = iconoEliminar.getImage()
                .getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        iconoInfo = new ImageIcon(imagenInfo);
        iconoEditar = new ImageIcon(imagenEditar);
        iconoEliminar = new ImageIcon(imagenEliminar);
        // Columna 5: Editar
        jTableAlumnos.getColumnModel()
                .getColumn(5)
                .setCellRenderer(new RenderIcono(iconoInfo));
        // Columna 6: Editar
        jTableAlumnos.getColumnModel()
                .getColumn(6)
                .setCellRenderer(new RenderIcono(iconoEditar));
        // Columna 7: Eliminar
        jTableAlumnos.getColumnModel()
                .getColumn(7)
                .setCellRenderer(new RenderIcono(iconoEliminar));
    }

//------------------------------------------------------------------------------
    private class RenderIcono extends DefaultTableCellRenderer
    {

        private final ImageIcon icono;

        public RenderIcono(ImageIcon icono)
        {
            this.icono = icono;
            setHorizontalAlignment(JLabel.CENTER);
        }

        @Override
        public Component getTableCellRendererComponent(javax.swing.JTable tabla, Object valor, boolean seleccionado, boolean tieneFoco, int fila, int columna)
        {
            super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);
            setText("");
            // Verificar si la fila actual es un alumno real (comprobando la columna 0)
            Object idVal = tabla.getValueAt(fila, 0);
            if (idVal == null || idVal.toString().trim().isEmpty() || !idVal.toString().matches("\\d+"))
            {
                setIcon(null); // Oculta el ícono si es un mensaje
            } else
            {
                setIcon(icono); // Muestra el ícono si es un alumno
            }
            return this;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {

        panelSuperior = new javax.swing.JPanel();
        panelContenido = new javax.swing.JPanel();
        panelFiltros = new javax.swing.JPanel();
        panelAcciones = new javax.swing.JPanel();
        panelFiltro0 = new javax.swing.JPanel();
        etiquetaFiltro0 = new javax.swing.JLabel();
        panelFiltro1 = new javax.swing.JPanel();
        etiquetaFiltro1 = new javax.swing.JLabel();
        panelFiltro2 = new javax.swing.JPanel();
        etiquetaFiltro2 = new javax.swing.JLabel();
        filtroSexo = new javax.swing.JComboBox<>();
        panelFiltro3 = new javax.swing.JPanel();
        etiquetaFiltro3 = new javax.swing.JLabel();
        filtroApellido = new javax.swing.JTextField();
        panelFiltro4 = new javax.swing.JPanel();
        etiquetaFiltro4 = new javax.swing.JLabel();
        filtroCorreo = new javax.swing.JTextField();
        panelFiltro5 = new javax.swing.JPanel();
        etiquetaFiltro5 = new javax.swing.JLabel();
        filtroPromedio = new javax.swing.JTextField();
        panelFiltro6 = new javax.swing.JPanel();
        etiquetaFiltro6 = new javax.swing.JLabel();
        filtroEstado = new javax.swing.JComboBox<>();
        panelFiltro7 = new javax.swing.JPanel();
        etiquetaFiltro7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jButtonInicio = new javax.swing.JButton();
        jButtonAlta = new javax.swing.JButton();
        jButtonConsulta = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jTxtBusqueda = new javax.swing.JTextField();
        jButtonMostrar = new javax.swing.JButton();
        jCbCarrera = new javax.swing.JComboBox<>();
        jCbSemestre = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableAlumnos = new javax.swing.JTable();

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
        jButtonAlta.setOpaque(false);
        jButtonAlta.setBorderPainted(false);
        jButtonAlta.setFocusPainted(false);
        jButtonAlta.setContentAreaFilled(false);
        jButtonAlta.setForeground(new java.awt.Color(230, 230, 230));
        jButtonAlta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAltaActionPerformed(evt);
            }
        });

        jButtonConsulta.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonConsulta.setText("Consultar alumnos");
        jButtonConsulta.setOpaque(true);
        jButtonConsulta.setBorderPainted(false);
        jButtonConsulta.setFocusPainted(false);
        jButtonConsulta.setContentAreaFilled(true);
        jButtonConsulta.setForeground(new java.awt.Color(255, 255, 255));
        jButtonConsulta.setBackground(new java.awt.Color(70, 100, 170));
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

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Consulta de alumnos");



        jTxtBusqueda.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N





        jButtonMostrar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButtonMostrar.setText("Mostrar");
        jButtonMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonMostrarActionPerformed(evt);
            }
        });

        jCbCarrera.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jCbCarrera.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));

        jCbSemestre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jTableAlumnos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {

            },
            new String []
            {
                "No. de Control", "Nombre", "Carrera", "Semestre", "Promedio", "Más info.", "Editar", "Eliminar", "Apellido paterno", "Apellido materno", "Correo", "Sexo", "Estado"
            }
        )
        {
            boolean[] canEdit = new boolean []
            {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex)
            {
                return false;
            }
        });
        jTableAlumnos.setRowHeight(30);
        jScrollPane1.setViewportView(jTableAlumnos);

        getContentPane().setLayout(new java.awt.BorderLayout());
        panelSuperior.setLayout(new java.awt.BorderLayout());
        panelContenido.setLayout(new java.awt.BorderLayout());
        panelFiltros.setLayout(new java.awt.GridLayout(0, 2, 8, 5));
        panelFiltro0.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro0.setText("Nombre o número de control");
        panelFiltro0.add(etiquetaFiltro0, java.awt.BorderLayout.NORTH);
        panelFiltro0.add(jTxtBusqueda, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro0);
        panelFiltro1.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro1.setText("Carrera");
        panelFiltro1.add(etiquetaFiltro1, java.awt.BorderLayout.NORTH);
        panelFiltro1.add(jCbCarrera, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro1);
        panelFiltro2.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro2.setText("Semestre");
        panelFiltro2.add(etiquetaFiltro2, java.awt.BorderLayout.NORTH);
        panelFiltro2.add(jCbSemestre, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro2);
        panelFiltro3.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro3.setText("Sexo");
        panelFiltro3.add(etiquetaFiltro3, java.awt.BorderLayout.NORTH);
        panelFiltro3.add(filtroSexo, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro3);
        panelFiltro4.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro4.setText("Apellido paterno");
        panelFiltro4.add(etiquetaFiltro4, java.awt.BorderLayout.NORTH);
        panelFiltro4.add(filtroApellido, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro4);
        panelFiltro5.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro5.setText("Correo electrónico");
        panelFiltro5.add(etiquetaFiltro5, java.awt.BorderLayout.NORTH);
        panelFiltro5.add(filtroCorreo, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro5);
        panelFiltro6.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro6.setText("Promedio");
        panelFiltro6.add(etiquetaFiltro6, java.awt.BorderLayout.NORTH);
        panelFiltro6.add(filtroPromedio, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro6);
        panelFiltro7.setLayout(new java.awt.BorderLayout(0, 3));
        etiquetaFiltro7.setText("Estado");
        panelFiltro7.add(etiquetaFiltro7, java.awt.BorderLayout.NORTH);
        panelFiltro7.add(filtroEstado, java.awt.BorderLayout.CENTER);
        panelFiltros.add(panelFiltro7);
        panelAcciones.add(jButtonMostrar);
        panelContenido.add(jLabel1, java.awt.BorderLayout.NORTH);
        panelContenido.add(panelFiltros, java.awt.BorderLayout.CENTER);
        panelContenido.add(panelAcciones, java.awt.BorderLayout.SOUTH);
        panelSuperior.add(jPanel2, java.awt.BorderLayout.NORTH);
        panelSuperior.add(panelContenido, java.awt.BorderLayout.CENTER);
        getContentPane().add(panelSuperior, java.awt.BorderLayout.NORTH);
        jTableAlumnos.setAutoResizeMode(0);
        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);
        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void jButtonInicioActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonInicioActionPerformed
    {//GEN-HEADEREND:event_jButtonInicioActionPerformed
        VentanaInicio ventana = new VentanaInicio(controllerConsulta);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonInicioActionPerformed

    private void jButtonAltaActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonAltaActionPerformed
    {//GEN-HEADEREND:event_jButtonAltaActionPerformed
        VentanaAlta ventana = new VentanaAlta(controllerConsulta);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonAltaActionPerformed

    private void jButtonConsultaActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonConsultaActionPerformed
    {//GEN-HEADEREND:event_jButtonConsultaActionPerformed
        VentanaConsulta ventana = new VentanaConsulta(controllerConsulta);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButtonConsultaActionPerformed

    private void jButtonMostrarActionPerformed(java.awt.event.ActionEvent evt)//GEN-FIRST:event_jButtonMostrarActionPerformed
    {//GEN-HEADEREND:event_jButtonMostrarActionPerformed
        limpiarResultados();
        String busqueda = jTxtBusqueda.getText().trim();
        Double promedio = null;
        if (!filtroPromedio.getText().trim().isEmpty()) {
            try {
                promedio = Double.parseDouble(filtroPromedio.getText().trim().replace(',', '.'));
                if (!Double.isFinite(promedio) || promedio < 0 || promedio > 10) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un promedio entre 0 y 10.");
                return;
            }
        }
        List<Alumno> resultados = new ArrayList<>();
        for (Alumno a : controllerConsulta.consultaAlumnos()) {
            if ((contiene(a.getNombreCompleto(), busqueda) || contiene(a.getNoControl(), busqueda))
                && (jCbCarrera.getSelectedIndex()==0 || a.getCarrera().equals(jCbCarrera.getSelectedItem()))
                && (jCbSemestre.getSelectedIndex()==0 || a.getSemestre()==jCbSemestre.getSelectedIndex())
                && (filtroSexo.getSelectedIndex()==0 || a.getSexo().equals(filtroSexo.getSelectedItem()))
                && (filtroEstado.getSelectedIndex()==0 || a.getEstado().equals(filtroEstado.getSelectedItem()))
                && contiene(a.getApPaterno(), filtroApellido.getText())
                && contiene(a.getCorreo(), filtroCorreo.getText())
                && (promedio == null || Double.compare(a.getPromedio(), promedio)==0)) resultados.add(a);
        }
        if (resultados.isEmpty()) mostrarMensaje("Sin resultados");
        else cargarTabla(resultados, null, null);
    }//GEN-LAST:event_jButtonMostrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelSuperior;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelFiltros;
    private javax.swing.JPanel panelAcciones;
    private javax.swing.JPanel panelFiltro0;
    private javax.swing.JLabel etiquetaFiltro0;
    private javax.swing.JPanel panelFiltro1;
    private javax.swing.JLabel etiquetaFiltro1;
    private javax.swing.JPanel panelFiltro2;
    private javax.swing.JLabel etiquetaFiltro2;
    private javax.swing.JComboBox<String> filtroSexo;
    private javax.swing.JPanel panelFiltro3;
    private javax.swing.JLabel etiquetaFiltro3;
    private javax.swing.JTextField filtroApellido;
    private javax.swing.JPanel panelFiltro4;
    private javax.swing.JLabel etiquetaFiltro4;
    private javax.swing.JTextField filtroCorreo;
    private javax.swing.JPanel panelFiltro5;
    private javax.swing.JLabel etiquetaFiltro5;
    private javax.swing.JTextField filtroPromedio;
    private javax.swing.JPanel panelFiltro6;
    private javax.swing.JLabel etiquetaFiltro6;
    private javax.swing.JComboBox<String> filtroEstado;
    private javax.swing.JPanel panelFiltro7;
    private javax.swing.JLabel etiquetaFiltro7;

    private javax.swing.JButton jButtonAlta;
    private javax.swing.JButton jButtonConsulta;
    private javax.swing.JButton jButtonInicio;
    private javax.swing.JButton jButtonMostrar;
    private javax.swing.JComboBox<String> jCbCarrera;
    private javax.swing.JComboBox<String> jCbSemestre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableAlumnos;
    private javax.swing.JTextField jTxtBusqueda;
    // End of variables declaration//GEN-END:variables
}
