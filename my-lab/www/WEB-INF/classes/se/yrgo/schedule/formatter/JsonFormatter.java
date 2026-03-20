package se.yrgo.schedule.formatter;

import org.json.JSONArray;
import org.json.JSONObject;
import se.yrgo.schedule.model.Assignment;

import java.util.List;

public class JsonFormatter implements Formatter {

    @Override
    public String format(List<Assignment> assignments) {
        if (assignments.isEmpty()) {
            return "[]";
        } else {
            JSONArray jsonArray = new JSONArray();
            for (Assignment assignment : assignments) {
                jsonArray.put(JSONAssignment(assignment));
            }
            return jsonArray.toString(2);
        }
    }

    /**
     * Skapar ett JSON-objekt från en assignment enligt lärarens pseudokod.
     */
    private JSONObject JSONAssignment(Assignment assignment) {
        JSONObject jsonAssignment = new JSONObject();

        jsonAssignment.put("date", assignment.date());

        JSONObject jsonSubstitute = new JSONObject();
        jsonSubstitute.put("name", assignment.teacher().name());

        jsonAssignment.put("substitute", jsonSubstitute);

        JSONObject jsonSchool = new JSONObject();
        jsonSchool.put("school_name", assignment.school().name());
        jsonSchool.put("address", assignment.school().address());

        jsonAssignment.put("school", jsonSchool);

        return jsonAssignment;
    }
}
