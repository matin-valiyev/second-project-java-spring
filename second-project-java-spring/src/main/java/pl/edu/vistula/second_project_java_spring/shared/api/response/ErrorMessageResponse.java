package pl.edu.vistula.second_project_java_spring.shared.api.response;

public class ErrorMessageResponse {
    private String message;

    public ErrorMessageResponse() {
    }

    public ErrorMessageResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}