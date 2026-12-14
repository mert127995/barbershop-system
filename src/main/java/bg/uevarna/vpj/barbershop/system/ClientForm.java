package bg.uevarna.vpj.barbershop.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientForm extends JFrame {
    private final ServiceRepository serviceRepo = new ServiceRepository();
    private final AppointmentRepository appointmentRepo = new AppointmentRepository();

    private JTable servicesTable;
    private DefaultTableModel tableModel;
    private JTextField nameField;
    private JTextField phoneField;
    private JComboBox<String> barberBox;
    private JComboBox<Service> serviceBox;
    private JTextField dateField;

    public ClientForm() {
        setTitle("Royal Cut - Клиентски портал");
        setSize(820, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(245, 238, 220));
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel headerLabel = new JLabel("КЛИЕНТСКИ ПОРТАЛ — Услуги и записване на час");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        headerLabel.setForeground(new Color(60, 45, 30));

        JButton backBtn = new JButton("← Назад към вход");
        backBtn.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        topPanel.add(headerLabel, BorderLayout.WEST);
        topPanel.add(backBtn, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Услуга", "Цена (лв.)", "Времетраене (мин.)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        servicesTable = new JTable(tableModel);
        servicesTable.setRowHeight(26);
        JScrollPane scrollPane = new JScrollPane(servicesTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Нашите услуги и цени"));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 12));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Запишете своя час"),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        formPanel.setPreferredSize(new Dimension(360, 0));

        nameField = new JTextField();
        phoneField = new JTextField();
        barberBox = new JComboBox<>(new String[]{"Николай (Master Barber)", "Александър", "Димитър"});
        serviceBox = new JComboBox<>();
        dateField = new JTextField("2026-12-15 15:00");

        JButton bookBtn = new JButton("Запази час");
        bookBtn.setBackground(new Color(46, 139, 87));
        bookBtn.setForeground(Color.WHITE);
        bookBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        bookBtn.addActionListener(e -> bookAppointment());

        formPanel.add(new JLabel("Вашето име:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Телефон:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Изберете бръснар:"));
        formPanel.add(barberBox);
        formPanel.add(new JLabel("Изберете услуга:"));
        formPanel.add(serviceBox);
        formPanel.add(new JLabel("Дата и час (ГГГГ-ММ-ДД ЧЧ:ММ):"));
        formPanel.add(dateField);
        formPanel.add(new JLabel(""));
        formPanel.add(bookBtn);

        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.EAST);

        loadServicesData();
    }

    private void loadServicesData() {
        tableModel.setRowCount(0);
        serviceBox.removeAllItems();
        List<Service> services = serviceRepo.getAllServices();
        for (Service s : services) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), String.format("%.2f", s.getPrice()), s.getDurationMin()});
            serviceBox.addItem(s);
        }
    }

    private void bookAppointment() {
        String clientName = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String date = dateField.getText().trim();
        Service selectedService = (Service) serviceBox.getSelectedItem();

        if (clientName.isEmpty() || phone.isEmpty() || date.isEmpty() || selectedService == null) {
            JOptionPane.showMessageDialog(this, "Моля, попълнете всички полета!", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Appointment app = new Appointment(
                clientName,
                phone,
                (String) barberBox.getSelectedItem(),
                selectedService.getId(),
                date,
                "Очаква потвърждение"
        );
        appointmentRepo.addAppointment(app);

        JOptionPane.showMessageDialog(this, "Часът ви е записан успешно!", "Успех", JOptionPane.INFORMATION_MESSAGE);
        nameField.setText("");
        phoneField.setText("");
    }
}
