package HotelSystem;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class HotelBookingGUI extends JFrame {

    private static final Color COL_PRIMARY = new Color(44, 80, 62);
    private static final Color COL_SECONDARY = new Color(44, 80, 62);
    private static final Color COL_ACCENT = new Color(212, 175, 55);
    private static final Color COL_BG = new Color(236, 240, 241);
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FONT_NAV = new Font("Segoe UI", Font.PLAIN, 16);
    private static final Font FONT_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);

    private JTabbedPane tabbedPane;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    private JLabel lblTotal, lblAvailable, lblOccupied, lblRevenue;
    private JComboBox<String> checkInTypeCombo, checkInRoomCombo;
    private JComboBox<String> checkOutRoomCombo;
    private JTextArea billArea;
    private JButton btnConfirmCheckout;
    private JTextArea reportArea;

    private static final HotelManagementSystem hm = new HotelManagementSystem();
    private int countG = 1;

    private DefaultTableModel statusTableModel;
    private JTable roomStatusTable;

    public HotelBookingGUI() {
        setTitle("Nonchalant - Hotel Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        hm.initializeRooms();

        getContentPane().setLayout(new BorderLayout());
        createSidebar();

        mainContentPanel = new JPanel();
        cardLayout = new CardLayout();
        mainContentPanel.setLayout(cardLayout);
        mainContentPanel.setBackground(COL_BG);
        mainContentPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        mainContentPanel.add(createDashboardPanel(), "Dashboard");
        mainContentPanel.add(createCheckInPanel(), "CheckIn");
        mainContentPanel.add(createCheckOutPanel(), "CheckOut");
        mainContentPanel.add(createStatusPanel(), "Status");
        mainContentPanel.add(createReportsPanel(), "Reports");

        add(mainContentPanel, BorderLayout.CENTER);
    }

    private void createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(COL_PRIMARY);
        sidebar.setPreferredSize(new Dimension(250, getHeight()));

        JLabel title = new JLabel("<html><center>Non<br>Chalant</center></html>", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(new EmptyBorder(30, 0, 40, 0));
        sidebar.add(title);

        addNavButton(sidebar, "Dashboard", "Dashboard");
        addNavButton(sidebar, "Check In", "CheckIn");
        addNavButton(sidebar, "Check Out", "CheckOut");
        addNavButton(sidebar, "Room Status", "Status");
        addNavButton(sidebar, "Reports", "Reports");

        getContentPane().add(sidebar, BorderLayout.WEST);
    }

    private void addNavButton(JPanel panel, String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_NAV);
        btn.setForeground(Color.WHITE);
        btn.setBackground(COL_PRIMARY);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(250, 50));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) { btn.setBackground(COL_SECONDARY); }
            public void mouseExited(MouseEvent evt) { btn.setBackground(COL_PRIMARY); }
        });

        btn.addActionListener(e -> {
            cardLayout.show(mainContentPanel, cardName);
            switch (cardName) {
                case "Dashboard" -> refreshDashboard();
                case "CheckIn" -> refreshCheckIn();
                case "CheckOut" -> refreshCheckOut();
                case "Status" -> refreshStatusTable();
            }
        });

        panel.add(btn);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
    }

    // ---------------- Dashboard ----------------
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COL_BG);

        JLabel header = new JLabel("Dashboard Overview");
        header.setFont(FONT_HEADER);
        header.setForeground(COL_PRIMARY);
        header.setBorder(new EmptyBorder(0, 0, 30, 0));
        panel.add(header, BorderLayout.NORTH);

        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 20, 0));
        statsGrid.setBackground(COL_BG);
        statsGrid.setPreferredSize(new Dimension(800, 150));

        lblTotal = createStatCard(statsGrid, "TOTAL ROOMS", new Color(52, 152, 219));
        lblAvailable = createStatCard(statsGrid, "AVAILABLE", new Color(39, 174, 96));
        lblOccupied = createStatCard(statsGrid, "OCCUPIED", new Color(231, 76, 60));
        lblRevenue = createStatCard(statsGrid, "REVENUE", new Color(243, 156, 18));

        panel.add(statsGrid, BorderLayout.CENTER);
        return panel;
    }

    private JLabel createStatCard(JPanel parent, String title, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createMatteBorder(0, 0, 5, 0, color));
        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblTitle.setForeground(Color.GRAY);
        lblTitle.setBorder(new EmptyBorder(15, 15, 5, 15));
        JLabel lblValue = new JLabel("0");
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblValue.setForeground(COL_PRIMARY);
        lblValue.setBorder(new EmptyBorder(0, 15, 15, 15));
        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        parent.add(card);
        return lblValue;
    }

    private void refreshDashboard() {
        long total = hm.getTotalRoomCount();
        long occupied = hm.getOccupiedRoomCount();
        long available = hm.getAvailableRoomCount();
        lblTotal.setText(String.valueOf(total));
        lblAvailable.setText(String.valueOf(available));
        lblOccupied.setText(String.valueOf(occupied));
        // Update revenue label
        lblRevenue.setText("LE " + (int) hm.getBillingRecords().stream()
                .filter(Billing::isPaid)
                .mapToDouble(Billing::getTotalAmount)
                .sum());
    }


    // ---------------- Check-In ----------------
    private JPanel createCheckInPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COL_BG);

        JLabel header = new JLabel("Guest Check In");
        header.setFont(FONT_HEADER);
        header.setForeground(COL_PRIMARY);
        panel.add(header, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtName = new JTextField(20);
        JTextField txtPhone = new JTextField(20);
        JTextField txtAddress = new JTextField(20);
        JTextField txtCheckIn = new JTextField(10);
        JTextField txtCheckOut = new JTextField(10);
        checkInTypeCombo = new JComboBox<>(new String[]{"Single", "Double", "Suite", "Family"});
        checkInRoomCombo = new JComboBox<>();

        addFormRow(formPanel, gbc, 0, "Guest Name:", txtName);
        addFormRow(formPanel, gbc, 1, "Contact Info:", txtPhone);
        addFormRow(formPanel, gbc, 2, "Address:", txtAddress);
        addFormRow(formPanel, gbc, 3, "Check-In (yyyy-MM-dd):", txtCheckIn);
        addFormRow(formPanel, gbc, 4, "Check-Out (yyyy-MM-dd):", txtCheckOut);
        addFormRow(formPanel, gbc, 5, "Room Type:", checkInTypeCombo);
        addFormRow(formPanel, gbc, 6, "Assign Room:", checkInRoomCombo);

        JButton btnSubmit = new JButton("CONFIRM CHECK IN");
        styleButton(btnSubmit);
        gbc.gridx = 1; gbc.gridy = 7; gbc.anchor = GridBagConstraints.EAST;
        formPanel.add(btnSubmit, gbc);

        checkInTypeCombo.addActionListener(e -> updateCheckInRooms());

        btnSubmit.addActionListener(e -> {
            String name = txtName.getText().trim();
            String phone = txtPhone.getText().trim();
            String address = txtAddress.getText().trim();
            String roomNum = (String) checkInRoomCombo.getSelectedItem();
            String checkInStr = txtCheckIn.getText().trim();
            String checkOutStr = txtCheckOut.getText().trim();

            if (name.isEmpty() || phone.isEmpty() || roomNum == null || checkInStr.isEmpty() || checkOutStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate checkInDate, checkOutDate;
            try {
                checkInDate = LocalDate.parse(checkInStr);
                checkOutDate = LocalDate.parse(checkOutStr);
                if (checkOutDate.isBefore(checkInDate)) {
                    JOptionPane.showMessageDialog(this, "Check-Out date cannot be before Check-In date.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format. Use yyyy-MM-dd.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String guestId = "GT" + countG++;
            hm.addGuest(guestId, name, "", phone, address);
            hm.makeReservation(guestId, roomNum, checkInDate, checkOutDate);

            JOptionPane.showMessageDialog(this, "Check-In Successful!\nGuest ID: " + guestId);

            txtName.setText(""); txtPhone.setText(""); txtAddress.setText("");
            txtCheckIn.setText(""); txtCheckOut.setText("");
            updateCheckInRooms();
            refreshStatusTable();
        });

        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        centerWrapper.setBackground(COL_BG);
        centerWrapper.add(formPanel);
        panel.add(centerWrapper, BorderLayout.CENTER);
        return panel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent comp) {
        gbc.gridx = 0; gbc.gridy = row;
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_NORMAL);
        panel.add(lbl, gbc);
        gbc.gridx = 1;
        comp.setFont(FONT_NORMAL);
        comp.setPreferredSize(new Dimension(250, 30));
        panel.add(comp, gbc);
    }

    private void updateCheckInRooms() {
        checkInRoomCombo.removeAllItems();
        String selectedType = (String) checkInTypeCombo.getSelectedItem();
        for (Room r : hm.getRoomList()) {
            if (r.getRoomType().name().equalsIgnoreCase(selectedType) && r.isAvailable()) {
                checkInRoomCombo.addItem(r.getRoomID());
            }
        }
    }

    private void refreshCheckIn() { updateCheckInRooms(); }

    // ---------------- Check-Out ----------------
    private JPanel createCheckOutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COL_BG);

        JLabel header = new JLabel("Guest Check Out");
        header.setFont(FONT_HEADER);
        header.setForeground(COL_PRIMARY);
        panel.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setBackground(COL_BG);
        content.setBorder(new EmptyBorder(20, 0, 0, 0));

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(10, 10, 10, 10));

        checkOutRoomCombo = new JComboBox<>();
        checkOutRoomCombo.setPreferredSize(new Dimension(220, 30));

        JButton btnGenerateBill = new JButton("Generate Bill");
        styleButton(btnGenerateBill);
        btnGenerateBill.setBackground(COL_SECONDARY);

        topBar.add(new JLabel("Select Occupied Room: "));
        topBar.add(checkOutRoomCombo);
        topBar.add(btnGenerateBill);

        billArea = new JTextArea();
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        billArea.setEditable(false);
        billArea.setBorder(new EmptyBorder(20, 20, 20, 20));

        btnConfirmCheckout = new JButton("CONFIRM PAYMENT");
        styleButton(btnConfirmCheckout);
        btnConfirmCheckout.setEnabled(false);

        // ---------- Generate Bill ----------
        btnGenerateBill.addActionListener(e -> {
            String roomNum = (String) checkOutRoomCombo.getSelectedItem();
            if (roomNum == null) {
                JOptionPane.showMessageDialog(this, "No room selected.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            Reservation res = hm.getReservationList().stream()
                    .filter(r -> r.getRoomID().equals(roomNum) && r.Active())
                    .findFirst().orElse(null);

            if (res == null) {
                JOptionPane.showMessageDialog(this, "No active reservation found for room " + roomNum, "No Reservation", JOptionPane.WARNING_MESSAGE);
                billArea.setText("");
                btnConfirmCheckout.setEnabled(false);
                return;
            }

            Room room = hm.findRoomByNumber(roomNum);
            if (res.getTotalAmount() == 0 && room != null) {
                res.calcTotAmount(room.getPricePerNight());
            }

            Guest guest = hm.findGuestById(res.getGuestID());
            String guestName = (guest != null) ? guest.getName() : "Unknown";

            String billText = "--------------------------------------------\n" +
                    "            NONCHALANT HOTEL\n" +
                    "                 Guest Invoice\n" +
                    "--------------------------------------------\n" +
                    " Room:        " + roomNum + "\n" +
                    " Guest:       " + guestName + "\n" +
                    " Guest ID:    " + res.getGuestID() + "\n" +
                    " Check-In:    " + res.getCheckInDate() + "\n" +
                    " Check-Out:   " + LocalDate.now() + "\n" +
                    " Status:      " + res.getStatus() + "\n" +
                    "--------------------------------------------\n" +
                    " TOTAL:       LE " + res.getTotalAmount() + "\n" +
                    "--------------------------------------------\n";

            billArea.setText(billText);
            btnConfirmCheckout.setEnabled(true);
        });

        btnConfirmCheckout.addActionListener(e -> {
            String rNum = (String) checkOutRoomCombo.getSelectedItem();
            if (rNum == null) return;

            // Find the active reservation
            Reservation res = hm.getReservationList().stream()
                    .filter(r -> r.getRoomID().equals(rNum) && r.Active())
                    .findFirst()
                    .orElse(null);

            if (res == null) {
                JOptionPane.showMessageDialog(this, "No active reservation to check out.", "Error", JOptionPane.ERROR_MESSAGE);
                btnConfirmCheckout.setEnabled(false);
                return;
            }

            Room room = hm.findRoomByNumber(rNum);
            if (room != null && res.getTotalAmount() == 0) {
                res.calcTotAmount(room.getPricePerNight());
            }

            LocalDate checkoutDate = LocalDate.now();
            if (checkoutDate.isBefore(res.getCheckInDate())) {
                checkoutDate = res.getCheckInDate();
            }
            res.setCheckOutDate(checkoutDate);

            hm.processPayment(res.getGuestID());

            res.setStatus("Checked-out");

            if (room != null) room.setAvailable(true);

            updateRevenue();


            JOptionPane.showMessageDialog(this, "Payment Processed & Room Released");

            billArea.setText("");
            btnConfirmCheckout.setEnabled(false);
            refreshCheckOut();
            refreshStatusTable();
        });


        content.add(topBar, BorderLayout.NORTH);
        content.add(new JScrollPane(billArea), BorderLayout.CENTER);

        JPanel bottomBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomBtn.setBackground(COL_BG);
        bottomBtn.add(btnConfirmCheckout);
        content.add(bottomBtn, BorderLayout.SOUTH);

        panel.add(content, BorderLayout.CENTER);

        return panel;
    }
    private void updateRevenue() {
        double totalRevenue = hm.getBillingRecords().stream()
                .filter(Billing::isPaid) // or b -> b.getPaymentStatus().equals("Paid")
                .mapToDouble(Billing::getTotalAmount)
                .sum();
        lblRevenue.setText("LE " + (int) totalRevenue);
    }


    private void refreshCheckOut() {
        checkOutRoomCombo.removeAllItems();
        for (Room r : hm.getRoomList()) {
            if (!r.isAvailable()) { // Only occupied rooms
                checkOutRoomCombo.addItem(r.getRoomID());
            }
        }
        billArea.setText("");
        btnConfirmCheckout.setEnabled(false);
    }


    // ---------------- Room Status ----------------
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COL_BG);

        JLabel header = new JLabel("Live Room Status");
        header.setFont(FONT_HEADER);
        header.setForeground(COL_PRIMARY);
        header.setBorder(new EmptyBorder(0, 0, 20, 0));
        panel.add(header, BorderLayout.NORTH);

        String[] cols = {"Room Number", "Type", "Status", "Price", "Guest ID"};
        statusTableModel = new DefaultTableModel(cols, 0);
        roomStatusTable = new JTable(statusTableModel);
        roomStatusTable.setRowHeight(30);
        roomStatusTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        roomStatusTable.setFont(FONT_NORMAL);

        roomStatusTable.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                String status = (String) value;
                if ("Available".equals(status)) c.setForeground(new Color(39, 174, 96));
                else c.setForeground(new Color(231, 76, 60));
                return c;
            }
        });

        panel.add(new JScrollPane(roomStatusTable), BorderLayout.CENTER);
        refreshStatusTable();
        return panel;
    }

    private void refreshStatusTable() {
        if (statusTableModel == null) return;
        statusTableModel.setRowCount(0);
        for (Room room : hm.getRoomList()) {
            String status = room.isAvailable() ? "Available" : "Occupied";
            String guestId = "-";
            if (!room.isAvailable()) {
                Reservation res = hm.getReservationList().stream()
                        .filter(r -> r.getRoomID().equals(room.getRoomID()) && r.getStatus().equals("Active"))
                        .findFirst().orElse(null);
                if (res != null) guestId = res.getGuestID();
                else guestId = "N/A";
            }
            statusTableModel.addRow(new Object[]{
                    room.getRoomID(),
                    room.getRoomType(),
                    status,
                    "LE" + room.getPricePerNight(),
                    guestId
            });
        }
    }

    // ---------------- Reports ----------------
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COL_BG);

        JLabel header = new JLabel("System Reports");
        header.setFont(FONT_HEADER);
        header.setForeground(COL_PRIMARY);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(COL_BG);

        JButton btnResReport = new JButton("Reservation Report (Sorted)");
        styleButton(btnResReport);
        JButton btnOccReport = new JButton("Occupancy Report");
        styleButton(btnOccReport);

        buttonPanel.add(btnResReport);
        buttonPanel.add(btnOccReport);

        reportArea = new JTextArea();
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        reportArea.setEditable(false);
        reportArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        btnResReport.addActionListener(e -> {
            List<Reservation> reservations = hm.getReservationList();
            StringBuilder reportText = new StringBuilder("===== Reservation Report =====\n\n");
            reservations.stream()
                    .sorted((r1, r2) -> r1.getReservationID().compareTo(r2.getReservationID()))
                    .forEach(r -> reportText.append("Reservation ID: ").append(r.getReservationID())
                            .append(", Guest ID: ").append(r.getGuestID())
                            .append(", Room: ").append(r.getRoomID())
                            .append(", Check-In: ").append(r.getCheckInDate())
                            .append(", Check-Out: ").append(r.getCheckOutDate())
                            .append(", Status: ").append(r.getStatus())
                            .append("\n"));
            reportArea.setText(reportText.toString());
        });

        btnOccReport.addActionListener(e -> {
            StringBuilder occupancyText = new StringBuilder("===== Occupancy Report =====\n\n");
            for (Room r : hm.getRoomList()) {
                occupancyText.append("Room: ").append(r.getRoomID())
                        .append(", Type: ").append(r.getRoomType())
                        .append(", Status: ").append(r.isAvailable() ? "Available" : "Occupied")
                        .append("\n");
            }
            reportArea.setText(occupancyText.toString());
        });

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(COL_BG);
        wrapper.add(header, BorderLayout.NORTH);
        wrapper.add(panel, BorderLayout.CENTER);
        return wrapper;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(COL_ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HotelBookingGUI gui = new HotelBookingGUI();
            gui.setVisible(true);
        });
    }
}
