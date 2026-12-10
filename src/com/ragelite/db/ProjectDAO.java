package com.ragelite.db;

import com.ragelite.model.Project;
import com.ragelite.service.CrudOperations;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO implements CrudOperations<Project> {

    @Override
    public void add(Project project) throws Exception {
        String sql = "INSERT INTO projects (title, description, status, owner_id, created_at) VALUES (?, ?, ?, ?, datetime('now'))";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, project.getTitle());
            ps.setString(2, project.getDescription());
            ps.setString(3, project.getStatus());
            ps.setInt(4, project.getOwnerId());
            ps.executeUpdate();
        }
    }

    @Override
    public void update(Project project) throws Exception {
        String sql = "UPDATE projects SET title=?, description=?, status=? WHERE project_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, project.getTitle());
            ps.setString(2, project.getDescription());
            ps.setString(3, project.getStatus());
            ps.setInt(4, project.getProjectId());
            ps.executeUpdate();
        }
    }

    @Override
    public void delete(int id) throws Exception {
        String sql = "DELETE FROM projects WHERE project_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public Project getById(int id) throws Exception {
        String sql = "SELECT * FROM projects WHERE project_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return buildProject(rs);
            }
        }
        return null;
    }

    public List<Project> getAllProjects() throws Exception {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT * FROM projects ORDER BY project_id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) projects.add(buildProject(rs));
        }
        return projects;
    }

    private Project buildProject(ResultSet rs) throws SQLException {
        return new Project(
            rs.getInt("project_id"), rs.getString("title"), rs.getString("description"),
            rs.getString("status"), rs.getInt("owner_id"), rs.getString("created_at")
        );
    }
}
