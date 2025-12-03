import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.List;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class frmBiblioteca implements ActionListener {   // ← CORRECCIÓN

    private JFrame frame;
    private JTextField txtFiltrarCategoria;
    private JTable tblLlibres;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    frmBiblioteca window = new frmBiblioteca();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public frmBiblioteca() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                try {
                    FillLlibres(DataActions.GetAllLlibres());
                } catch (SQLException e1) {
                    JOptionPane.showMessageDialog(frame, e1.getMessage());
                }
            }
        });

        frame.setBounds(100, 100, 450, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panelSuperior = new JPanel();
        frame.getContentPane().add(panelSuperior, BorderLayout.NORTH);

        txtFiltrarCategoria = new JTextField();
        panelSuperior.add(txtFiltrarCategoria);
        txtFiltrarCategoria.setColumns(10);

        JButton btnFiltrarCategoria = new JButton("Filtrar categoria");
        btnFiltrarCategoria.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String categoria = txtFiltrarCategoria.getText();
                    if (categoria == null || categoria.trim().length() == 0) {
                        FillLlibres(DataActions.GetAllLlibres());
                    } else {
                        FillLlibres(DataActions.GetLlibresPerCategoria(categoria));
                    }
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(frame, e1.getMessage());
                }
            }
        });
        panelSuperior.add(btnFiltrarCategoria);

        JPanel panelInferior = new JPanel();
        frame.getContentPane().add(panelInferior, BorderLayout.SOUTH);

        JButton btnDoblaPreu = new JButton("Dobla preu");
        btnDoblaPreu.addActionListener(this);
        panelInferior.add(btnDoblaPreu);

        JScrollPane scrollPane = new JScrollPane();
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);

        tblLlibres = new JTable();
        tblLlibres.setModel(new DefaultTableModel(new Object[][] {},
                new String[] { "Titol", "Categoria", "N.P\u00E0gines", "Preu" }) {
            Class[] columnTypes = new Class[] { String.class, String.class, String.class, String.class };

            public Class getColumnClass(int columnIndex) {
                return columnTypes[columnIndex];
            }
        });
        tblLlibres.getColumnModel().getColumn(0).setPreferredWidth(242);
        tblLlibres.getColumnModel().getColumn(1).setPreferredWidth(183);
        tblLlibres.getColumnModel().getColumn(2).setPreferredWidth(94);
        scrollPane.setViewportView(tblLlibres);
    }

    private void FillLlibres(List<DTOMainformLlibre> llibres) {
        DefaultTableModel model = (DefaultTableModel) tblLlibres.getModel();

        for (int i = model.getRowCount() - 1; i >= 0; i--) {
            model.removeRow(i);
        }

        for (DTOMainformLlibre llibre : llibres) {
            model.addRow(new Object[] { llibre.getTitol(), llibre.getCategoria(), llibre.getNumPagines(),
                    llibre.getPreu() });
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            Integer num = DataActions.DoblaPreu();
            JOptionPane.showMessageDialog(frame, num.toString() + " preus actualitzats");
            FillLlibres(DataActions.GetAllLlibres());
        } catch (Exception e1) {
            JOptionPane.showMessageDialog(frame, e1.getMessage());
        }
    }

}
