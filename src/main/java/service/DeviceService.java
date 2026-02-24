package service;

import model.Device;
import repository.DeviceRepository;

public class DeviceService {

    private DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public void registerDevice(Device device) {
        if (device.getSerialNumber().length() > 20) {
            throw new IllegalArgumentException("SERIAL_LENGTH");
        }
        deviceRepository.save(device);
    }

    public Device getDevice(Integer id) {
        return deviceRepository.findById(id);
    }
}