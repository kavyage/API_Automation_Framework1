package stepDefinitions;

import io.cucumber.java.en.Given;
import serenitysteps.CommonSteps;

public class CommonStepsDefinitions extends CommonSteps {

//    @Shared
//    StepData stepData;
//
//    @Given("{string} User do have valid account with {string} {string} and {string} in account service hosted on {string}.")
//    public void userDoHaveValidAccountWithAndInAccountServiceHostedOn(String userType, String username, String clientId, String password, String baseuri) {
//        UserDto userDto = new UserDto(username,password);
//        CommonSteps.getUserMap().put(userType,userDto);
////        stepData.request = makeRequestHeader(clientId, username, password, baseuri);
//        stepData.request = makeRequestHeader(clientId, userDto, baseuri);
//    }

    @Given("User authenticate {string} with {string} and {string} in account service.")
    public void userDoHaveValidAccountWithAndInAccountServiceHostedOn(String clientId, String username, String password) {
        CommonSteps.getUserAuthToken(clientId, username, password);
    }

}
