package tech.mayanktiwari.upchaar.service.location;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.STATE_CITY_MAP;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

@Service
public class JsonLocationProvider implements ILocationService {

    private Map<String, List<String>> stateCityMap;

    @PostConstruct
    public void loadLocationData() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        InputStream inputStream = new ClassPathResource(STATE_CITY_MAP).getInputStream();
        stateCityMap = objectMapper.readValue(inputStream, new TypeReference<Map<String, List<String>>>() {});
    }

    @Override
    public List<String> getStates() {
        return stateCityMap.keySet().stream().sorted().toList();
    }

    @Override
    public List<String> getCities(String state) {
        return stateCityMap.getOrDefault(state, Collections.emptyList()).stream().sorted().toList();
    }
}
