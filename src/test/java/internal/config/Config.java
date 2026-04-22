package internal.config;

import lombok.Getter;

public class Config {
    @Getter
    private final String baseURL;
    @Getter
    private final String token;

    public Config(String baseURL,String token){
        this.baseURL = baseURL;
        this.token = token;
    }

}
