package internal.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateResourceResponce {
    @Setter
    private String method;
    private String href;
    private boolean templated;

    public CreateResourceResponce() {

    }
}
