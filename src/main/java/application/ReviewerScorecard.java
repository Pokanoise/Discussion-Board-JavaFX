package application;

import java.util.HashMap;
import java.util.Map;

public class ReviewerScorecard {

    // Store parameters and their values
    private Map<String, Integer> parameters = new HashMap<>();

    public ReviewerScorecard() {
        // Default parameters (add more if needed)
        parameters.put("review_quality", 3);
        parameters.put("feedback_helpfulness", 3);
        parameters.put("clarity", 3);
    }

    // Return all parameters
    public Map<String, Integer> getAllParameters() {
        return parameters;
    }

    // Set the value for a parameter
    public void setParameter(String name, int value) {
        parameters.put(name, value);
    }

    // Get the value for a parameter
    public Integer getParameter(String name) {
        return parameters.get(name);
    }

    // Simulate permission checking: only "instructor" allowed (throws if not)
    public void setParameterAsOtherUser(String user, String param, int value) {
        if (!"instructor".equals(user)) {
            throw new SecurityException("Only instructors may modify the scorecard.");
        }
        parameters.put(param, value);
    }
}
