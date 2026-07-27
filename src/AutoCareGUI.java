import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AutoCareGUI extends JFrame {

    private AutoCareManager manager;

    private DefaultListModel<Vehicle> vehicleListModel;
    private JList<Vehicle> vehicleList;

    private DefaultListModel<String> historyModel;

    private JTextField makeField;
    private JTextField modelField;
    private JTextField yearField;
    private JTextField mileageField;

    private JComboBox<Vehicle> vehicleComboBox;
    private JComboBox<String> serviceTypeComboBox;

    private JTextField serviceDateField;
    private JTextField serviceMileageField;
    private JTextField serviceCostField;
    private JTextArea serviceNotesArea;

    private JPanel contentPanel;
    private CardLayout cardLayout;

    private JLabel vehicleCountLabel;
    private JLabel recordCountLabel;
    private JLabel totalCostLabel;


    // Colors based on your Figma design
    private final Color BACKGROUND = new Color(9, 14, 27);
    private final Color SIDEBAR = new Color(13, 20, 36);
    private final Color CARD = new Color(20, 28, 44);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color TEXT = new Color(245, 247, 250);
    private final Color MUTED = new Color(125, 150, 190);

    public AutoCareGUI() {

        manager = new AutoCareManager();

        setTitle("AutoCare - Car Maintenance Tracker");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BACKGROUND);

        contentPanel.add(createDashboard(), "Dashboard");
        contentPanel.add(createVehiclesPage(), "Vehicles");
        contentPanel.add(createMaintenancePage(), "Maintenance");
        contentPanel.add(createHistoryPage(), "History");
        contentPanel.add(createAboutPage(), "About");

        add(contentPanel, BorderLayout.CENTER);
    }


    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.setBackground(SIDEBAR);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBorder(new EmptyBorder(25, 15, 15, 15));

        JLabel logo = new JLabel("🚗  AutoCare");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("SansSerif", Font.BOLD, 22));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Car Maintenance Tracker");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        top.add(logo);
        top.add(Box.createVerticalStrut(3));
        top.add(subtitle);
        top.add(Box.createVerticalStrut(35));

        top.add(createNavigationButton("Dashboard"));
        top.add(Box.createVerticalStrut(8));

        top.add(createNavigationButton("Vehicles"));
        top.add(Box.createVerticalStrut(8));

        top.add(createNavigationButton("Maintenance"));
        top.add(Box.createVerticalStrut(8));

        top.add(createNavigationButton("History"));
        top.add(Box.createVerticalStrut(8));

        top.add(createNavigationButton("About"));

        sidebar.add(top, BorderLayout.NORTH);

        JPanel studentPanel = new JPanel();
        studentPanel.setBackground(SIDEBAR);
        studentPanel.setLayout(new BoxLayout(studentPanel, BoxLayout.Y_AXIS));
        studentPanel.setBorder(new EmptyBorder(15, 20, 25, 20));

        JLabel student = new JLabel("Jonadlens Saintil");
        student.setForeground(TEXT);
        student.setFont(new Font("SansSerif", Font.BOLD, 13));

        JLabel course = new JLabel("Java Final Project — 2026");
        course.setForeground(MUTED);
        course.setFont(new Font("SansSerif", Font.PLAIN, 11));

        studentPanel.add(student);
        studentPanel.add(course);

        sidebar.add(studentPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    private JButton createNavigationButton(String name) {

        JButton button = new JButton(name);

        button.setMaximumSize(new Dimension(190, 45));
        button.setPreferredSize(new Dimension(190, 45));

        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setFont(new Font("SansSerif", Font.BOLD, 14));

        button.setForeground(TEXT);
        button.setBackground(SIDEBAR);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            cardLayout.show(contentPanel, name);

            if (name.equals("Dashboard")) {
                updateDashboard();
            }
        });

        return button;
    }

    private JPanel createDashboard() {

        JPanel dashboard = new JPanel();
        dashboard.setBackground(BACKGROUND);
        dashboard.setLayout(new BorderLayout());
        dashboard.setBorder(new EmptyBorder(30, 30, 30, 30));

        JPanel heading = new JPanel();
        heading.setBackground(BACKGROUND);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Dashboard");
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle =
                new JLabel("Overview of your fleet and maintenance activity");

        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitle);

        dashboard.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(BACKGROUND);
        center.setLayout(new GridLayout(2, 2, 18, 18));
        center.setBorder(new EmptyBorder(35, 0, 180, 0));

        vehicleCountLabel =
                new JLabel(String.valueOf(manager.getVehicles().size()));

        recordCountLabel =
                new JLabel(String.valueOf(manager.getRecords().size()));

        totalCostLabel =
                new JLabel(String.format("$%.2f",
                        manager.getTotalMaintenanceCost()));

        center.add(createStatCard(
                "TOTAL VEHICLES",
                vehicleCountLabel,
                "in your garage"));

        center.add(createStatCard(
                "MAINTENANCE RECORDS",
                recordCountLabel,
                "all time"));

        center.add(createStatCard(
                "TOTAL COST",
                totalCostLabel,
                "lifetime spend"));

        JLabel nextService = new JLabel("Oil Change");

        center.add(createStatCard(
                "NEXT DUE",
                nextService,
                "Toyota Camry"));

        dashboard.add(center, BorderLayout.CENTER);

        return dashboard;
    }

    private JPanel createStatCard(
            String heading,
            JLabel value,
            String description) {

        JPanel card = new JPanel();
        card.setBackground(CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(40, 50, 70)),
                        new EmptyBorder(25, 25, 25, 25)
                )
        );

        JLabel headingLabel = new JLabel(heading);
        headingLabel.setForeground(MUTED);
        headingLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 12));

        value.setForeground(TEXT);
        value.setFont(
                new Font("SansSerif", Font.BOLD, 26));

        JLabel descriptionLabel =
                new JLabel(description);

        descriptionLabel.setForeground(MUTED);
        descriptionLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 12));

        card.add(headingLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(value);
        card.add(Box.createVerticalStrut(5));
        card.add(descriptionLabel);

        return card;
    }

    private JPanel createVehiclesPage() {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BACKGROUND);
        page.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Page heading
        JPanel heading = new JPanel();
        heading.setBackground(BACKGROUND);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Vehicles");
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Manage the vehicles in your garage");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitle);

        page.add(heading, BorderLayout.NORTH);

        // Main area
        JPanel center = new JPanel(new GridLayout(1, 2, 20, 0));
        center.setBackground(BACKGROUND);
        center.setBorder(new EmptyBorder(25, 0, 0, 0));

        // Vehicle list
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBackground(CARD);
        listPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel listTitle = new JLabel("Your Vehicles");
        listTitle.setForeground(TEXT);
        listTitle.setFont(new Font("SansSerif", Font.BOLD, 18));

        vehicleListModel = new DefaultListModel<>();

        for (Vehicle vehicle : manager.getVehicles()) {
            vehicleListModel.addElement(vehicle);
        }

        vehicleList = new JList<>(vehicleListModel);
        vehicleList.setBackground(CARD);
        vehicleList.setForeground(TEXT);
        vehicleList.setFont(new Font("SansSerif", Font.PLAIN, 15));
        vehicleList.setSelectionBackground(BLUE);
        vehicleList.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(vehicleList);

        listPanel.add(listTitle, BorderLayout.NORTH);
        listPanel.add(scrollPane, BorderLayout.CENTER);

        // Add vehicle form
        JPanel formPanel = new JPanel();
        formPanel.setBackground(CARD);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel formTitle = new JLabel("Add Vehicle");
        formTitle.setForeground(TEXT);
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        formTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        makeField = createTextField();
        modelField = createTextField();
        yearField = createTextField();
        mileageField = createTextField();

        formPanel.add(formTitle);
        formPanel.add(Box.createVerticalStrut(20));

        formPanel.add(createFieldLabel("Make"));
        formPanel.add(makeField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(createFieldLabel("Model"));
        formPanel.add(modelField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(createFieldLabel("Year"));
        formPanel.add(yearField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(createFieldLabel("Mileage"));
        formPanel.add(mileageField);
        formPanel.add(Box.createVerticalStrut(20));

        JButton addButton = createActionButton("Add Vehicle");
        JButton updateButton = createActionButton("Update Mileage");
        JButton deleteButton = createActionButton("Delete Vehicle");
        JButton clearButton = createActionButton("Clear");

        addButton.addActionListener(e -> addVehicle());
        updateButton.addActionListener(e -> updateVehicleMileage());
        deleteButton.addActionListener(e -> deleteVehicle());
        clearButton.addActionListener(e -> clearVehicleFields());

        formPanel.add(addButton);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(updateButton);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(deleteButton);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(clearButton);

        vehicleList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                Vehicle selected = vehicleList.getSelectedValue();

                if (selected != null) {
                    makeField.setText(selected.getMake());
                    modelField.setText(selected.getModel());
                    yearField.setText(String.valueOf(selected.getYear()));
                    mileageField.setText(String.valueOf(selected.getMileage()));
                }
            }
        });

        center.add(listPanel);
        center.add(formPanel);

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    private JPanel createMaintenancePage() {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BACKGROUND);
        page.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Heading
        JPanel heading = new JPanel();
        heading.setBackground(BACKGROUND);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Maintenance");
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Add a maintenance record for your vehicle");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitle);

        page.add(heading, BorderLayout.NORTH);

        // Form
        JPanel formPanel = new JPanel();
        formPanel.setBackground(CARD);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        vehicleComboBox = new JComboBox<>();

        for (Vehicle vehicle : manager.getVehicles()) {
            vehicleComboBox.addItem(vehicle);
        }

        serviceTypeComboBox = new JComboBox<>(new String[]{
                "Oil Change",
                "Tire Rotation",
                "Brake Service",
                "Battery Replacement",
                "Engine Repair",
                "Other"
        });

        serviceDateField = createTextField();
        serviceMileageField = createTextField();
        serviceCostField = createTextField();

        serviceNotesArea = new JTextArea(4, 20);
        serviceNotesArea.setBackground(new Color(30, 40, 58));
        serviceNotesArea.setForeground(TEXT);
        serviceNotesArea.setCaretColor(Color.WHITE);
        serviceNotesArea.setLineWrap(true);
        serviceNotesArea.setWrapStyleWord(true);

        formPanel.add(createFieldLabel("Vehicle"));
        formPanel.add(vehicleComboBox);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createFieldLabel("Service Type"));
        formPanel.add(serviceTypeComboBox);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createFieldLabel("Date (YYYY-MM-DD)"));
        formPanel.add(serviceDateField);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createFieldLabel("Mileage"));
        formPanel.add(serviceMileageField);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createFieldLabel("Cost"));
        formPanel.add(serviceCostField);
        formPanel.add(Box.createVerticalStrut(12));

        formPanel.add(createFieldLabel("Notes"));
        formPanel.add(new JScrollPane(serviceNotesArea));
        formPanel.add(Box.createVerticalStrut(20));

        JButton saveButton = createActionButton("Save Maintenance");
        JButton clearButton = createActionButton("Clear");

        saveButton.addActionListener(e -> saveMaintenanceRecord());
        clearButton.addActionListener(e -> clearMaintenanceFields());

        formPanel.add(saveButton);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(clearButton);

        page.add(formPanel, BorderLayout.CENTER);

        return page;
    }

    private JPanel createHistoryPage() {


        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(BACKGROUND);
        page.setBorder(new EmptyBorder(30, 30, 30, 30));

        // Heading
        JPanel heading = new JPanel();
        heading.setBackground(BACKGROUND);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Maintenance History");
        title.setForeground(TEXT);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel subtitle = new JLabel("View all maintenance records");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitle);


        page.add(heading, BorderLayout.NORTH);

        // History list
        historyModel = new DefaultListModel<>();

        for (MaintenanceRecord record : manager.getRecords()) {

            String item = record.getServiceType()
                    + " | " + record.getVehicle()
                    + " | " + record.getDate()
                    + " | " + record.getMileage() + " miles"
                    + " | $" + String.format("%.2f", record.getCost());

            historyModel.addElement(item);
        }

        JList<String> historyList = new JList<>(historyModel);
        historyList.setBackground(CARD);
        historyList.setForeground(TEXT);
        historyList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        historyList.setSelectionBackground(BLUE);
        historyList.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(historyList);
        scrollPane.setBorder(new EmptyBorder(20, 0, 0, 0));

        page.add(scrollPane, BorderLayout.CENTER);

        return page;
    }

    private JPanel createComingSoonPage(String pageName) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);


        JLabel label =
                new JLabel(pageName + " page coming next...");

        label.setForeground(TEXT);
        label.setFont(
                new Font("SansSerif", Font.BOLD, 28));

        panel.add(label);

        return panel;
    }

    private JLabel createFieldLabel(String text) {

        JLabel label = new JLabel(text);
        label.setForeground(MUTED);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        field.setBackground(new Color(30, 40, 58));
        field.setForeground(TEXT);
        field.setCaretColor(Color.WHITE);
        field.setBorder(new EmptyBorder(8, 10, 8, 10));

        return field;
    }

    private JButton createActionButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);

        return button;
    }

    private JPanel createAboutPage() {

        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND);

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.setBorder(
                new EmptyBorder(50, 50, 50, 50));

        JLabel title = new JLabel("About AutoCare");

        title.setForeground(TEXT);
        title.setFont(
                new Font("SansSerif", Font.BOLD, 30));

        JLabel description = new JLabel(
                "<html><br>AutoCare is a Java application designed "
                        + "to help users manage vehicles and track "
                        + "maintenance records.<br><br>"
                        + "Created by Jonadlens Saintil"
                        + "<br>Java Final Project — 2026</html>"
        );

        description.setForeground(MUTED);
        description.setFont(
                new Font("SansSerif", Font.PLAIN, 15));

        panel.add(title);
        panel.add(description);

        return panel;
    }

    private void updateDashboard() {

        vehicleCountLabel.setText(
                String.valueOf(manager.getVehicles().size()));

        recordCountLabel.setText(
                String.valueOf(manager.getRecords().size()));

        totalCostLabel.setText(
                String.format("$%.2f",
                        manager.getTotalMaintenanceCost()));

        return;
    }


    private void addVehicle() {

        String make = makeField.getText().trim();
        String model = modelField.getText().trim();
        String yearText = yearField.getText().trim();
        String mileageText = mileageField.getText().trim();

        if (make.isEmpty() || model.isEmpty()
                || yearText.isEmpty() || mileageText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please complete all vehicle fields.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        try {
            int year = Integer.parseInt(yearText);
            int mileage = Integer.parseInt(mileageText);

            if (year < 1900 || year > 2100) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid vehicle year.");
                return;
            }

            if (mileage < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Mileage cannot be negative.");
                return;
            }

            Vehicle vehicle =
                    new Vehicle(make, model, year, mileage);

            manager.addVehicle(vehicle);
            vehicleListModel.addElement(vehicle);

            clearVehicleFields();
            updateDashboard();

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle added successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Year and mileage must be numbers.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateVehicleMileage() {

        Vehicle selected = vehicleList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle first.");
            return;
        }

        try {
            int mileage =
                    Integer.parseInt(mileageField.getText().trim());

            if (mileage < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Mileage cannot be negative.");
                return;
            }

            selected.setMileage(mileage);
            manager.saveChanges();

            vehicleList.repaint();
            clearVehicleFields();
            updateDashboard();

            JOptionPane.showMessageDialog(
                    this,
                    "Mileage updated successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid mileage.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteVehicle() {

        Vehicle selected = vehicleList.getSelectedValue();

        if (selected == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle first.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete "
                        + selected.getFullName() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {

            manager.removeVehicle(selected);
            vehicleListModel.removeElement(selected);

            clearVehicleFields();
            updateDashboard();

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle deleted successfully!");
        }
    }

    private void clearVehicleFields() {

        makeField.setText("");
        modelField.setText("");
        yearField.setText("");
        mileageField.setText("");

        vehicleList.clearSelection();
    }

    private void saveMaintenanceRecord() {

        Vehicle vehicle = (Vehicle) vehicleComboBox.getSelectedItem();
        String serviceType = (String) serviceTypeComboBox.getSelectedItem();
        String date = serviceDateField.getText().trim();
        String mileageText = serviceMileageField.getText().trim();
        String costText = serviceCostField.getText().trim();
        String notes = serviceNotesArea.getText().trim();

        if (vehicle == null || date.isEmpty()
                || mileageText.isEmpty() || costText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please complete all required fields.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int mileage = Integer.parseInt(mileageText);
            double cost = Double.parseDouble(costText);

            if (mileage < 0 || cost < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Mileage and cost cannot be negative.");
                return;
            }

            MaintenanceRecord record = new MaintenanceRecord(
                    vehicle,
                    serviceType,
                    date,
                    mileage,
                    cost,
                    notes
            );

            manager.addMaintenanceRecord(record);

            clearMaintenanceFields();
            updateDashboard();
            refreshHistory();

            JOptionPane.showMessageDialog(
                    this,
                    "Maintenance record saved successfully!");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Mileage must be a whole number and cost must be a number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearMaintenanceFields() {

        serviceDateField.setText("");
        serviceMileageField.setText("");
        serviceCostField.setText("");
        serviceNotesArea.setText("");

        if (serviceTypeComboBox.getItemCount() > 0) {
            serviceTypeComboBox.setSelectedIndex(0);
        }

        if (vehicleComboBox.getItemCount() > 0) {
            vehicleComboBox.setSelectedIndex(0);
        }
    }
    private void refreshHistory() {

        if (historyModel == null) {
            return;
        }

        historyModel.clear();

        for (MaintenanceRecord record : manager.getRecords()) {

            String item = record.getServiceType()
                    + " | " + record.getVehicle()
                    + " | " + record.getDate()
                    + " | " + record.getMileage() + " miles"
                    + " | $" + String.format("%.2f", record.getCost());

            historyModel.addElement(item);
        }
    }
}