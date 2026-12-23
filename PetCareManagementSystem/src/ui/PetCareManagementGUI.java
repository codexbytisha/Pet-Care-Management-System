package ui;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import model.*;
import service.*;

/** Main Swing GUI for the Pet Care Management System. */
public class PetCareManagementGUI extends JFrame {
    private static final Color NAVY_DARK = new Color(15, 41, 66), NAVY_SIDEBAR = new Color(22, 50, 79);
    private static final Color NAVY_ACTIVE = new Color(30, 64, 175), ACCENT_BLUE = new Color(59, 130, 246);
    private static final Color ACCENT_GREEN = new Color(31, 138, 91), LIGHT_BG = new Color(244, 246, 249);
    private static final Color BORDER_GRAY = new Color(217, 226, 236), TEXT_DARK = new Color(30, 41, 59);
    private static final Color TEXT_MUTED = new Color(100, 116, 139), DANGER_RED = new Color(185, 28, 28);
    private static final Color SLATE_BTN = new Color(51, 78, 104), NEUTRAL_BTN = new Color(98, 125, 152);
    private static final Font FONT_UI = new Font("Segoe UI", Font.PLAIN, 13), FONT_BOLD = new Font("Segoe UI", Font.BOLD, 13);
    private static final Pattern EMAIL_RX = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_RX = Pattern.compile("^\\+?[0-9\\-\\s]{7,15}$");
    private static final Pattern TIME_RX = Pattern.compile("^((([01]?[0-9]|2[0-3]):[0-5][0-9])|((1[0-2]|0?[1-9]):[0-5][0-9]\\s?(?i)(AM|PM)))$");

    public static final String CARD_DASHBOARD = "Dashboard", CARD_OWNERS = "Owner Management";
    public static final String CARD_PETS = "Pet Management", CARD_APPOINTMENTS = "Appointment Management";
    public static final String CARD_VACCINATIONS = "Vaccination Management";
    private static final String[] NAV_CARDS = {CARD_DASHBOARD, CARD_OWNERS, CARD_PETS, CARD_APPOINTMENTS, CARD_VACCINATIONS};

    private final OwnerService ownerService = new OwnerService();
    private final PetService petService = new PetService(ownerService);
    private final AppointmentService appointmentService = new AppointmentService(petService, ownerService);
    private final VaccinationService vaccinationService = new VaccinationService(petService);
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final JButton[] navButtons = new JButton[5];
    private JLabel lblActivePage, lblTotalOwners, lblTotalPets, lblTotalAppointments, lblTotalVaccinations;
    private DefaultTableModel dashAppModel, dashVacModel, ownerModel, petModel, appModel, vacModel;
    private JTable ownerTable, petTable, appTable, vacTable;

    private final JTextField txtOwnerId = field(), txtOwnerName = field(), txtOwnerPhone = field(), txtOwnerEmail = field(), txtOwnerAddress = field();
    private final JTextField txtPetId = field(), txtPetName = field(), txtPetSpecies = field(), txtPetBreed = field(), txtPetAge = field(), txtPetOwnerId = field();
    private final JComboBox<String> cmbPetGender = new JComboBox<>(new String[]{"Male", "Female"});
    private final JTextField txtAppId = field(), txtAppPetId = field(), txtAppOwnerId = field(), txtAppDoctor = field(), txtAppDate = field(), txtAppTime = field(), txtAppReason = field();
    private final JComboBox<String> cmbAppStatus = new JComboBox<>(new String[]{"Pending", "Completed", "Cancelled"});
    private final JTextField txtVacId = field(), txtVacPetId = field(), txtVacName = field(), txtVacDate = field(), txtVacNextDate = field();

    public PetCareManagementGUI() {
        setTitle("Pet Care Management System");
        setSize(1220, 720);
        setMinimumSize(new Dimension(1000, 620));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(LIGHT_BG);
        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createSidebar(), BorderLayout.WEST);
        contentPanel.setBackground(LIGHT_BG);
        contentPanel.setBorder(new EmptyBorder(16, 18, 16, 18));
        contentPanel.add(createDashboardPanel(), CARD_DASHBOARD);
        contentPanel.add(createOwnerPanel(), CARD_OWNERS);
        contentPanel.add(createPetPanel(), CARD_PETS);
        contentPanel.add(createAppointmentPanel(), CARD_APPOINTMENTS);
        contentPanel.add(createVaccinationPanel(), CARD_VACCINATIONS);
        root.add(contentPanel, BorderLayout.CENTER);
        add(root);
        showSection(CARD_DASHBOARD);
        setVisible(true);
    }

    public OwnerService getOwnerService() { return ownerService; }
    public PetService getPetService() { return petService; }
    public AppointmentService getAppointmentService() { return appointmentService; }
    public VaccinationService getVaccinationService() { return vaccinationService; }

    public void showSection(String section) {
        cardLayout.show(contentPanel, section);
        lblActivePage.setText(section);
        for (int i = 0; i < navButtons.length; i++) {
            boolean active = NAV_CARDS[i].equals(section);
            navButtons[i].setBackground(active ? NAVY_ACTIVE : NAVY_SIDEBAR);
            navButtons[i].setForeground(active ? Color.WHITE : new Color(215, 227, 240));
        }
        refreshAllData();
    }

    private JPanel createHeader() {
        JPanel h = new JPanel(new BorderLayout());
        h.setBackground(NAVY_DARK); h.setBorder(new EmptyBorder(14, 20, 14, 20));
        JLabel title = new JLabel("Pet Care Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20)); title.setForeground(Color.WHITE);
        lblActivePage = new JLabel(CARD_DASHBOARD);
        lblActivePage.setFont(FONT_BOLD); lblActivePage.setForeground(new Color(147, 197, 253));
        h.add(title, BorderLayout.WEST); h.add(lblActivePage, BorderLayout.EAST);
        return h;
    }

    private JPanel createSidebar() {
        JPanel side = new JPanel(new BorderLayout());
        side.setPreferredSize(new Dimension(220, 0));
        side.setBackground(NAVY_SIDEBAR); side.setBorder(new EmptyBorder(16, 12, 16, 12));
        JPanel navList = new JPanel(new GridLayout(6, 1, 0, 8)); navList.setOpaque(false);
        String[] labels = {"  Dashboard", "  Owners", "  Pets", "  Appointments", "  Vaccinations"};
        for (int i = 0; i < labels.length; i++) {
            String card = NAV_CARDS[i];
            navButtons[i] = styledBtn(labels[i], NAVY_SIDEBAR, SwingConstants.LEFT);
            navButtons[i].addActionListener(e -> showSection(card));
            navList.add(navButtons[i]);
        }
        JButton exitBtn = styledBtn("  Exit", DANGER_RED, SwingConstants.LEFT);
        exitBtn.addActionListener(e -> { if (JOptionPane.showConfirmDialog(this, "Exit application?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) dispose(); });
        side.add(navList, BorderLayout.NORTH); side.add(exitBtn, BorderLayout.SOUTH);
        return side;
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 14)); panel.setOpaque(false);
        JPanel banner = cardBox(new BorderLayout(12, 8), 14);
        JLabel welcome = new JLabel("Welcome to Pet Care Management Dashboard");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 18)); welcome.setForeground(NAVY_DARK);
        JPanel quick = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0)); quick.setOpaque(false);
        String[] qLabels = {"+ Owner", "+ Pet", "+ Appointment", "+ Vaccination"};
        Color[] qColors = {ACCENT_GREEN, NAVY_ACTIVE, SLATE_BTN, ACCENT_GREEN};
        for (int i = 0; i < 4; i++) { String target = NAV_CARDS[i + 1]; quick.add(btn(qLabels[i], qColors[i], () -> showSection(target))); }
        banner.add(welcome, BorderLayout.WEST); banner.add(quick, BorderLayout.EAST);

        JPanel cards = new JPanel(new GridLayout(1, 4, 14, 14)); cards.setOpaque(false);
        cards.add(statCard("Total Owners", lblTotalOwners = new JLabel("0"), NAVY_ACTIVE));
        cards.add(statCard("Total Pets", lblTotalPets = new JLabel("0"), ACCENT_BLUE));
        cards.add(statCard("Total Appointments", lblTotalAppointments = new JLabel("0"), SLATE_BTN));
        cards.add(statCard("Total Vaccinations", lblTotalVaccinations = new JLabel("0"), ACCENT_GREEN));

        JPanel top = new JPanel(new BorderLayout(0, 14)); top.setOpaque(false);
        top.add(banner, BorderLayout.NORTH); top.add(cards, BorderLayout.CENTER);
        dashAppModel = tableModel("Appt ID", "Pet ID", "Doctor", "Date", "Status");
        dashVacModel = tableModel("Vaccine ID", "Pet ID", "Vaccine Name", "Given Date", "Next Due");
        JPanel tables = new JPanel(new GridLayout(1, 2, 14, 14)); tables.setOpaque(false);
        tables.add(wrapTable("Recent Appointments", styledTable(dashAppModel)));
        tables.add(wrapTable("Recent Vaccinations", styledTable(dashVacModel)));
        panel.add(top, BorderLayout.NORTH); panel.add(tables, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createOwnerPanel() {
        ownerModel = tableModel("Owner ID", "Name", "Phone", "Email", "Address");
        ownerTable = styledTable(ownerModel);
        JTextField[] fs = {txtOwnerId, txtOwnerName, txtOwnerPhone, txtOwnerEmail, txtOwnerAddress};
        bindSelection(ownerTable, ownerModel, fs, null, 0);
        return buildModule(new String[]{"Owner ID", "Full Name", "Phone", "Email", "Address"}, fs, new JButton[]{
            btn("Add", ACCENT_GREEN, () -> { if (validOwner()) runCrud(ownerService.addOwner(new Owner(val(txtOwnerId), val(txtOwnerName), val(txtOwnerPhone), val(txtOwnerEmail), val(txtOwnerAddress))), "Owner added.", "Duplicate Owner ID.", () -> clear(ownerTable, fs)); }),
            btn("Update", NAVY_ACTIVE, () -> { if (validOwner()) runCrud(ownerService.updateOwner(val(txtOwnerId), val(txtOwnerName), val(txtOwnerPhone), val(txtOwnerEmail), val(txtOwnerAddress)), "Owner updated.", "Owner ID not found.", null); }),
            btn("Delete", DANGER_RED, () -> confirmDelete("owner", val(txtOwnerId), ownerService::deleteOwner, () -> clear(ownerTable, fs))),
            btn("Search", SLATE_BTN, () -> { Owner o = ownerService.searchOwner(val(txtOwnerId)); if (o == null) err("Owner not found."); else { setTexts(fs, o.getOwnerId(), o.getName(), o.getPhone(), o.getEmail(), o.getAddress()); selectRow(ownerTable, o.getOwnerId()); } }),
            btn("Clear", NEUTRAL_BTN, () -> clear(ownerTable, fs))
        }, "Registered Owners", ownerTable);
    }

    private JPanel createPetPanel() {
        petModel = tableModel("Pet ID", "Pet Name", "Species", "Breed", "Age", "Gender", "Owner ID");
        petTable = styledTable(petModel);
        bindSelection(petTable, petModel, new JTextField[]{txtPetId, txtPetName, txtPetSpecies, txtPetBreed, txtPetAge}, cmbPetGender, 5);
        petTable.getSelectionModel().addListSelectionListener(e -> { int r = petTable.getSelectedRow(); if (r >= 0) txtPetOwnerId.setText(petModel.getValueAt(r, 6).toString()); });
        Runnable clr = () -> { clear(petTable, txtPetId, txtPetName, txtPetSpecies, txtPetBreed, txtPetAge, txtPetOwnerId); cmbPetGender.setSelectedIndex(0); };
        return buildModule(new String[]{"Pet ID", "Pet Name", "Species", "Breed", "Age", "Gender", "Owner ID"},
            new JComponent[]{txtPetId, txtPetName, txtPetSpecies, txtPetBreed, txtPetAge, cmbPetGender, txtPetOwnerId}, new JButton[]{
            btn("Add", ACCENT_GREEN, () -> { Integer age = validPetAge(); if (age != null) runCrud(petService.addPet(new Pet(val(txtPetId), val(txtPetName), val(txtPetSpecies), val(txtPetBreed), age, (String) cmbPetGender.getSelectedItem(), val(txtPetOwnerId))), "Pet added.", "Duplicate Pet ID or invalid Owner ID.", clr); }),
            btn("Update", NAVY_ACTIVE, () -> { Integer age = validPetAge(); if (age != null) runCrud(petService.updatePet(val(txtPetId), val(txtPetName), val(txtPetSpecies), val(txtPetBreed), age, (String) cmbPetGender.getSelectedItem(), val(txtPetOwnerId)), "Pet updated.", "Pet ID or Owner ID not found.", null); }),
            btn("Delete", DANGER_RED, () -> confirmDelete("pet", val(txtPetId), petService::deletePet, clr)),
            btn("Search", SLATE_BTN, () -> { Pet p = petService.searchPet(val(txtPetId)); if (p == null) err("Pet not found."); else { setTexts(new JTextField[]{txtPetId, txtPetName, txtPetSpecies, txtPetBreed, txtPetAge, txtPetOwnerId}, p.getPetId(), p.getPetName(), p.getSpecies(), p.getBreed(), "" + p.getAge(), p.getOwnerId()); cmbPetGender.setSelectedItem(p.getGender()); selectRow(petTable, p.getPetId()); } }),
            btn("Clear", NEUTRAL_BTN, clr)
        }, "Registered Pets", petTable);
    }

    private JPanel createAppointmentPanel() {
        appModel = tableModel("Appt ID", "Pet ID", "Owner ID", "Doctor", "Date", "Time", "Reason", "Status");
        appTable = styledTable(appModel);
        appTable.getColumnModel().getColumn(7).setCellRenderer(new StatusBadgeRenderer());
        JTextField[] fs = {txtAppId, txtAppPetId, txtAppOwnerId, txtAppDoctor, txtAppDate, txtAppTime, txtAppReason};
        bindSelection(appTable, appModel, fs, cmbAppStatus, 7);
        Runnable clr = () -> { clear(appTable, fs); cmbAppStatus.setSelectedIndex(0); };
        return buildModule(new String[]{"Appt ID", "Pet ID", "Owner ID", "Doctor", "Date (YYYY-MM-DD)", "Time", "Reason", "Status"},
            new JComponent[]{txtAppId, txtAppPetId, txtAppOwnerId, txtAppDoctor, txtAppDate, txtAppTime, txtAppReason, cmbAppStatus}, new JButton[]{
            btn("Book", ACCENT_GREEN, () -> { if (validApp()) runCrud(appointmentService.addAppointment(new Appointment(val(txtAppId), val(txtAppPetId), val(txtAppOwnerId), val(txtAppDoctor), val(txtAppDate), val(txtAppTime), val(txtAppReason), (String) cmbAppStatus.getSelectedItem())), "Appointment booked.", "Duplicate Appt ID or invalid Pet/Owner ID.", clr); }),
            btn("Update", NAVY_ACTIVE, () -> { if (validApp()) runCrud(appointmentService.updateAppointment(val(txtAppId), val(txtAppPetId), val(txtAppOwnerId), val(txtAppDoctor), val(txtAppDate), val(txtAppTime), val(txtAppReason), (String) cmbAppStatus.getSelectedItem()), "Appointment updated.", "Appointment, Pet, or Owner ID not found.", null); }),
            btn("Set Status", ACCENT_BLUE, () -> runCrud(appointmentService.updateStatus(val(txtAppId), (String) cmbAppStatus.getSelectedItem()), "Status updated.", "Appointment ID not found.", null)),
            btn("Delete", DANGER_RED, () -> confirmDelete("appointment", val(txtAppId), appointmentService::deleteAppointment, clr)),
            btn("Search", SLATE_BTN, () -> { Appointment a = appointmentService.searchAppointment(val(txtAppId)); if (a == null) err("Appointment not found."); else { setTexts(fs, a.getAppointmentId(), a.getPetId(), a.getOwnerId(), a.getDoctorName(), a.getDate(), a.getTime(), a.getReason()); cmbAppStatus.setSelectedItem(a.getStatus()); selectRow(appTable, a.getAppointmentId()); } }),
            btn("Clear", NEUTRAL_BTN, clr)
        }, "Veterinary Appointments", appTable);
    }

    private JPanel createVaccinationPanel() {
        vacModel = tableModel("Vaccine ID", "Pet ID", "Vaccine Name", "Given Date", "Next Due");
        vacTable = styledTable(vacModel);
        JTextField[] fs = {txtVacId, txtVacPetId, txtVacName, txtVacDate, txtVacNextDate};
        bindSelection(vacTable, vacModel, fs, null, 0);
        return buildModule(new String[]{"Vaccine ID", "Pet ID", "Vaccine Name", "Given (YYYY-MM-DD)", "Next Due (YYYY-MM-DD)"}, fs, new JButton[]{
            btn("Add", ACCENT_GREEN, () -> { if (validVac()) runCrud(vaccinationService.addVaccination(new Vaccination(val(txtVacId), val(txtVacPetId), val(txtVacName), val(txtVacDate), val(txtVacNextDate))), "Vaccination added.", "Duplicate Vaccine ID or invalid Pet ID.", () -> clear(vacTable, fs)); }),
            btn("Update", NAVY_ACTIVE, () -> { if (validVac()) runCrud(vaccinationService.updateVaccination(val(txtVacId), val(txtVacPetId), val(txtVacName), val(txtVacDate), val(txtVacNextDate)), "Vaccination updated.", "Vaccine ID or Pet ID not found.", null); }),
            btn("Delete", DANGER_RED, () -> confirmDelete("vaccination", val(txtVacId), vaccinationService::deleteVaccination, () -> clear(vacTable, fs))),
            btn("Search", SLATE_BTN, () -> { Vaccination v = vaccinationService.searchVaccination(val(txtVacId)); if (v == null) err("Vaccination not found."); else { setTexts(fs, v.getVaccineId(), v.getPetId(), v.getVaccineName(), v.getVaccinationDate(), v.getNextDueDate()); selectRow(vacTable, v.getVaccineId()); } }),
            btn("Clear", NEUTRAL_BTN, () -> clear(vacTable, fs))
        }, "Vaccination Records", vacTable);
    }

    private void runCrud(boolean ok, String okMsg, String errMsg, Runnable after) {
        if (ok) { refreshAllData(); msg(okMsg); if (after != null) after.run(); } else err(errMsg);
    }

    private void confirmDelete(String label, String id, Predicate<String> del, Runnable after) {
        if (id.isEmpty()) { err("Enter or select ID."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete " + label + " " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
            runCrud(del.test(id), "Record deleted.", "ID not found.", after);
    }

    private boolean validOwner() {
        if (anyEmpty(txtOwnerId, txtOwnerName, txtOwnerPhone, txtOwnerEmail, txtOwnerAddress)) return fail("Fill in all Owner fields.");
        if (!PHONE_RX.matcher(val(txtOwnerPhone)).matches()) return fail("Invalid phone number (7-15 digits).");
        if (!EMAIL_RX.matcher(val(txtOwnerEmail)).matches()) return fail("Invalid email address.");
        return true;
    }
    private Integer validPetAge() {
        if (anyEmpty(txtPetId, txtPetName, txtPetSpecies, txtPetBreed, txtPetAge, txtPetOwnerId)) { err("Fill in all Pet fields."); return null; }
        try { int age = Integer.parseInt(val(txtPetAge)); if (age < 0) { err("Age must be >= 0."); return null; } return age; }
        catch (NumberFormatException ex) { err("Age must be a valid integer."); return null; }
    }
    private boolean validApp() {
        if (anyEmpty(txtAppId, txtAppPetId, txtAppOwnerId, txtAppDoctor, txtAppDate, txtAppTime, txtAppReason)) return fail("Fill in all Appointment fields.");
        if (!isIsoDate(val(txtAppDate))) return fail("Date must be YYYY-MM-DD.");
        if (!TIME_RX.matcher(val(txtAppTime)).matches()) return fail("Time must be HH:MM or HH:MM AM/PM.");
        return true;
    }
    private boolean validVac() {
        if (anyEmpty(txtVacId, txtVacPetId, txtVacName, txtVacDate, txtVacNextDate)) return fail("Fill in all Vaccination fields.");
        if (!isIsoDate(val(txtVacDate)) || !isIsoDate(val(txtVacNextDate))) return fail("Dates must be YYYY-MM-DD.");
        return true;
    }
    private boolean fail(String m) { err(m); return false; }

    public void refreshAllData() {
        lblTotalOwners.setText("" + ownerService.getAllOwners().size()); lblTotalPets.setText("" + petService.getAllPets().size());
        lblTotalAppointments.setText("" + appointmentService.getAllAppointments().size()); lblTotalVaccinations.setText("" + vaccinationService.getAllVaccinations().size());
        ownerModel.setRowCount(0); petModel.setRowCount(0); appModel.setRowCount(0); dashAppModel.setRowCount(0); vacModel.setRowCount(0); dashVacModel.setRowCount(0);
        for (Owner o : ownerService.getAllOwners()) ownerModel.addRow(new Object[]{o.getOwnerId(), o.getName(), o.getPhone(), o.getEmail(), o.getAddress()});
        for (Pet p : petService.getAllPets()) petModel.addRow(new Object[]{p.getPetId(), p.getPetName(), p.getSpecies(), p.getBreed(), p.getAge(), p.getGender(), p.getOwnerId()});
        for (Appointment a : appointmentService.getAllAppointments()) {
            appModel.addRow(new Object[]{a.getAppointmentId(), a.getPetId(), a.getOwnerId(), a.getDoctorName(), a.getDate(), a.getTime(), a.getReason(), a.getStatus()});
            dashAppModel.addRow(new Object[]{a.getAppointmentId(), a.getPetId(), a.getDoctorName(), a.getDate(), a.getStatus()});
        }
        for (Vaccination v : vaccinationService.getAllVaccinations()) {
            Object[] r = {v.getVaccineId(), v.getPetId(), v.getVaccineName(), v.getVaccinationDate(), v.getNextDueDate()};
            vacModel.addRow(r); dashVacModel.addRow(r);
        }
    }

    private JPanel buildModule(String[] labels, JComponent[] inputs, JButton[] buttons, String tableTitle, JTable table) {
        JPanel panel = new JPanel(new BorderLayout(16, 0)); panel.setOpaque(false);
        JPanel formCard = cardBox(new BorderLayout(0, 12), 14); formCard.setPreferredSize(new Dimension(320, 0));
        JPanel fields = new JPanel(new GridLayout(labels.length * 2, 1, 0, 4)); fields.setOpaque(false);
        for (int i = 0; i < labels.length; i++) {
            JLabel l = new JLabel(labels[i]); l.setFont(new Font("Segoe UI", Font.BOLD, 12)); l.setForeground(TEXT_DARK);
            inputs[i].setFont(FONT_UI); fields.add(l); fields.add(inputs[i]);
        }
        JPanel btnGrid = new JPanel(new GridLayout(0, 2, 8, 8)); btnGrid.setOpaque(false);
        for (JButton b : buttons) btnGrid.add(b);
        formCard.add(new JScrollPane(fields), BorderLayout.CENTER); formCard.add(btnGrid, BorderLayout.SOUTH);
        panel.add(formCard, BorderLayout.WEST); panel.add(wrapTable(tableTitle, table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel statCard(String title, JLabel count, Color accent) {
        JPanel card = cardBox(new BorderLayout(0, 6), 14);
        card.setBorder(new CompoundBorder(new MatteBorder(4, 0, 0, 0, accent), new EmptyBorder(12, 14, 12, 14)));
        JLabel t = new JLabel(title); t.setFont(FONT_BOLD); t.setForeground(TEXT_MUTED);
        count.setFont(new Font("Segoe UI", Font.BOLD, 28)); count.setForeground(NAVY_DARK);
        card.add(t, BorderLayout.NORTH); card.add(count, BorderLayout.CENTER); return card;
    }
    private JPanel wrapTable(String title, JTable table) {
        JPanel card = cardBox(new BorderLayout(0, 10), 14);
        JLabel l = new JLabel(title); l.setFont(FONT_BOLD); l.setForeground(NAVY_DARK);
        card.add(l, BorderLayout.NORTH); card.add(new JScrollPane(table), BorderLayout.CENTER); return card;
    }
    private static JPanel cardBox(LayoutManager lm, int pad) {
        JPanel p = new JPanel(lm); p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(new LineBorder(BORDER_GRAY, 1), new EmptyBorder(pad, pad, pad, pad))); return p;
    }
    private static JTextField field() {
        JTextField f = new JTextField(); f.setFont(FONT_UI);
        f.setBorder(new CompoundBorder(new LineBorder(BORDER_GRAY, 1), new EmptyBorder(5, 8, 5, 8))); return f;
    }
    private static JButton styledBtn(String text, Color bg, int align) {
        JButton b = new JButton(text); b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setBackground(bg); b.setForeground(Color.WHITE); b.setFocusPainted(false); b.setBorderPainted(false);
        b.setOpaque(true); b.setHorizontalAlignment(align); b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(9, 12, 9, 12)); return b;
    }
    private static JButton btn(String text, Color bg, Runnable action) {
        JButton b = styledBtn(text, bg, SwingConstants.CENTER); b.addActionListener(e -> action.run()); return b;
    }
    private static DefaultTableModel tableModel(String... cols) {
        return new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
    }
    private static JTable styledTable(DefaultTableModel m) {
        JTable t = new JTable(m); t.setFont(FONT_UI); t.setRowHeight(28); t.setGridColor(BORDER_GRAY);
        t.setSelectionBackground(new Color(219, 234, 254)); t.setSelectionForeground(NAVY_DARK);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.getTableHeader().setBackground(NAVY_SIDEBAR); t.getTableHeader().setForeground(Color.WHITE); return t;
    }

    private static void bindSelection(JTable t, DefaultTableModel m, JTextField[] fs, JComboBox<String> cmb, int cmbCol) {
        t.getSelectionModel().addListSelectionListener(e -> {
            int r = t.getSelectedRow();
            if (r >= 0) { for (int i = 0; i < fs.length; i++) fs[i].setText(m.getValueAt(r, i).toString()); if (cmb != null) cmb.setSelectedItem(m.getValueAt(r, cmbCol).toString()); }
        });
    }

    private static String val(JTextField f) { return f.getText().trim(); }
    private static boolean anyEmpty(JTextField... fs) { for (JTextField f : fs) if (val(f).isEmpty()) return true; return false; }
    private static boolean isIsoDate(String s) { try { LocalDate.parse(s); return true; } catch (DateTimeParseException e) { return false; } }
    private static void setTexts(JTextField[] fs, String... vals) { for (int i = 0; i < fs.length; i++) fs[i].setText(vals[i]); }
    private static void clear(JTable t, JTextField... fs) { for (JTextField f : fs) f.setText(""); t.clearSelection(); }
    private static void selectRow(JTable t, String id) { for (int r = 0; r < t.getRowCount(); r++) if (id.equalsIgnoreCase(t.getValueAt(r, 0).toString())) { t.setRowSelectionInterval(r, r); break; } }
    private void msg(String m) { JOptionPane.showMessageDialog(this, m, "Success", JOptionPane.INFORMATION_MESSAGE); }
    private void err(String m) { JOptionPane.showMessageDialog(this, m, "Validation Error", JOptionPane.ERROR_MESSAGE); }

    private static class StatusBadgeRenderer extends DefaultTableCellRenderer {
        @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
            Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
            String s = v == null ? "" : v.toString();
            setHorizontalAlignment(CENTER); setFont(new Font("Segoe UI", Font.BOLD, 12));
            if (!sel) {
                setBackground("Completed".equalsIgnoreCase(s) ? new Color(220, 252, 231) : "Cancelled".equalsIgnoreCase(s) ? new Color(254, 226, 226) : new Color(254, 243, 199));
                setForeground("Completed".equalsIgnoreCase(s) ? ACCENT_GREEN : "Cancelled".equalsIgnoreCase(s) ? DANGER_RED : new Color(180, 83, 9));
            }
            return comp;
        }
    }
}
