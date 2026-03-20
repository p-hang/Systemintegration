package se.yrgo.schedule.servlet;

import se.yrgo.schedule.AccessException;
import se.yrgo.schedule.data.Assignments;
import se.yrgo.schedule.data.AssignmentsFactory;
import se.yrgo.schedule.formatter.FormatterFactory;
import se.yrgo.schedule.model.Assignment;
import se.yrgo.schedule.formatter.Formatter;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * <p>Listens to requests on localhost:8080/v1/ and accepts the following parameters:
 * <ul>
 * <li> none - lists all schedules for all teachers </li>
 * <li> substitute_id - the ID for a substitute teacher you want to list the schedule for</li>
 * <li> day - the day (YYYY-mm-dd) you want to see the schedule for</li>
 * </ul>
 * <p>The substitute_id and day parameters can be combined or used alone.</p>
 */
public class ScheduleServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding(UTF_8.name());

        ParamParser parser = new ParamParser(request);
        response.setContentType(parser.contentType());
        response.setCharacterEncoding(UTF_8.name());
        PrintWriter out = response.getWriter();
        try {
            Assignments db = AssignmentsFactory.getAssignments();
            List<Assignment> assignments;
            try {
                assignments = switch (parser.type()) {
                    case ALL -> db.all();
                    case TEACHER_ID_AND_DAY -> db.forTeacherAt(parser.teacherId(), parser.day());
                    case DAY -> db.at(parser.day());
                    case TEACHER_ID -> db.forTeacher(parser.teacherId());
                };
            } catch (AccessException e) {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database error");
                return;
            }
            if (assignments.isEmpty() && (request.getParameter("substitute_id") != null || request.getParameter("day") != null)) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
            try {
                Formatter formatter = FormatterFactory.getFormatter(parser.format());
                String result = formatter.format(assignments);
                out.println(result);
            } catch (IllegalArgumentException e) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.println("<html><body><h1>Format Error</h1>");
                out.println("<p>Supported formats are xml and json.</p></body></html>");
            }
        } finally {
            out.close();
        }
    }
}
