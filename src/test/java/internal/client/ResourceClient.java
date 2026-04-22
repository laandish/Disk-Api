package internal.client;

import com.fasterxml.jackson.databind.ser.Serializers;
import internal.models.CreateResourceRequest;
import io.restassured.response.Response;

public class ResourceClient extends BaseClient {

public Response createResource(CreateResourceRequest request){
    return baseRequest()
            .body(request)
            .post("/resources");
}

public Response getResource(int resourceId){

}

}
