/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.inventory.UI;

import com.inventory.DAO.UserDAO;
import com.inventory.DTO.UserDTO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;

/**
 *
 * @author asjad
 */
public class Dashboard extends javax.swing.JFrame {

    CardLayout layout;
    String userSelect;
    String username;
    UserDTO userDTO;
    LocalDateTime outTime;

    // Components
    private JPanel mainPanel;
    private JPanel navPanel;
    private JPanel displayPanel;
    private JPanel headerPanel;
    private JLabel nameLabel;
    private JButton logoutButton;

    // Nav Buttons
    private JButton homeButton;
    private JButton prodButton;
    private JButton stockButton;
    private JButton custButton;
    private JButton suppButton;
    private JButton salesButton;
    private JButton purchaseButton;
    private JButton usersButton;
    private JButton logsButton;

    public Dashboard(String username, String userType, UserDTO userDTO) {
        this.username = username;
        this.userSelect = userType;
        this.userDTO = userDTO;

        initComponents();

        if ("EMPLOYEE".equalsIgnoreCase(userType))
            notForEmployee();

        currentUserSession();

        // Default page
        addHomePage();

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                outTime = LocalDateTime.now();
                userDTO.setOutTime(String.valueOf(outTime));
                userDTO.setUsername(username);
                new UserDAO().addUserLogin(userDTO);
                super.windowClosing(e);
            }
        });

        setTitle("Inventory Manager");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximize by default
        setVisible(true);
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new BorderLayout());

        // Header
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(44, 62, 80));
        headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel titleLabel = new JLabel("INVENTORY MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        userPanel.setOpaque(false);

        nameLabel = new JLabel("User: ");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameLabel.setForeground(Color.WHITE);
        userPanel.add(nameLabel);

        logoutButton = new JButton("Sign out");
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(evt -> logoutButtonActionPerformed(evt));
        userPanel.add(logoutButton);

        headerPanel.add(userPanel, BorderLayout.EAST);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Sidebar (Nav Panel)
        navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBackground(new Color(52, 73, 94));
        navPanel.setPreferredSize(new Dimension(200, 0));

        // Create Buttons
        homeButton = createNavButton("Home");
        homeButton.addActionListener(evt -> addHomePage());
        navPanel.add(homeButton);

        prodButton = createNavButton("Products");
        prodButton.addActionListener(evt -> addProdPage());
        navPanel.add(prodButton);

        stockButton = createNavButton("Current Stock");
        stockButton.addActionListener(evt -> addStockPage());
        navPanel.add(stockButton);

        custButton = createNavButton("Customers");
        custButton.addActionListener(evt -> addCustPage());
        navPanel.add(custButton);

        suppButton = createNavButton("Suppliers");
        suppButton.addActionListener(evt -> addSuppPage());
        navPanel.add(suppButton);

        salesButton = createNavButton("Sales");
        salesButton.addActionListener(evt -> addSalesPage());
        navPanel.add(salesButton);

        purchaseButton = createNavButton("Purchase");
        purchaseButton.addActionListener(evt -> addPurchasePage());
        navPanel.add(purchaseButton);

        usersButton = createNavButton("Users");
        usersButton.addActionListener(evt -> addUsersPage());
        navPanel.add(usersButton);

        logsButton = createNavButton("User Logs");
        logsButton.addActionListener(evt -> addLogsPage());
        navPanel.add(logsButton);

        // Add glue to push everything up
        navPanel.add(Box.createVerticalGlue());

        mainPanel.add(navPanel, BorderLayout.WEST);

        // Display Panel
        layout = new CardLayout();
        displayPanel = new JPanel(layout);
        displayPanel.add("Home", new HomePage(username));
        displayPanel.add("Users", new UsersPage());
        displayPanel.add("Customers", new CustomerPage());
        displayPanel.add("Products", new ProductPage(username, this));
        displayPanel.add("Suppliers", new SupplierPage());
        displayPanel.add("Current Stock", new CurrentStockPage(username));
        displayPanel.add("Sales", new SalesPage(username, this));
        displayPanel.add("Purchase", new PurchasePage(this));
        displayPanel.add("Logs", new UserLogsPage());

        mainPanel.add(displayPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
        pack();
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(52, 73, 94));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(44, 62, 80));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 73, 94));
            }
        });

        return btn;
    }

    // Methods to display different sections in the mainframe
    public void addHomePage() {
        layout.show(displayPanel, "Home");
    }

    public void addUsersPage() {
        layout.show(displayPanel, "Users");
    }

    public void addCustPage() {
        layout.show(displayPanel, "Customers");
    }

    public void addProdPage() {
        layout.show(displayPanel, "Products");
    }

    public void addSuppPage() {
        layout.show(displayPanel, "Suppliers");
    }

    public void addStockPage() {
        layout.show(displayPanel, "Current Stock");
    }

    public void addSalesPage() {
        layout.show(displayPanel, "Sales");
    }

    public void addPurchasePage() {
        layout.show(displayPanel, "Purchase");
    }

    public void addLogsPage() {
        layout.show(displayPanel, "Logs");
    }

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {
        int opt = JOptionPane.showConfirmDialog(
                null,
                "<html>Are you sure you want to logout?<br>You will have to login again.<html>",
                "Confirmation",
                JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            outTime = LocalDateTime.now();
            userDTO.setOutTime(String.valueOf(outTime));
            userDTO.setUsername(username);
            new UserDAO().addUserLogin(userDTO);
            dispose();
            LoginPage logPage = new LoginPage();
            logPage.setVisible(true);
        }
    }

    public void currentUserSession() {
        UserDTO userDTO = new UserDTO();
        new UserDAO().getFullName(userDTO, username);
        nameLabel.setText("User: " + userDTO.getFullName() + " (" + userSelect + ")");
    }

    public void notForEmployee() {
        // Remove buttons from navPanel
        navPanel.remove(usersButton);
        navPanel.remove(logsButton);
        navPanel.revalidate();
        navPanel.repaint();
    }
}
