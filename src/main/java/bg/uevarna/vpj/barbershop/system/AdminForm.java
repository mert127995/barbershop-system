package bg.uevarna.vpj.barbershop.system;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminForm extends JFrame {
    private final AppointmentRepository appointmentRepo = new AppointmentRepository();
    private final ServiceRepository serviceRepo = new ServiceRepository();

    private JTable appointmentsTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JComboBox<String> statusBox;

    public AdminForm() {
        setTitle("Royal Cut - Администраторски панел");
        setSize(950, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(35, 39, 46));
        topPanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel titleLabel = new JLabel("АДМИНИСТРАТОРСКИ ПАНЕЛ — Управление на график и услуги");
        titleLabel.setForeground(new Color(255, 193, 7));
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

        JButton logoutBtn = new JButton("Изход");
        logoutBtn.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(logoutBtn, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        searchField = new JTextField(22);
        JButton searchBtn = new JButton("Търси (Име / Телефон)");
        JButton resetBtn = new JButton("Покажи всички");

        searchBtn.addActionListener(e -> loadAppointments(searchField.getText()));
        resetBtn.addActionListener(e -> {
            searchField.setText("");
            loadAppointments("");
        });

        searchPanel.add(new JLabel("Търсене на клиент:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(resetBtn);

        String[] columns = {"ID", "Клиент", "Телефон", "Бръснар", "Услуга", "Дата и час", "Статус"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        appointmentsTable = new JTable(tableModel);
        appointmentsTable.setRowHeight(26);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(appointmentsTable), BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        actionPanel.setBackground(new Color(235, 238, 242));

        statusBox = new JComboBox<>(new String[]{"Потвърден", "Завършен", "Отменен"});
        JButton updateStatusBtn = new JButton("Промени статус (UPDATE)");
        updateStatusBtn.setBackground(new Color(0, 123, 255));
        updateStatusBtn.setForeground(Color.WHITE);
        updateStatusBtn.addActionListener(e -> updateSelectedStatus());

        JButton deleteBtn = new JButton("Изтрий час (DELETE)");
        deleteBtn.setBackground(new Color(220, 53, 69));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(e -> deleteSelectedAppointment());

        JButton addServiceBtn = new JButton("+ Нова услуга");
        addServiceBtn.setBackground(new Color(40, 167, 69));
        addServiceBtn.setForeground(Color.WHITE);
        addServiceBtn.addActionListener(e -> openAddServiceDialog());

        actionPanel.add(new JLabel("Нов статус:"));
        actionPanel.add(statusBox);
        actionPanel.add(updateStatusBtn);
        actionPanel.add(deleteBtn);
        actionPanel.add(Box.createHorizontalStrut(30));
        actionPanel.add(addServiceBtn);

        add(actionPanel, BorderLayout.SOUTH);

        loadAppointments("");
    }

    private void loadAppointments(String keyword) {
        tableModel.setRowCount(0);
        List<Appointment> list = keyword.trim().isEmpty()
                ? appointmentRepo.getAllAppointments()
                : appointmentRepo.searchAppointments(keyword);

        for (Appointment a : list) {
            tableModel.addRow(new Object[]{
                    a.getId(), a.getClientName(), a.getClientPhone(),
                    a.getBarberName(), a.getServiceName(), a.getAppointmentDate(), a.getStatus()
            });
        }
    }

    private void updateSelectedStatus() {
        int row = appointmentsTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Изберете ред от таблицата!", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        String newStatus = (String) statusBox.getSelectedItem();
        appointmentRepo.updateAppointmentStatus(id, newStatus);
        loadAppointments(searchField.getText());
        JOptionPane.showMessageDialog(this, "Статусът е обновен!");
    }

    private void deleteSelectedAppointment() {
        int row = appointmentsTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Изберете резервация за изтриване!", "Внимание", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int id = (int) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Сигурни ли сте, че искате да изтриете този час?", "Потвърждение", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            appointmentRepo.deleteAppointment(id);
            loadAppointments(searchField.getText());
        }
    }

    private void openAddServiceDialog() {
        JTextField sName = new JTextField();
        JTextField sPrice = new JTextField();
        JTextField sDuration = new JTextField();

        Object[] fields = {
                "Име на услугата:", sName,
                "Цена (лв.):", sPrice,
                "Времетраене (мин.):", sDuration
        };

        int result = JOptionPane.showConfirmDialog(this, fields, "Добавяне на нова услуга", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = sName.getText().trim();
                double price = Double.parseDouble(sPrice.getText().trim());
                int duration = Integer.parseInt(sDuration.getText().trim());
                serviceRepo.addService(new Service(name, price, duration, "default.png"));
                JOptionPane.showMessageDialog(this, "Услугата е добавена успешно!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Моля, въведете валидни числа за цена и минути!", "Грешка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
    