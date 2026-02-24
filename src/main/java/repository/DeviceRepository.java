package repository;

import model.Device;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class DeviceRepository {

    private Map<Integer, Device> devices = new HashMap<>();

    public DeviceRepository() {
        Device d = new Device(
                1, "Temp_Reactor", "TMP-AX34-7789",
                "sensor de temperatura",
                300, -100,
                1000, 10,
                "celsius", "Planta A", "Activo"
        );
        devices.put(1, d);
    }

    public void save(Device device) {
        devices.put(device.getId(), device);
    }

    public Device findById(Integer id) {
        return devices.get(id);
    }

    public Collection<Device> findAll() {
        return devices.values();
    }
}