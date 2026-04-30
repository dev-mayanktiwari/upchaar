package tech.mayanktiwari.upchaar.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.mayanktiwari.upchaar.common.response.GenericApiResponse;
import tech.mayanktiwari.upchaar.service.location.JsonLocationProvider;

import java.util.List;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.STATE;
import static tech.mayanktiwari.upchaar.common.response.ResponseBuilder.buildSuccessResponse;


@RestController
@RequestMapping("/api/v1/helper")
@RequiredArgsConstructor
public class HelperController {

    JsonLocationProvider jsonLocationProvider;

    @GetMapping("/location/states")
    public ResponseEntity<GenericApiResponse<List<String>>> getStates() {
        return buildSuccessResponse("states fetched", jsonLocationProvider.getStates());

    }

    @GetMapping("/location/{" + STATE + "}/city")
    public ResponseEntity<GenericApiResponse<List<String>>> getCities(@PathVariable(STATE) String stateName) {
        return buildSuccessResponse("states fetched", jsonLocationProvider.getCities(stateName));
    }
}
