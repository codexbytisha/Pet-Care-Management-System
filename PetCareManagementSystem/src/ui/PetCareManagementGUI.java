package ui;

import java.awt.*;
import java.awt.geom.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import model.Appointment;
import model.Owner;
import model.Pet;
import model.Vaccination;
import service.AppointmentService;
import service.OwnerService;
import service.PetService;
import service.VaccinationService;

/**
 * Main Graphical User Interface for the Pet Care Management System.
 * Features a modern Navy Blue, White, Soft Light Blue, Light Gray, and Green color scheme,
 * a left navigation sidebar, summary dashboard, and CRUD management modules.
 */
public class PetCareManagementGUI extends JFrame {

    // --- Color Palette ---
    private static final Color NAVY_DARK = new Color(15, 41, 66);
    private static final Color NAVY_SIDEBAR = new Color(22, 50, 79);
    private static final Color NAVY_ACTIVE = new Color(30, 64, 175);
    private static final Color NAVY_HOVER = new Color(36, 75, 117);
    private static final Color SOFT_LIGHT_BLUE = new Color(235, 244, 255);
    private static final Color ACCENT_BLUE = new Color(59, 130, 246);
    private static final Color ACCENT_GREEN = new Color(31, 138, 91);
    private static final Color SOFT_GREEN = new Color(230, 244, 234);
    private static final Color LIGHT_GRAY_BG = new Color(244, 246, 249);
    private static final Color BORDER_GRAY = new Color(217, 226, 236);
    private static final Color TEXT_DARK = new Color(30, 41, 59);
    private static final Color TEXT_MUTED = new Color(100, 116, 139);
    private static final Color DANGER_RED = new Color(185, 28, 28);
    private static final Color SLATE_BTN = new Color(51, 78, 104);
    private static final Color NEUTRAL_BTN = new Color(98, 125, 152);

    // --- Fonts ---
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 21);
    private static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_CARD_TITLE = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_CARD_COUNT = new Font("Segoe UI", Font.BOLD, 30);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_NAV = new Font("Segoe UI", Font.BOLD, 13);

    // --- Validation Patterns ---
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[0-9\\-\\s]{7,15}$");
    private static final Pattern TIME_PATTERN =
            Pattern.compile("^((([01]?[0-9]|2[0-3]):[0-5][0-9])|((1[0-2]|0?[1-9]):[0-5][0-9]\\s?(?i)(AM|PM)))$");

    // --- Card Names ---
    public static final String CARD_DASHBOARD = "Dashboard";
    public static final String CARD_OWNERS = "Owner Management";
    public static final String CARD_PETS = "Pet Management";
    public static final String CARD_APPOINTMENTS = "Appointment Management";
    public static final String CARD_VACCINATIONS = "Vaccination Management";

    // --- Services ---
    private final OwnerService ownerService;
    private final PetService petService;
    private final AppointmentService appointmentService;
    private final VaccinationService vaccinationService;

    // --- Navigation & Layout ---
    private final CardLayout cardLayout;
    private final JPanel contentPanel;
    private JLabel lblActivePage;
    private JButton btnNavDashboard;
    private JButton btnNavOwners;
    private JButton btnNavPets;
    private JButton btnNavAppointments;
    private JButton btnNavVaccinations;
    private JButton btnNavExit;

    // --- Dashboard Components ---
    private JLabel lblTotalOwners;
    private JLabel lblTotalPets;
    private JLabel lblTotalAppointments;
    private JLabel lblTotalVaccinations;
    private DefaultTableModel dashAppointmentModel;
    private DefaultTableModel dashVaccinationModel;

    // --- Owner Management Components ---
    private JTextField txtOwnerId;
    private JTextField txtOwnerName;
    private JTextField txtOwnerPhone;
    private JTextField txtOwnerEmail;
    private JTextField txtOwnerAddress;
    private DefaultTableModel ownerTableModel;
    private JTable ownerTable;

    // --- Pet Management Components ---
    private JTextField txtPetId;
    private JTextField txtPetName;
    private JTextField txtPetSpecies;
    private JTextField txtPetBreed;
    private JTextField txtPetAge;
    private JComboBox<String> cmbPetGender;
    private JTextField txtPetOwnerId;
    private DefaultTableModel petTableModel;
    private JTable petTable;

    // --- Appointment Management Components ---
    private JTextField txtAppId;
    private JTextField txtAppPetId;
    private JTextField txtAppOwnerId;
    private JTextField txtAppDoctor;
    private JTextField txtAppDate;
    private JTextField txtAppTime;
    private JTextField txtAppReason;
    private JComboBox<String> cmbAppStatus;
    private DefaultTableModel appointmentTableModel;
    private JTable appointmentTable;

    // --- Vaccination Management Components ---
    private JTextField txtVacId;
    private JTextField txtVacPetId;
    private JTextField txtVacName;
    private JTextField txtVacDate;
    private JTextField txtVacNextDate;
    private DefaultTableModel vaccinationTableModel;
    private JTable vaccinationTable;

    /**
     * Initializes the services, builds all Swing panels, connects event listeners,
     * and displays the main application window.
     */
    public PetCareManagementGUI() {
        ownerService = new OwnerService();
        petService = new PetService(ownerService);
        appointmentService = new AppointmentService(petService, ownerService);
        vaccinationService = new VaccinationService(petService);

        setTitle("Pet Care Management System");
        setSize(1280, 760);
        setMinimumSize(new Dimension(1060, 660));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout());
        rootPanel.setBackground(LIGHT_GRAY_BG);

        rootPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        rootPanel.add(createSidebarPanel(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(LIGHT_GRAY_BG);
        contentPanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        contentPanel.add(createDashboardPanel(), CARD_DASHBOARD);
        contentPanel.add(createOwnerPanel(), CARD_OWNERS);
        contentPanel.add(createPetPanel(), CARD_PETS);
        contentPanel.add(createAppointmentPanel(), CARD_APPOINTMENTS);
        contentPanel.add(createVaccinationPanel(), CARD_VACCINATIONS);

        rootPanel.add(contentPanel, BorderLayout.CENTER);
        add(rootPanel);

        showSection(CARD_DASHBOARD);
        refreshAllData();
        setVisible(true);
    }

    /**
     * Switches the visible center panel and updates the active sidebar button highlight.
     *
     * @param sectionName One of the CARD_* constants
     */
    public void showSection(String sectionName) {
        cardLayout.show(contentPanel, sectionName);
        lblActivePage.setText(sectionName);

        JButton[] navButtons = {
            btnNavDashboard, btnNavOwners, btnNavPets, btnNavAppointments, btnNavVaccinations
        };
        String[] names = {
            CARD_DASHBOARD, CARD_OWNERS, CARD_PETS, CARD_APPOINTMENTS, CARD_VACCINATIONS
        };

        for (int i = 0; i < navButtons.length; i++) {
            boolean active = names[i].equals(sectionName);
            styleNavButton(navButtons[i], active);
        }
    }

    public OwnerService getOwnerService() {
        return ownerService;
    }

    public PetService getPetService() {
        return petService;
    }

    public AppointmentService getAppointmentService() {
        return appointmentService;
    }

    public VaccinationService getVaccinationService() {
        return vaccinationService;
    }

    // =========================================================================
    // HEADER & SIDEBAR
    // =========================================================================

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY_DARK);
        header.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 2, 0, new Color(30, 64, 175)),
                new EmptyBorder(14, 22, 14, 22)
        ));

        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        brandPanel.setOpaque(false);

        JLabel iconLabel = new JLabel(new VectorIcon(VectorIcon.PAW, 28, ACCENT_GREEN));
        brandPanel.add(iconLabel);

        JPanel titleStack = new JPanel();
        titleStack.setOpaque(false);
        titleStack.setLayout(new BoxLayout(titleStack, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("PET CARE MANAGEMENT SYSTEM");
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubtitle = new JLabel("Veterinary Clinic, Pet Registry & Vaccination Administration  ");
        lblSubtitle.setFont(FONT_SUBTITLE);
        lblSubtitle.setForeground(new Color(191, 219, 254));

        titleStack.add(lblTitle);
        titleStack.add(lblSubtitle);
        brandPanel.add(titleStack);

        JPanel rightBadge = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 6));
        rightBadge.setOpaque(false);
        lblActivePage = new JLabel(CARD_DASHBOARD);
        lblActivePage.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblActivePage.setForeground(Color.WHITE);
        lblActivePage.setOpaque(true);
        lblActivePage.setBackground(new Color(30, 64, 175));
        lblActivePage.setBorder(new EmptyBorder(6, 14, 6, 14));
        rightBadge.add(lblActivePage);

        header.add(brandPanel, BorderLayout.WEST);
        header.add(rightBadge, BorderLayout.EAST);
        return header;
    }

    private JPanel createSidebarPanel() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(NAVY_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(265, 0));
        sidebar.setBorder(new EmptyBorder(16, 12, 16, 12));

        JPanel topNav = new JPanel();
        topNav.setOpaque(false);
        topNav.setLayout(new BoxLayout(topNav, BoxLayout.Y_AXIS));

        JLabel menuHeading = new JLabel("NAVIGATION MENU");
        menuHeading.setFont(new Font("Segoe UI", Font.BOLD, 11));
        menuHeading.setForeground(new Color(148, 163, 184));
        menuHeading.setBorder(new EmptyBorder(4, 10, 12, 10));
        menuHeading.setAlignmentX(Component.LEFT_ALIGNMENT);
        topNav.add(menuHeading);

        btnNavDashboard = createNavButton(CARD_DASHBOARD, VectorIcon.DASHBOARD);
        btnNavOwners = createNavButton(CARD_OWNERS, VectorIcon.OWNER);
        btnNavPets = createNavButton(CARD_PETS, VectorIcon.PAW);
        btnNavAppointments = createNavButton(CARD_APPOINTMENTS, VectorIcon.CALENDAR);
        btnNavVaccinations = createNavButton(CARD_VACCINATIONS, VectorIcon.SHIELD);

        topNav.add(btnNavDashboard);
        topNav.add(Box.createVerticalStrut(6));
        topNav.add(btnNavOwners);
        topNav.add(Box.createVerticalStrut(6));
        topNav.add(btnNavPets);
        topNav.add(Box.createVerticalStrut(6));
        topNav.add(btnNavAppointments);
        topNav.add(Box.createVerticalStrut(6));
        topNav.add(btnNavVaccinations);

        btnNavDashboard.addActionListener(e -> showSection(CARD_DASHBOARD));
        btnNavOwners.addActionListener(e -> showSection(CARD_OWNERS));
        btnNavPets.addActionListener(e -> showSection(CARD_PETS));
        btnNavAppointments.addActionListener(e -> showSection(CARD_APPOINTMENTS));
        btnNavVaccinations.addActionListener(e -> showSection(CARD_VACCINATIONS));

        JPanel bottomNav = new JPanel(new BorderLayout(0, 10));
        bottomNav.setOpaque(false);

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(51, 78, 104));
        bottomNav.add(sep, BorderLayout.NORTH);

        btnNavExit = createNavButton("Exit", VectorIcon.EXIT);
        btnNavExit.setBackground(new Color(127, 29, 29));
        btnNavExit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit the Pet Care Management System?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                System.exit(0);
            }
        });
        bottomNav.add(btnNavExit, BorderLayout.CENTER);

        sidebar.add(topNav, BorderLayout.NORTH);
        sidebar.add(bottomNav, BorderLayout.SOUTH);
        return sidebar;
    }

    private JButton createNavButton(String text, int iconType) {
        JButton btn = new JButton(text, new VectorIcon(iconType, 18, Color.WHITE));
        btn.setUI(new BasicButtonUI());
        btn.setFont(FONT_NAV);
        btn.setForeground(Color.WHITE);
        btn.setBackground(NAVY_SIDEBAR);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(12);
        btn.setFocusPainted(false);
        btn.setBorderPainted(true);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btn.setPreferredSize(new Dimension(235, 44));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBorder(new EmptyBorder(10, 14, 10, 12));
        return btn;
    }

    private void styleNavButton(JButton btn, boolean active) {
        if (active) {
            btn.setBackground(NAVY_ACTIVE);
            btn.setBorder(new CompoundBorder(
                    new MatteBorder(0, 4, 0, 0, ACCENT_GREEN),
                    new EmptyBorder(10, 10, 10, 12)
            ));
        } else {
            btn.setBackground(NAVY_SIDEBAR);
            btn.setBorder(new EmptyBorder(10, 14, 10, 12));
        }
    }

    // =========================================================================
    // DASHBOARD PANEL
    // =========================================================================

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setBackground(LIGHT_GRAY_BG);

        // Top Welcome Banner
        JPanel welcomeCard = new JPanel(new BorderLayout(16, 8));
        welcomeCard.setBackground(Color.WHITE);
        welcomeCard.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(16, 20, 16, 20)
        ));

        JPanel welcomeText = new JPanel();
        welcomeText.setOpaque(false);
        welcomeText.setLayout(new BoxLayout(welcomeText, BoxLayout.Y_AXIS));

        JLabel lblWelcome = new JLabel("Welcome to Pet Care Management Dashboard");
        lblWelcome.setFont(FONT_SECTION);
        lblWelcome.setForeground(NAVY_DARK);

        JLabel lblDesc = new JLabel("Manage owners, pets, veterinary appointments, and vaccination schedules.");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblDesc.setForeground(TEXT_MUTED);

        welcomeText.add(lblWelcome);
        welcomeText.add(Box.createVerticalStrut(4));
        welcomeText.add(lblDesc);

        JPanel quickBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));
        quickBtns.setOpaque(false);
        JButton qOwner = createActionButton("+ Owner", ACCENT_GREEN);
        JButton qPet = createActionButton("+ Pet", NAVY_ACTIVE);
        JButton qApp = createActionButton("+ Appointment", SLATE_BTN);
        JButton qVac = createActionButton("+ Vaccination", ACCENT_GREEN);

        qOwner.addActionListener(e -> showSection(CARD_OWNERS));
        qPet.addActionListener(e -> showSection(CARD_PETS));
        qApp.addActionListener(e -> showSection(CARD_APPOINTMENTS));
        qVac.addActionListener(e -> showSection(CARD_VACCINATIONS));

        quickBtns.add(qOwner);
        quickBtns.add(qPet);
        quickBtns.add(qApp);
        quickBtns.add(qVac);

        welcomeCard.add(welcomeText, BorderLayout.CENTER);
        welcomeCard.add(quickBtns, BorderLayout.EAST);

        // Summary Cards Row
        JPanel cardsGrid = new JPanel(new GridLayout(1, 4, 16, 16));
        cardsGrid.setOpaque(false);

        lblTotalOwners = new JLabel("0");
        lblTotalPets = new JLabel("0");
        lblTotalAppointments = new JLabel("0");
        lblTotalVaccinations = new JLabel("0");

        cardsGrid.add(createSummaryCard("Total Owners", lblTotalOwners, "Active pet owners",
                NAVY_ACTIVE, SOFT_LIGHT_BLUE, VectorIcon.OWNER));
        cardsGrid.add(createSummaryCard("Total Pets", lblTotalPets, "Active pets in clinic",
                ACCENT_BLUE, SOFT_LIGHT_BLUE, VectorIcon.PAW));
        cardsGrid.add(createSummaryCard("Total Appointments", lblTotalAppointments, "Scheduled vet visits",
                SLATE_BTN, SOFT_LIGHT_BLUE, VectorIcon.CALENDAR));
        cardsGrid.add(createSummaryCard("Total Vaccination Records", lblTotalVaccinations, "Immunization entries",
                ACCENT_GREEN, SOFT_GREEN, VectorIcon.SHIELD));

        JPanel topSection = new JPanel(new BorderLayout(0, 16));
        topSection.setOpaque(false);
        topSection.add(welcomeCard, BorderLayout.NORTH);
        topSection.add(cardsGrid, BorderLayout.CENTER);

        // Live Overview Tables
        JPanel tablesRow = new JPanel(new GridLayout(1, 2, 16, 16));
        tablesRow.setOpaque(false);

        dashAppointmentModel = createNonEditableModel(new String[]{
            "Appt ID", "Pet ID", "Doctor", "Date", "Status"
        });
        JTable dashAppTable = createStyledTable(dashAppointmentModel);
        JPanel appOverview = createCardWrapper("Recent Veterinary Appointments", new JScrollPane(dashAppTable));

        dashVaccinationModel = createNonEditableModel(new String[]{
            "Vaccine ID", "Pet ID", "Vaccine Name", "Given Date", "Next Due"
        });
        JTable dashVacTable = createStyledTable(dashVaccinationModel);
        JPanel vacOverview = createCardWrapper("Recent Vaccination Records", new JScrollPane(dashVacTable));

        tablesRow.add(appOverview);
        tablesRow.add(vacOverview);

        panel.add(topSection, BorderLayout.NORTH);
        panel.add(tablesRow, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createSummaryCard(String title, JLabel countLabel, String subtitle,
                                     Color accent, Color badgeBg, int iconType) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new CompoundBorder(new LineBorder(BORDER_GRAY, 1), new MatteBorder(4, 0, 0, 0, accent)),
                new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(FONT_CARD_TITLE);
        lblTitle.setForeground(TEXT_MUTED);

        JPanel leftText = new JPanel(new BorderLayout(0, 4));
        leftText.setOpaque(false);

        countLabel.setFont(FONT_CARD_COUNT);
        countLabel.setForeground(NAVY_DARK);

        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSub.setForeground(TEXT_MUTED);

        leftText.add(countLabel, BorderLayout.CENTER);
        leftText.add(lblSub, BorderLayout.SOUTH);

        JPanel iconBadge = new JPanel(new GridBagLayout());
        iconBadge.setBackground(badgeBg);
        iconBadge.setPreferredSize(new Dimension(44, 44));
        iconBadge.setBorder(new LineBorder(accent, 1));
        iconBadge.add(new JLabel(new VectorIcon(iconType, 22, accent)));

        JPanel iconWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        iconWrap.setOpaque(false);
        iconWrap.add(iconBadge);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(leftText, BorderLayout.CENTER);
        card.add(iconWrap, BorderLayout.EAST);
        return card;
    }

    // =========================================================================
    // MODULE 1: OWNER MANAGEMENT
    // =========================================================================

    private JPanel createOwnerPanel() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(LIGHT_GRAY_BG);

        panel.add(createSectionBanner("Owner Management",
                "Register pet owners, update contact details, search by Owner ID, or remove records."),
                BorderLayout.NORTH);

        JPanel formCard = new JPanel(new BorderLayout(0, 14));
        formCard.setBackground(Color.WHITE);
        formCard.setPreferredSize(new Dimension(370, 0));
        formCard.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(16, 16, 16, 16)
        ));

        JLabel formHeading = new JLabel("Owner Information");
        formHeading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        formHeading.setForeground(NAVY_DARK);
        formCard.add(formHeading, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridLayout(5, 2, 10, 14));
        fieldsPanel.setOpaque(false);

        txtOwnerId = createInputField();
        txtOwnerName = createInputField();
        txtOwnerPhone = createInputField();
        txtOwnerEmail = createInputField();
        txtOwnerAddress = createInputField();

        addLabeledField(fieldsPanel, "Owner ID:", txtOwnerId);
        addLabeledField(fieldsPanel, "Owner Name:", txtOwnerName);
        addLabeledField(fieldsPanel, "Phone:", txtOwnerPhone);
        addLabeledField(fieldsPanel, "Email:", txtOwnerEmail);
        addLabeledField(fieldsPanel, "Address:", txtOwnerAddress);

        JPanel formHolder = new JPanel(new BorderLayout());
        formHolder.setOpaque(false);
        formHolder.add(fieldsPanel, BorderLayout.NORTH);
        formCard.add(formHolder, BorderLayout.CENTER);

        JPanel btnGrid = new JPanel(new GridLayout(2, 3, 8, 8));
        btnGrid.setOpaque(false);
        JButton btnAddOwner = createActionButton("Add Owner", ACCENT_GREEN);
        JButton btnUpdateOwner = createActionButton("Update", NAVY_ACTIVE);
        JButton btnDeleteOwner = createActionButton("Delete", DANGER_RED);
        JButton btnSearchOwner = createActionButton("Search", SLATE_BTN);
        JButton btnClearOwner = createActionButton("Clear", NEUTRAL_BTN);

        btnGrid.add(btnAddOwner);
        btnGrid.add(btnUpdateOwner);
        btnGrid.add(btnDeleteOwner);
        btnGrid.add(btnSearchOwner);
        btnGrid.add(btnClearOwner);
        btnGrid.add(new JLabel());

        formCard.add(btnGrid, BorderLayout.SOUTH);

        ownerTableModel = createNonEditableModel(new String[]{
            "Owner ID", "Owner Name", "Phone", "Email", "Address"
        });
        ownerTable = createStyledTable(ownerTableModel);
        JPanel tableCard = createCardWrapper("Registered Owners", new JScrollPane(ownerTable));

        panel.add(formCard, BorderLayout.WEST);
        panel.add(tableCard, BorderLayout.CENTER);

        btnAddOwner.addActionListener(e -> addOwner());
        btnUpdateOwner.addActionListener(e -> updateOwner());
        btnDeleteOwner.addActionListener(e -> deleteOwner());
        btnSearchOwner.addActionListener(e -> searchOwner());
        btnClearOwner.addActionListener(e -> clearOwnerFields());
        ownerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedOwner();
            }
        });

        return panel;
    }

    private void addOwner() {
        if (!validateOwnerFields()) {
            return;
        }
        String id = txtOwnerId.getText().trim();
        String name = txtOwnerName.getText().trim();
        String phone = txtOwnerPhone.getText().trim();
        String email = txtOwnerEmail.getText().trim();
        String address = txtOwnerAddress.getText().trim();

        Owner owner = new Owner(id, name, phone, email, address);
        if (ownerService.addOwner(owner)) {
            refreshAllData();
            showSuccess("Owner added successfully!");
            clearOwnerFields();
        } else {
            showError("Owner ID '" + id + "' already exists! Please use a unique Owner ID.");
        }
    }

    private void updateOwner() {
        if (!validateOwnerFields()) {
            return;
        }
        String id = txtOwnerId.getText().trim();
        String name = txtOwnerName.getText().trim();
        String phone = txtOwnerPhone.getText().trim();
        String email = txtOwnerEmail.getText().trim();
        String address = txtOwnerAddress.getText().trim();

        if (ownerService.updateOwner(id, name, phone, email, address)) {
            refreshAllData();
            showSuccess("Owner updated successfully!");
            clearOwnerFields();
        } else {
            showError("Owner ID '" + id + "' not found!");
        }
    }

    private void deleteOwner() {
        String id = txtOwnerId.getText().trim();
        if (id.isEmpty()) {
            showError("Please enter or select an Owner ID to delete.");
            return;
        }
        Owner owner = ownerService.searchOwner(id);
        if (owner == null) {
            showError("Owner ID '" + id + "' not found!");
            return;
        }

        int linkedPets = petService.getPetsByOwner(id).size();
        String message = "Are you sure you want to delete owner '" + owner.getName() + "' (" + id + ")?";
        if (linkedPets > 0) {
            message += "\nNote: " + linkedPets + " registered pet(s) currently reference this Owner ID.";
        }

        int choice = JOptionPane.showConfirmDialog(
                this, message, "Delete Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            ownerService.deleteOwner(id);
            refreshAllData();
            showSuccess("Owner deleted successfully!");
            clearOwnerFields();
        }
    }

    private void searchOwner() {
        String id = txtOwnerId.getText().trim();
        if (id.isEmpty()) {
            showError("Please enter an Owner ID to search.");
            return;
        }
        Owner owner = ownerService.searchOwner(id);
        if (owner != null) {
            txtOwnerId.setText(owner.getOwnerId());
            txtOwnerName.setText(owner.getName());
            txtOwnerPhone.setText(owner.getPhone());
            txtOwnerEmail.setText(owner.getEmail());
            txtOwnerAddress.setText(owner.getAddress());
            selectTableRowById(ownerTable, owner.getOwnerId());
            showSuccess("Owner found successfully!");
        } else {
            showError("Owner ID '" + id + "' not found!");
        }
    }

    private void clearOwnerFields() {
        txtOwnerId.setText("");
        txtOwnerName.setText("");
        txtOwnerPhone.setText("");
        txtOwnerEmail.setText("");
        txtOwnerAddress.setText("");
        ownerTable.clearSelection();
    }

    private void loadSelectedOwner() {
        int row = ownerTable.getSelectedRow();
        if (row >= 0) {
            txtOwnerId.setText(ownerTableModel.getValueAt(row, 0).toString());
            txtOwnerName.setText(ownerTableModel.getValueAt(row, 1).toString());
            txtOwnerPhone.setText(ownerTableModel.getValueAt(row, 2).toString());
            txtOwnerEmail.setText(ownerTableModel.getValueAt(row, 3).toString());
            txtOwnerAddress.setText(ownerTableModel.getValueAt(row, 4).toString());
        }
    }

    private boolean validateOwnerFields() {
        String id = txtOwnerId.getText().trim();
        String name = txtOwnerName.getText().trim();
        String phone = txtOwnerPhone.getText().trim();
        String email = txtOwnerEmail.getText().trim();
        String address = txtOwnerAddress.getText().trim();

        if (id.isEmpty() || name.isEmpty() || phone.isEmpty() || email.isEmpty() || address.isEmpty()) {
            showError("Please fill in all Owner fields.");
            return false;
        }
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            showError("Please enter a valid phone number (7 to 15 digits, optional '+' or '-').");
            return false;
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            showError("Please enter a valid email address (e.g., name@example.com).");
            return false;
        }
        return true;
    }

    // =========================================================================
    // MODULE 2: PET MANAGEMENT
    // =========================================================================

    private JPanel createPetPanel() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(LIGHT_GRAY_BG);

        panel.add(createSectionBanner("Pet Management",
                "Register pets under valid owners, update pet records, or search by Pet ID."),
                BorderLayout.NORTH);

        JPanel formCard = new JPanel(new BorderLayout(0, 14));
        formCard.setBackground(Color.WHITE);
        formCard.setPreferredSize(new Dimension(370, 0));
        formCard.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(16, 16, 16, 16)
        ));

        JLabel formHeading = new JLabel("Pet Registration Details");
        formHeading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        formHeading.setForeground(NAVY_DARK);
        formCard.add(formHeading, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridLayout(7, 2, 10, 12));
        fieldsPanel.setOpaque(false);

        txtPetId = createInputField();
        txtPetName = createInputField();
        txtPetSpecies = createInputField();
        txtPetBreed = createInputField();
        txtPetAge = createInputField();
        cmbPetGender = new JComboBox<>(new String[]{"Male", "Female"});
        cmbPetGender.setFont(FONT_INPUT);
        cmbPetGender.setBackground(Color.WHITE);
        txtPetOwnerId = createInputField();

        addLabeledField(fieldsPanel, "Pet ID:", txtPetId);
        addLabeledField(fieldsPanel, "Pet Name:", txtPetName);
        addLabeledField(fieldsPanel, "Species:", txtPetSpecies);
        addLabeledField(fieldsPanel, "Breed:", txtPetBreed);
        addLabeledField(fieldsPanel, "Age (Years):", txtPetAge);
        addLabeledField(fieldsPanel, "Gender:", cmbPetGender);
        addLabeledField(fieldsPanel, "Owner ID:", txtPetOwnerId);

        JPanel formHolder = new JPanel(new BorderLayout());
        formHolder.setOpaque(false);
        formHolder.add(fieldsPanel, BorderLayout.NORTH);
        formCard.add(formHolder, BorderLayout.CENTER);

        JPanel btnGrid = new JPanel(new GridLayout(2, 3, 8, 8));
        btnGrid.setOpaque(false);
        JButton btnAddPet = createActionButton("Add Pet", ACCENT_GREEN);
        JButton btnUpdatePet = createActionButton("Update", NAVY_ACTIVE);
        JButton btnDeletePet = createActionButton("Delete", DANGER_RED);
        JButton btnSearchPet = createActionButton("Search", SLATE_BTN);
        JButton btnClearPet = createActionButton("Clear", NEUTRAL_BTN);

        btnGrid.add(btnAddPet);
        btnGrid.add(btnUpdatePet);
        btnGrid.add(btnDeletePet);
        btnGrid.add(btnSearchPet);
        btnGrid.add(btnClearPet);
        btnGrid.add(new JLabel());

        formCard.add(btnGrid, BorderLayout.SOUTH);

        petTableModel = createNonEditableModel(new String[]{
            "Pet ID", "Pet Name", "Species", "Breed", "Age", "Gender", "Owner ID"
        });
        petTable = createStyledTable(petTableModel);
        JPanel tableCard = createCardWrapper("Registered Pets", new JScrollPane(petTable));

        panel.add(formCard, BorderLayout.WEST);
        panel.add(tableCard, BorderLayout.CENTER);

        btnAddPet.addActionListener(e -> addPet());
        btnUpdatePet.addActionListener(e -> updatePet());
        btnDeletePet.addActionListener(e -> deletePet());
        btnSearchPet.addActionListener(e -> searchPet());
        btnClearPet.addActionListener(e -> clearPetFields());
        petTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedPet();
            }
        });

        return panel;
    }

    private void addPet() {
        if (!validatePetFields()) {
            return;
        }
        String petId = txtPetId.getText().trim();
        String petName = txtPetName.getText().trim();
        String species = txtPetSpecies.getText().trim();
        String breed = txtPetBreed.getText().trim();
        int age = Integer.parseInt(txtPetAge.getText().trim());
        String gender = cmbPetGender.getSelectedItem().toString();
        String ownerId = txtPetOwnerId.getText().trim();

        if (petService.searchPet(petId) != null) {
            showError("Pet ID '" + petId + "' already exists! Please use a unique Pet ID.");
            return;
        }
        if (ownerService.searchOwner(ownerId) == null) {
            showError("Owner ID '" + ownerId + "' does not exist! Please register the owner first.");
            return;
        }

        Pet pet = new Pet(petId, petName, species, breed, age, gender, ownerId);
        if (petService.addPet(pet)) {
            refreshAllData();
            showSuccess("Pet registered successfully!");
            clearPetFields();
        } else {
            showError("Could not register pet. Verify Pet ID and Owner ID.");
        }
    }

    private void updatePet() {
        if (!validatePetFields()) {
            return;
        }
        String petId = txtPetId.getText().trim();
        String petName = txtPetName.getText().trim();
        String species = txtPetSpecies.getText().trim();
        String breed = txtPetBreed.getText().trim();
        int age = Integer.parseInt(txtPetAge.getText().trim());
        String gender = cmbPetGender.getSelectedItem().toString();
        String ownerId = txtPetOwnerId.getText().trim();

        if (petService.searchPet(petId) == null) {
            showError("Pet ID '" + petId + "' not found!");
            return;
        }
        if (ownerService.searchOwner(ownerId) == null) {
            showError("Owner ID '" + ownerId + "' does not exist!");
            return;
        }

        if (petService.updatePet(petId, petName, species, breed, age, gender, ownerId)) {
            refreshAllData();
            showSuccess("Pet details updated successfully!");
            clearPetFields();
        } else {
            showError("Failed to update pet.");
        }
    }

    private void deletePet() {
        String petId = txtPetId.getText().trim();
        if (petId.isEmpty()) {
            showError("Please enter or select a Pet ID to delete.");
            return;
        }
        Pet pet = petService.searchPet(petId);
        if (pet == null) {
            showError("Pet ID '" + petId + "' not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete pet '" + pet.getPetName() + "' (" + petId + ")?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            petService.deletePet(petId);
            refreshAllData();
            showSuccess("Pet deleted successfully!");
            clearPetFields();
        }
    }

    private void searchPet() {
        String petId = txtPetId.getText().trim();
        if (petId.isEmpty()) {
            showError("Please enter a Pet ID to search.");
            return;
        }
        Pet pet = petService.searchPet(petId);
        if (pet != null) {
            txtPetId.setText(pet.getPetId());
            txtPetName.setText(pet.getPetName());
            txtPetSpecies.setText(pet.getSpecies());
            txtPetBreed.setText(pet.getBreed());
            txtPetAge.setText(String.valueOf(pet.getAge()));
            cmbPetGender.setSelectedItem(pet.getGender());
            txtPetOwnerId.setText(pet.getOwnerId());
            selectTableRowById(petTable, pet.getPetId());
            showSuccess("Pet found successfully!");
        } else {
            showError("Pet ID '" + petId + "' not found!");
        }
    }

    private void clearPetFields() {
        txtPetId.setText("");
        txtPetName.setText("");
        txtPetSpecies.setText("");
        txtPetBreed.setText("");
        txtPetAge.setText("");
        cmbPetGender.setSelectedIndex(0);
        txtPetOwnerId.setText("");
        petTable.clearSelection();
    }

    private void loadSelectedPet() {
        int row = petTable.getSelectedRow();
        if (row >= 0) {
            txtPetId.setText(petTableModel.getValueAt(row, 0).toString());
            txtPetName.setText(petTableModel.getValueAt(row, 1).toString());
            txtPetSpecies.setText(petTableModel.getValueAt(row, 2).toString());
            txtPetBreed.setText(petTableModel.getValueAt(row, 3).toString());
            txtPetAge.setText(petTableModel.getValueAt(row, 4).toString());
            cmbPetGender.setSelectedItem(petTableModel.getValueAt(row, 5).toString());
            txtPetOwnerId.setText(petTableModel.getValueAt(row, 6).toString());
        }
    }

    private boolean validatePetFields() {
        String petId = txtPetId.getText().trim();
        String petName = txtPetName.getText().trim();
        String species = txtPetSpecies.getText().trim();
        String breed = txtPetBreed.getText().trim();
        String ageText = txtPetAge.getText().trim();
        String ownerId = txtPetOwnerId.getText().trim();

        if (petId.isEmpty() || petName.isEmpty() || species.isEmpty()
                || breed.isEmpty() || ageText.isEmpty() || ownerId.isEmpty()) {
            showError("Please fill in all Pet fields.");
            return false;
        }
        try {
            int age = Integer.parseInt(ageText);
            if (age < 0 || age > 50) {
                showError("Age must be between 0 and 50 years.");
                return false;
            }
        } catch (NumberFormatException ex) {
            showError("Please enter a valid whole number for Age.");
            return false;
        }
        return true;
    }

    // =========================================================================
    // MODULE 3: APPOINTMENT MANAGEMENT
    // =========================================================================

    private JPanel createAppointmentPanel() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(LIGHT_GRAY_BG);

        panel.add(createSectionBanner("Appointment Management",
                "Book veterinary appointments for registered pets, manage schedules, and update status."),
                BorderLayout.NORTH);

        JPanel formCard = new JPanel(new BorderLayout(0, 14));
        formCard.setBackground(Color.WHITE);
        formCard.setPreferredSize(new Dimension(380, 0));
        formCard.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(16, 16, 16, 16)
        ));

        JLabel formHeading = new JLabel("Appointment Details");
        formHeading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        formHeading.setForeground(NAVY_DARK);
        formCard.add(formHeading, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        fieldsPanel.setOpaque(false);

        txtAppId = createInputField();
        txtAppPetId = createInputField();
        txtAppOwnerId = createInputField();
        txtAppDoctor = createInputField();
        txtAppDate = createInputField();
        txtAppTime = createInputField();
        txtAppReason = createInputField();
        cmbAppStatus = new JComboBox<>(new String[]{"Pending", "Completed", "Cancelled"});
        cmbAppStatus.setFont(FONT_INPUT);
        cmbAppStatus.setBackground(Color.WHITE);

        addLabeledField(fieldsPanel, "Appointment ID:", txtAppId);
        addLabeledField(fieldsPanel, "Pet ID:", txtAppPetId);
        addLabeledField(fieldsPanel, "Owner ID:", txtAppOwnerId);
        addLabeledField(fieldsPanel, "Doctor Name:", txtAppDoctor);
        addLabeledField(fieldsPanel, "Date (YYYY-MM-DD):", txtAppDate);
        addLabeledField(fieldsPanel, "Time (e.g. 10:30 AM):", txtAppTime);
        addLabeledField(fieldsPanel, "Reason:", txtAppReason);
        addLabeledField(fieldsPanel, "Status:", cmbAppStatus);

        JPanel formHolder = new JPanel(new BorderLayout());
        formHolder.setOpaque(false);
        formHolder.add(fieldsPanel, BorderLayout.NORTH);
        formCard.add(formHolder, BorderLayout.CENTER);

        JPanel btnGrid = new JPanel(new GridLayout(3, 2, 8, 8));
        btnGrid.setOpaque(false);
        JButton btnBookApp = createActionButton("Book Appointment", ACCENT_GREEN);
        JButton btnUpdateApp = createActionButton("Update", NAVY_ACTIVE);
        JButton btnDeleteApp = createActionButton("Delete", DANGER_RED);
        JButton btnSearchApp = createActionButton("Search", SLATE_BTN);
        JButton btnClearApp = createActionButton("Clear", NEUTRAL_BTN);
        JButton btnUpdateStatus = createActionButton("Update Status", new Color(13, 110, 110));

        btnGrid.add(btnBookApp);
        btnGrid.add(btnUpdateApp);
        btnGrid.add(btnDeleteApp);
        btnGrid.add(btnSearchApp);
        btnGrid.add(btnClearApp);
        btnGrid.add(btnUpdateStatus);

        formCard.add(btnGrid, BorderLayout.SOUTH);

        appointmentTableModel = createNonEditableModel(new String[]{
            "Appt ID", "Pet ID", "Owner ID", "Doctor Name", "Date", "Time", "Reason", "Status"
        });
        appointmentTable = createStyledTable(appointmentTableModel);
        appointmentTable.getColumnModel().getColumn(7).setCellRenderer(new StatusBadgeRenderer());
        JPanel tableCard = createCardWrapper("Scheduled Appointments", new JScrollPane(appointmentTable));

        panel.add(formCard, BorderLayout.WEST);
        panel.add(tableCard, BorderLayout.CENTER);

        btnBookApp.addActionListener(e -> bookAppointment());
        btnUpdateApp.addActionListener(e -> updateAppointment());
        btnDeleteApp.addActionListener(e -> deleteAppointment());
        btnSearchApp.addActionListener(e -> searchAppointment());
        btnClearApp.addActionListener(e -> clearAppointmentFields());
        btnUpdateStatus.addActionListener(e -> updateAppointmentStatus());
        appointmentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedAppointment();
            }
        });

        return panel;
    }

    private void bookAppointment() {
        if (!validateAppointmentFields()) {
            return;
        }
        String appId = txtAppId.getText().trim();
        String petId = txtAppPetId.getText().trim();
        String ownerId = txtAppOwnerId.getText().trim();
        String doctor = txtAppDoctor.getText().trim();
        String date = txtAppDate.getText().trim();
        String time = txtAppTime.getText().trim();
        String reason = txtAppReason.getText().trim();
        String status = cmbAppStatus.getSelectedItem().toString();

        if (appointmentService.searchAppointment(appId) != null) {
            showError("Appointment ID '" + appId + "' already exists!");
            return;
        }
        if (petService.searchPet(petId) == null) {
            showError("Pet ID '" + petId + "' does not exist! Please register the pet first.");
            return;
        }
        if (ownerService.searchOwner(ownerId) == null) {
            showError("Owner ID '" + ownerId + "' does not exist! Please register the owner first.");
            return;
        }

        Appointment appointment = new Appointment(appId, petId, ownerId, doctor, date, time, reason, status);
        if (appointmentService.addAppointment(appointment)) {
            refreshAllData();
            showSuccess("Appointment booked successfully!");
            clearAppointmentFields();
        } else {
            showError("Could not book appointment.");
        }
    }

    private void updateAppointment() {
        if (!validateAppointmentFields()) {
            return;
        }
        String appId = txtAppId.getText().trim();
        String petId = txtAppPetId.getText().trim();
        String ownerId = txtAppOwnerId.getText().trim();
        String doctor = txtAppDoctor.getText().trim();
        String date = txtAppDate.getText().trim();
        String time = txtAppTime.getText().trim();
        String reason = txtAppReason.getText().trim();
        String status = cmbAppStatus.getSelectedItem().toString();

        if (appointmentService.searchAppointment(appId) == null) {
            showError("Appointment ID '" + appId + "' not found!");
            return;
        }
        if (petService.searchPet(petId) == null) {
            showError("Pet ID '" + petId + "' does not exist!");
            return;
        }
        if (ownerService.searchOwner(ownerId) == null) {
            showError("Owner ID '" + ownerId + "' does not exist!");
            return;
        }

        if (appointmentService.updateAppointment(appId, petId, ownerId, doctor, date, time, reason, status)) {
            refreshAllData();
            showSuccess("Appointment updated successfully!");
            clearAppointmentFields();
        } else {
            showError("Failed to update appointment.");
        }
    }

    private void updateAppointmentStatus() {
        String appId = txtAppId.getText().trim();
        if (appId.isEmpty()) {
            showError("Please enter or select an Appointment ID to update status.");
            return;
        }
        String status = cmbAppStatus.getSelectedItem().toString();
        if (appointmentService.updateStatus(appId, status)) {
            refreshAllData();
            selectTableRowById(appointmentTable, appId);
            showSuccess("Appointment status updated to '" + status + "'!");
        } else {
            showError("Appointment ID '" + appId + "' not found!");
        }
    }

    private void deleteAppointment() {
        String appId = txtAppId.getText().trim();
        if (appId.isEmpty()) {
            showError("Please enter or select an Appointment ID to delete.");
            return;
        }
        Appointment appointment = appointmentService.searchAppointment(appId);
        if (appointment == null) {
            showError("Appointment ID '" + appId + "' not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete appointment '" + appId + "'?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            appointmentService.deleteAppointment(appId);
            refreshAllData();
            showSuccess("Appointment deleted successfully!");
            clearAppointmentFields();
        }
    }

    private void searchAppointment() {
        String appId = txtAppId.getText().trim();
        if (appId.isEmpty()) {
            showError("Please enter an Appointment ID to search.");
            return;
        }
        Appointment app = appointmentService.searchAppointment(appId);
        if (app != null) {
            txtAppId.setText(app.getAppointmentId());
            txtAppPetId.setText(app.getPetId());
            txtAppOwnerId.setText(app.getOwnerId());
            txtAppDoctor.setText(app.getDoctorName());
            txtAppDate.setText(app.getDate());
            txtAppTime.setText(app.getTime());
            txtAppReason.setText(app.getReason());
            cmbAppStatus.setSelectedItem(app.getStatus());
            selectTableRowById(appointmentTable, app.getAppointmentId());
            showSuccess("Appointment found successfully!");
        } else {
            showError("Appointment ID '" + appId + "' not found!");
        }
    }

    private void clearAppointmentFields() {
        txtAppId.setText("");
        txtAppPetId.setText("");
        txtAppOwnerId.setText("");
        txtAppDoctor.setText("");
        txtAppDate.setText("");
        txtAppTime.setText("");
        txtAppReason.setText("");
        cmbAppStatus.setSelectedIndex(0);
        appointmentTable.clearSelection();
    }

    private void loadSelectedAppointment() {
        int row = appointmentTable.getSelectedRow();
        if (row >= 0) {
            txtAppId.setText(appointmentTableModel.getValueAt(row, 0).toString());
            txtAppPetId.setText(appointmentTableModel.getValueAt(row, 1).toString());
            txtAppOwnerId.setText(appointmentTableModel.getValueAt(row, 2).toString());
            txtAppDoctor.setText(appointmentTableModel.getValueAt(row, 3).toString());
            txtAppDate.setText(appointmentTableModel.getValueAt(row, 4).toString());
            txtAppTime.setText(appointmentTableModel.getValueAt(row, 5).toString());
            txtAppReason.setText(appointmentTableModel.getValueAt(row, 6).toString());
            cmbAppStatus.setSelectedItem(appointmentTableModel.getValueAt(row, 7).toString());
        }
    }

    private boolean validateAppointmentFields() {
        String appId = txtAppId.getText().trim();
        String petId = txtAppPetId.getText().trim();
        String ownerId = txtAppOwnerId.getText().trim();
        String doctor = txtAppDoctor.getText().trim();
        String date = txtAppDate.getText().trim();
        String time = txtAppTime.getText().trim();
        String reason = txtAppReason.getText().trim();

        if (appId.isEmpty() || petId.isEmpty() || ownerId.isEmpty() || doctor.isEmpty()
                || date.isEmpty() || time.isEmpty() || reason.isEmpty()) {
            showError("Please fill in all Appointment fields.");
            return false;
        }
        if (!isValidIsoDate(date)) {
            showError("Invalid Appointment Date. Please use YYYY-MM-DD format (e.g., 2026-12-20).");
            return false;
        }
        if (!TIME_PATTERN.matcher(time).matches()) {
            showError("Invalid Appointment Time. Use format like 10:30 AM or 14:30.");
            return false;
        }
        return true;
    }

    // =========================================================================
    // MODULE 4: VACCINATION MANAGEMENT
    // =========================================================================

    private JPanel createVaccinationPanel() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(LIGHT_GRAY_BG);

        panel.add(createSectionBanner("Vaccination Management",
                "Track pet vaccinations, record administered vaccines, and monitor upcoming booster due dates."),
                BorderLayout.NORTH);

        JPanel formCard = new JPanel(new BorderLayout(0, 14));
        formCard.setBackground(Color.WHITE);
        formCard.setPreferredSize(new Dimension(380, 0));
        formCard.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(16, 16, 16, 16)
        ));

        JLabel formHeading = new JLabel("Vaccination Record Details");
        formHeading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        formHeading.setForeground(NAVY_DARK);
        formCard.add(formHeading, BorderLayout.NORTH);

        JPanel fieldsPanel = new JPanel(new GridLayout(5, 2, 10, 14));
        fieldsPanel.setOpaque(false);

        txtVacId = createInputField();
        txtVacPetId = createInputField();
        txtVacName = createInputField();
        txtVacDate = createInputField();
        txtVacNextDate = createInputField();

        addLabeledField(fieldsPanel, "Vaccine ID:", txtVacId);
        addLabeledField(fieldsPanel, "Pet ID:", txtVacPetId);
        addLabeledField(fieldsPanel, "Vaccine Name:", txtVacName);
        addLabeledField(fieldsPanel, "Vaccination Date:", txtVacDate);
        addLabeledField(fieldsPanel, "Next Due Date:", txtVacNextDate);

        JLabel dateHint = new JLabel("Date format: YYYY-MM-DD (e.g., 2026-12-15)");
        dateHint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        dateHint.setForeground(TEXT_MUTED);
        dateHint.setBorder(new EmptyBorder(10, 0, 0, 0));

        JPanel formHolder = new JPanel(new BorderLayout());
        formHolder.setOpaque(false);
        formHolder.add(fieldsPanel, BorderLayout.NORTH);
        formHolder.add(dateHint, BorderLayout.CENTER);
        formCard.add(formHolder, BorderLayout.CENTER);

        JPanel btnGrid = new JPanel(new GridLayout(3, 2, 8, 8));
        btnGrid.setOpaque(false);
        JButton btnAddVac = createActionButton("Add Vaccination", ACCENT_GREEN);
        JButton btnUpdateVac = createActionButton("Update", NAVY_ACTIVE);
        JButton btnDeleteVac = createActionButton("Delete", DANGER_RED);
        JButton btnSearchVac = createActionButton("Search", SLATE_BTN);
        JButton btnClearVac = createActionButton("Clear", NEUTRAL_BTN);

        btnGrid.add(btnAddVac);
        btnGrid.add(btnUpdateVac);
        btnGrid.add(btnDeleteVac);
        btnGrid.add(btnSearchVac);
        btnGrid.add(btnClearVac);
        btnGrid.add(new JLabel());

        formCard.add(btnGrid, BorderLayout.SOUTH);

        vaccinationTableModel = createNonEditableModel(new String[]{
            "Vaccine ID", "Pet ID", "Vaccine Name", "Vaccination Date", "Next Due Date"
        });
        vaccinationTable = createStyledTable(vaccinationTableModel);
        JPanel tableCard = createCardWrapper("Vaccination Records", new JScrollPane(vaccinationTable));

        panel.add(formCard, BorderLayout.WEST);
        panel.add(tableCard, BorderLayout.CENTER);

        btnAddVac.addActionListener(e -> addVaccination());
        btnUpdateVac.addActionListener(e -> updateVaccination());
        btnDeleteVac.addActionListener(e -> deleteVaccination());
        btnSearchVac.addActionListener(e -> searchVaccination());
        btnClearVac.addActionListener(e -> clearVaccinationFields());
        vaccinationTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedVaccination();
            }
        });

        return panel;
    }

    private void addVaccination() {
        if (!validateVaccinationFields()) {
            return;
        }
        String vacId = txtVacId.getText().trim();
        String petId = txtVacPetId.getText().trim();
        String vacName = txtVacName.getText().trim();
        String vacDate = txtVacDate.getText().trim();
        String nextDate = txtVacNextDate.getText().trim();

        if (vaccinationService.searchVaccination(vacId) != null) {
            showError("Vaccine ID '" + vacId + "' already exists!");
            return;
        }
        if (petService.searchPet(petId) == null) {
            showError("Pet ID '" + petId + "' does not exist! Please register the pet first.");
            return;
        }

        Vaccination vaccination = new Vaccination(vacId, petId, vacName, vacDate, nextDate);
        if (vaccinationService.addVaccination(vaccination)) {
            refreshAllData();
            showSuccess("Vaccination record added successfully!");
            clearVaccinationFields();
        } else {
            showError("Could not add vaccination record.");
        }
    }

    private void updateVaccination() {
        if (!validateVaccinationFields()) {
            return;
        }
        String vacId = txtVacId.getText().trim();
        String petId = txtVacPetId.getText().trim();
        String vacName = txtVacName.getText().trim();
        String vacDate = txtVacDate.getText().trim();
        String nextDate = txtVacNextDate.getText().trim();

        if (vaccinationService.searchVaccination(vacId) == null) {
            showError("Vaccine ID '" + vacId + "' not found!");
            return;
        }
        if (petService.searchPet(petId) == null) {
            showError("Pet ID '" + petId + "' does not exist!");
            return;
        }

        if (vaccinationService.updateVaccination(vacId, petId, vacName, vacDate, nextDate)) {
            refreshAllData();
            showSuccess("Vaccination record updated successfully!");
            clearVaccinationFields();
        } else {
            showError("Failed to update vaccination record.");
        }
    }

    private void deleteVaccination() {
        String vacId = txtVacId.getText().trim();
        if (vacId.isEmpty()) {
            showError("Please enter or select a Vaccine ID to delete.");
            return;
        }
        Vaccination vac = vaccinationService.searchVaccination(vacId);
        if (vac == null) {
            showError("Vaccine ID '" + vacId + "' not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete vaccination record '" + vacId + "'?",
                "Delete Confirmation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            vaccinationService.deleteVaccination(vacId);
            refreshAllData();
            showSuccess("Vaccination record deleted successfully!");
            clearVaccinationFields();
        }
    }

    private void searchVaccination() {
        String vacId = txtVacId.getText().trim();
        if (vacId.isEmpty()) {
            showError("Please enter a Vaccine ID to search.");
            return;
        }
        Vaccination vac = vaccinationService.searchVaccination(vacId);
        if (vac != null) {
            txtVacId.setText(vac.getVaccineId());
            txtVacPetId.setText(vac.getPetId());
            txtVacName.setText(vac.getVaccineName());
            txtVacDate.setText(vac.getVaccinationDate());
            txtVacNextDate.setText(vac.getNextDueDate());
            selectTableRowById(vaccinationTable, vac.getVaccineId());
            showSuccess("Vaccination record found successfully!");
        } else {
            showError("Vaccine ID '" + vacId + "' not found!");
        }
    }

    private void clearVaccinationFields() {
        txtVacId.setText("");
        txtVacPetId.setText("");
        txtVacName.setText("");
        txtVacDate.setText("");
        txtVacNextDate.setText("");
        vaccinationTable.clearSelection();
    }

    private void loadSelectedVaccination() {
        int row = vaccinationTable.getSelectedRow();
        if (row >= 0) {
            txtVacId.setText(vaccinationTableModel.getValueAt(row, 0).toString());
            txtVacPetId.setText(vaccinationTableModel.getValueAt(row, 1).toString());
            txtVacName.setText(vaccinationTableModel.getValueAt(row, 2).toString());
            txtVacDate.setText(vaccinationTableModel.getValueAt(row, 3).toString());
            txtVacNextDate.setText(vaccinationTableModel.getValueAt(row, 4).toString());
        }
    }

    private boolean validateVaccinationFields() {
        String vacId = txtVacId.getText().trim();
        String petId = txtVacPetId.getText().trim();
        String vacName = txtVacName.getText().trim();
        String vacDate = txtVacDate.getText().trim();
        String nextDate = txtVacNextDate.getText().trim();

        if (vacId.isEmpty() || petId.isEmpty() || vacName.isEmpty()
                || vacDate.isEmpty() || nextDate.isEmpty()) {
            showError("Please fill in all Vaccination fields.");
            return false;
        }
        try {
            LocalDate given = LocalDate.parse(vacDate);
            LocalDate next = LocalDate.parse(nextDate);
            if (next.isBefore(given)) {
                showError("Next Due Date cannot be earlier than Vaccination Date.");
                return false;
            }
        } catch (DateTimeParseException ex) {
            showError("Invalid date format. Please use YYYY-MM-DD (e.g., 2026-12-15).");
            return false;
        }
        return true;
    }

    // =========================================================================
    // REFRESH & HELPER METHODS
    // =========================================================================

    /**
     * Refreshes all JTables and updates Dashboard summary counters.
     */
    public void refreshAllData() {
        // Refresh Owner Table
        ownerTableModel.setRowCount(0);
        ArrayList<Owner> owners = ownerService.getAllOwners();
        for (Owner o : owners) {
            ownerTableModel.addRow(new Object[]{
                o.getOwnerId(), o.getName(), o.getPhone(), o.getEmail(), o.getAddress()
            });
        }

        // Refresh Pet Table
        petTableModel.setRowCount(0);
        ArrayList<Pet> pets = petService.getAllPets();
        for (Pet p : pets) {
            petTableModel.addRow(new Object[]{
                p.getPetId(), p.getPetName(), p.getSpecies(), p.getBreed(),
                p.getAge(), p.getGender(), p.getOwnerId()
            });
        }

        // Refresh Appointment Tables
        appointmentTableModel.setRowCount(0);
        dashAppointmentModel.setRowCount(0);
        ArrayList<Appointment> appointments = appointmentService.getAllAppointments();
        for (Appointment a : appointments) {
            appointmentTableModel.addRow(new Object[]{
                a.getAppointmentId(), a.getPetId(), a.getOwnerId(), a.getDoctorName(),
                a.getDate(), a.getTime(), a.getReason(), a.getStatus()
            });
            dashAppointmentModel.addRow(new Object[]{
                a.getAppointmentId(), a.getPetId(), a.getDoctorName(), a.getDate(), a.getStatus()
            });
        }

        // Refresh Vaccination Tables
        vaccinationTableModel.setRowCount(0);
        dashVaccinationModel.setRowCount(0);
        ArrayList<Vaccination> vaccinations = vaccinationService.getAllVaccinations();
        for (Vaccination v : vaccinations) {
            vaccinationTableModel.addRow(new Object[]{
                v.getVaccineId(), v.getPetId(), v.getVaccineName(),
                v.getVaccinationDate(), v.getNextDueDate()
            });
            dashVaccinationModel.addRow(new Object[]{
                v.getVaccineId(), v.getPetId(), v.getVaccineName(),
                v.getVaccinationDate(), v.getNextDueDate()
            });
        }

        // Update Dashboard Summary Cards
        lblTotalOwners.setText(String.valueOf(owners.size()));
        lblTotalPets.setText(String.valueOf(pets.size()));
        lblTotalAppointments.setText(String.valueOf(appointments.size()));
        lblTotalVaccinations.setText(String.valueOf(vaccinations.size()));
    }

    private boolean isValidIsoDate(String text) {
        try {
            LocalDate.parse(text);
            return true;
        } catch (DateTimeParseException ex) {
            return false;
        }
    }

    private void selectTableRowById(JTable table, String id) {
        for (int i = 0; i < table.getRowCount(); i++) {
            if (table.getValueAt(i, 0).toString().equalsIgnoreCase(id)) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private JPanel createSectionBanner(String title, String description) {
        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(Color.WHITE);
        banner.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(12, 18, 12, 18)
        ));

        JPanel stack = new JPanel();
        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(FONT_SECTION);
        lblTitle.setForeground(NAVY_DARK);

        JLabel lblDesc = new JLabel(description);
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDesc.setForeground(TEXT_MUTED);

        stack.add(lblTitle);
        stack.add(Box.createVerticalStrut(2));
        stack.add(lblDesc);
        banner.add(stack, BorderLayout.CENTER);
        return banner;
    }

    private JPanel createCardWrapper(String title, JComponent content) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        heading.setForeground(NAVY_DARK);

        card.add(heading, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);
        return card;
    }

    private void addLabeledField(JPanel panel, String labelText, JComponent field) {
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_DARK);
        panel.add(lbl);
        panel.add(field);
    }

    private JTextField createInputField() {
        JTextField field = new JTextField();
        field.setFont(FONT_INPUT);
        field.setForeground(TEXT_DARK);
        field.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1),
                new EmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private JButton createActionButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setUI(new BasicButtonUI());
        btn.setFont(FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 12, 9, 12));
        return btn;
    }

    private DefaultTableModel createNonEditableModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setGridColor(BORDER_GRAY);
        table.setSelectionBackground(SOFT_LIGHT_BLUE);
        table.setSelectionForeground(NAVY_DARK);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(NAVY_DARK);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 34));
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setBackground(NAVY_DARK);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font("Segoe UI", Font.BOLD, 12));
        headerRenderer.setBorder(new EmptyBorder(0, 8, 0, 8));
        headerRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }

        return table;
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation / Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Custom renderer for the Appointment Status column to highlight Pending, Completed, and Cancelled states.
     */
    private static class StatusBadgeRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            String status = value == null ? "" : value.toString();
            setFont(new Font("Segoe UI", Font.BOLD, 12));
            setHorizontalAlignment(SwingConstants.CENTER);

            if (!isSelected) {
                if ("Completed".equalsIgnoreCase(status)) {
                    c.setBackground(SOFT_GREEN);
                    c.setForeground(ACCENT_GREEN);
                } else if ("Cancelled".equalsIgnoreCase(status)) {
                    c.setBackground(new Color(254, 226, 226));
                    c.setForeground(DANGER_RED);
                } else {
                    c.setBackground(SOFT_LIGHT_BLUE);
                    c.setForeground(NAVY_ACTIVE);
                }
            }
            return c;
        }
    }

    /**
     * Lightweight crisp vector icon painter for sidebar navigation and dashboard cards.
     * Avoids missing emoji glyphs across different system fonts.
     */
    private static class VectorIcon implements Icon {
        static final int DASHBOARD = 1;
        static final int OWNER = 2;
        static final int PAW = 3;
        static final int CALENDAR = 4;
        static final int SHIELD = 5;
        static final int EXIT = 6;

        private final int type;
        private final int size;
        private final Color color;

        VectorIcon(int type, int size, Color color) {
            this.type = type;
            this.size = size;
            this.color = color;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.translate(x, y);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(1.5f, size / 12f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            int s = size;
            switch (type) {
                case DASHBOARD: {
                    int b = (s - 6) / 2;
                    g2.fillRoundRect(2, 2, b, b, 3, 3);
                    g2.fillRoundRect(4 + b, 2, b, b, 3, 3);
                    g2.fillRoundRect(2, 4 + b, b, b, 3, 3);
                    g2.fillRoundRect(4 + b, 4 + b, b, b, 3, 3);
                    break;
                }
                case OWNER: {
                    int r = s / 3;
                    g2.drawOval((s - r) / 2, 2, r, r);
                    g2.drawArc(3, s / 2 + 1, s - 6, s / 2, 0, 180);
                    break;
                }
                case PAW: {
                    int padW = (int) (s * 0.48);
                    int padH = (int) (s * 0.36);
                    g2.fillOval((s - padW) / 2, (int) (s * 0.50), padW, padH);
                    int toe = Math.max(3, s / 6);
                    g2.fillOval((int) (s * 0.14), (int) (s * 0.32), toe, toe + 1);
                    g2.fillOval((int) (s * 0.32), (int) (s * 0.16), toe, toe + 1);
                    g2.fillOval((int) (s * 0.54), (int) (s * 0.16), toe, toe + 1);
                    g2.fillOval((int) (s * 0.72), (int) (s * 0.32), toe, toe + 1);
                    break;
                }
                case CALENDAR: {
                    g2.drawRoundRect(2, 4, s - 4, s - 6, 3, 3);
                    g2.drawLine(2, 9, s - 2, 9);
                    g2.drawLine(s / 3, 2, s / 3, 5);
                    g2.drawLine((2 * s) / 3, 2, (2 * s) / 3, 5);
                    break;
                }
                case SHIELD: {
                    Path2D path = new Path2D.Double();
                    path.moveTo(s / 2.0, 2);
                    path.lineTo(s - 3, 5);
                    path.lineTo(s - 3, s * 0.55);
                    path.quadTo(s / 2.0, s - 1, s / 2.0, s - 1);
                    path.quadTo(s / 2.0, s - 1, 3, s * 0.55);
                    path.lineTo(3, 5);
                    path.closePath();
                    g2.draw(path);
                    g2.drawLine(s / 2, s / 3, s / 2, (int) (s * 0.68));
                    g2.drawLine((int) (s * 0.32), s / 2, (int) (s * 0.68), s / 2);
                    break;
                }
                case EXIT: {
                    g2.drawPolyline(
                            new int[]{s / 2, 3, 3, s / 2},
                            new int[]{3, 3, s - 3, s - 3},
                            4
                    );
                    g2.drawLine(s / 2 - 1, s / 2, s - 3, s / 2);
                    g2.drawPolyline(
                            new int[]{s - 6, s - 3, s - 6},
                            new int[]{s / 2 - 3, s / 2, s / 2 + 3},
                            3
                    );
                    break;
                }
                default:
                    break;
            }
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }
    }
}
