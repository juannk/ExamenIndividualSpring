package service;

import model.Device;
import model.Measurement;
import repository.DeviceRepository;
import repository.MeasurementRepository;

import java.util.List;

public class MeasurementService {

    private MeasurementRepository measurementRepository;
    private DeviceRepository deviceRepository;

    public MeasurementService(MeasurementRepository measurementRepository,
                              DeviceRepository deviceRepository) {
        this.measurementRepository = measurementRepository;
        this.deviceRepository = deviceRepository;
    }

    public void registerMeasurement(Measurement measurement) {

        Device device = deviceRepository.findById(measurement.getAssetId());
        if (device == null) {
            throw new IllegalArgumentException("DEVICE_NOT_FOUND");
        }

        if (measurement.getValor() < device.getMinValue()
                || measurement.getValor() > device.getMaxValue()) {
            throw new IllegalArgumentException("OUT_OF_RANGE");
        }

        List<Measurement> list =
                measurementRepository.findByAssetId(measurement.getAssetId());

        for (Measurement m : list) {
            if (m.getTimestamp() == measurement.getTimestamp()) {
                throw new IllegalArgumentException("DUPLICATE_TIMESTAMP");
            }
        }

        if (!list.isEmpty()) {
            Measurement last = list.get(list.size() - 1);
            long diff = Math.abs(measurement.getTimestamp() - last.getTimestamp());
            long min = device.getSamplingPeriod() - device.getTimeTolerance();
            long max = device.getSamplingPeriod() + device.getTimeTolerance();
            if (diff < min || diff > max) {
                throw new IllegalArgumentException("INVALID_TIME_DIFF");
            }
        }

        measurementRepository.save(measurement);
    }

    public List<Measurement> getAll() {
        return measurementRepository.findAll();
    }
}