package model;

public class Device {

    private Integer id;
    private String name;
    private String serialNumber;
    private String type;
    private double maxValue;
    private double minValue;
    private long samplingPeriod;
    private long timeTolerance;
    private String unit;
    private String Ubicación;
    private String Estate;

    public Device() {
    }

    public Device(Integer id, String name, String serialNumber, String type,
                  double maxValue, double minValue, long samplingPeriod,
                  long timeTolerance, String unit, String Ubicación, String Estate) {
        this.id = id;
        this.name = name;
        this.serialNumber = serialNumber;
        this.serialNumber = serialNumber;
        this.type = type;
        this.maxValue = maxValue;
        this.minValue = minValue;
        this.samplingPeriod = samplingPeriod;
        this.timeTolerance = timeTolerance;
        this.unit = unit;
        this.Ubicación = Ubicación;
        this.Estate = Estate;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getSerialNumber() { return serialNumber; }
    public String getType() { return type; }
    public double getMaxValue() { return maxValue; }
    public double getMinValue() { return minValue; }
    public long getSamplingPeriod() { return samplingPeriod; }
    public long getTimeTolerance() { return timeTolerance; }
    public String getUnit() { return unit; }
    public String getUbicación() { return Ubicación; }
    public String getEstate() { return Estate; }
}