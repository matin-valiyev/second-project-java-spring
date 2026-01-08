package pl.edu.vistula.second_project_java_spring.product.api.request;

public class UpdateProductRequest {
    private String name;

    public UpdateProductRequest() {
    }

    public UpdateProductRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}