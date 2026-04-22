package internal.config;

public class ConfigProvider {

    public static Config getConfig(){
        String  base_Url = System.getenv("BASE_URL");
        String token = System.getenv("TOKEN");

        if (base_Url.isBlank() || base_Url == null){
            throw new IllegalStateException("Base_URL не установлен");
        }

        if(token == null || token.isBlank()){
            throw new IllegalStateException("Token не устанволен");
        }

        return new Config(base_Url,token);

    }
}
