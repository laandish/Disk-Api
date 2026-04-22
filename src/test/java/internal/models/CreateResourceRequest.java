package internal.models;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateResourceRequest {
    private String path;
    private String fields;

    public  CreateResourceRequest(String path,String fields) {
        this.path = path;
        this.fields = fields;

    }
}
