package com.ragelite.ui;

import com.ragelite.db.ProjectDAO;
import com.ragelite.model.Project;
import com.ragelite.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProjectsFrame extends JFrame {

    private final ProjectDAO projectDAO = new ProjectDAO();
    private final User currentUser;
    private final DefaultListModel<Project> listModel = new DefaultListModel<>();
    private final JList<Project> projectList = new JList<>(listModel);

    private final JTextField titleField = new JTextField(20);
    private final JTextArea descArea = new JTextArea(3, 20);
    private final JComboBox<String> statusBox = new JComboBox<>(new String[]{"PLANNING", "IN_PROGRESS", "COMPLETED"});

    public ProjectsFrame(User currentUser) {
        this.currentUser = currentUser;
        setTitle("Research Projects");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(new JScrollPane(projectList), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        formPanel.add(titleField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(descArea), gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1;
        formPanel.add(statusBox, gbc);

        JButton addButton = new JButton("Add Project");
        JButton deleteButton = new JButton("Delete Selected");
        JButton backButton = new JButton("Back");

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(addButton, gbc);
        gbc.gridx = 1;
        formPanel.add(deleteButton, gbc);

        add(formPanel, BorderLayout.SOUTH);

        JPanel topPanel = new JPanel();
        topPanel.add(backButton);
        add(topPanel, BorderLayout.NORTH);

        addButton.addActionListener(e -> addProject());
        deleteButton.addActionListener(e -> deleteSelected());
        backButton.addActionListener(e -> dispose());

        loadProjects();
    }

    private void loadProjects() {
        listModel.clear();
        try {
            List<Project> projects = projectDAO.getAllProjects();
            for (Project p : projects) {
                listModel.addElement(p);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load projects: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addProject() {
        String title = titleField.getText().trim();
        String description = descArea.getText().trim();
        String status = (String) statusBox.getSelectedItem();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Project project = new Project(title, description, status, currentUser.getUserId());
            projectDAO.add(project);
            titleField.setText("");
            descArea.setText("");
            loadProjects();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to add project: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelected() {
        Project selected = projectList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a project to delete.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            projectDAO.delete(selected.getProjectId());
            loadProjects();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to delete project: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
