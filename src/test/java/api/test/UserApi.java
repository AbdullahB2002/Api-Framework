package api.test;

import org.testng.annotations.Test;
import org.testng.Assert;
import api.base.BaseClass;
import io.restassured.response.Response;

public class UserApi extends BaseClass {

    @Test
    public void getUserProfile() {
        Response response = get("/get");
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println(response.getBody().asString());
    }

    @Test
    public void createUser() {
        String requestBody = "{ \"name\":\"John\", \"email\":\"john@example.com\" }";
        Response response = post("/post", requestBody); 
        Assert.assertEquals(response.getStatusCode(), 200); 
        System.out.println(response.getBody().asString());
    }

    @Test
    public void updateUser() {
        String requestBody = "{ \"name\":\"John Updated\" }";
        Response response = put("/put", requestBody); 
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println(response.getBody().asString());
    }

    @Test
    public void deleteUser() {
        Response response = delete("/delete"); 
        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println(response.getBody().asString());
    }
}
