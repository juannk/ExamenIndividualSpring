package repository;

import model.Measurement;
import java.util.ArrayList;
import java.util.List;

public class MeasurementRepository {

    private List<Measurement> measurements = new ArrayList<>();

    public MeasurementRepository() {
        measurements.add(new Measurement(1, 1000, 50, 1));
        measurements.add(new Measurement(2, 2000, 55, 1));
    }

    public void save(Measurement measurement) {
        measurements.add(measurement);
    }

    public List<Measurement> findByAssetId(Integer assetId) {
        List<Measurement> result = new ArrayList<>();
        for (Measurement m : measurements) {
            if (m.getAssetId().equals(assetId)) {
                result.add(m);
            }
        }
        return result;
    }

    public List<Measurement> findAll() {
        return measurements;
    }
}