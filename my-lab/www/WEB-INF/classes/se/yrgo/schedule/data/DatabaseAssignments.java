package se.yrgo.schedule.data;

import se.yrgo.schedule.AccessException;
import se.yrgo.schedule.model.Assignment;
import se.yrgo.schedule.model.School;
import se.yrgo.schedule.model.Substitute;

import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseAssignments implements Assignments {

    private static final String BASE_SELECT =
            "SELECT day, name, school_name, address FROM schedule " +
                    "JOIN substitute ON schedule.substitute_id = substitute.substitute_id " +
                    "JOIN school ON schedule.school_id = school.school_id";

    private DBHelper db;

    public DatabaseAssignments() {
        db = new DBHelper();
    }

    private Assignment createAssignmentFromResultSet(ResultSet rs) throws SQLException {
        Substitute sub = new Substitute(rs.getString("name"));
        School sch = new School(rs.getString("school_name"), rs.getString("address"));
        return new Assignment(sub, rs.getString("day"), sch);
    }

    public List<Assignment> all() throws AccessException {
        List<Assignment> result = new ArrayList<>();
        try (ResultSet rs = db.fetch(BASE_SELECT)) {
            while (rs.next()) {
                result.add(createAssignmentFromResultSet(rs));
            }
            return result;
        } catch (SQLException sqle) {
            throw new AccessException("Problem fetching all assignments", sqle);
        }
    }

    public List<Assignment> forTeacher(String teacherId) throws AccessException {
        List<Assignment> result = new ArrayList<>();
        String sql = BASE_SELECT + " WHERE substitute.substitute_id = " + teacherId;
        try (ResultSet rs = db.fetch(sql)) {
            while (rs.next()) {
                result.add(createAssignmentFromResultSet(rs));
            }
            return result;
        } catch (SQLException sqle) {
            throw new AccessException("Problem fetching assignments for teacher", sqle);
        }
    }

    public List<Assignment> at(String date) throws AccessException {
        List<Assignment> result = new ArrayList<>();
        String sql = BASE_SELECT + " WHERE schedule.day LIKE '" + date + "%'";
        try (ResultSet rs = db.fetch(sql)) {
            while (rs.next()) {
                result.add(createAssignmentFromResultSet(rs));
            }
            return result;
        } catch (SQLException sqle) {
            throw new AccessException("Problem fetching assignments at date", sqle);
        }
    }

    public List<Assignment> forTeacherAt(String teacherId, String date) throws AccessException {
        List<Assignment> result = new ArrayList<>();
        String sql = BASE_SELECT + " WHERE substitute.substitute_id = " + teacherId +
                " AND schedule.day LIKE '" + date + "%'";
        try (ResultSet rs = db.fetch(sql)) {
            while (rs.next()) {
                result.add(createAssignmentFromResultSet(rs));
            }
            return result;
        } catch (SQLException sqle) {
            throw new AccessException("Problem fetching assignments for teacher at date", sqle);
        }
    }
}
