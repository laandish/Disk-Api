package internal.client;

import internal.config.Config;
import internal.config.ConfigProvider;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import jdk.jfr.ContentType;

public class BaseClient {

    protected RequestSpecification baseRequest(){
        Config config = ConfigProvider.getConfig();

return RestAssured.given()
        .baseUri(config.getBaseURL())
        .header("Authorization","Bearer" + config.getToken())
        .contentType(ContentType.JSON);

    }

}
