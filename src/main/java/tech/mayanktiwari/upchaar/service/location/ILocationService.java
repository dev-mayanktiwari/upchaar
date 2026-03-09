package tech.mayanktiwari.upchaar.service.location;

import java.util.List;


public interface ILocationService {

    List<String> getStates();
    List<String> getCities(String state);

}
