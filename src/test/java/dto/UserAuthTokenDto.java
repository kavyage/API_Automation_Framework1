package dto;

public class UserAuthTokenDto {
    private String userType;
    private String authToken;

    public UserAuthTokenDto(String userType, String authToken) {
        this.userType = userType;
        this.authToken = authToken;
    }
}
