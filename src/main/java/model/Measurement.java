package model;

public class Measurement {

    private Integer id;
    private long timestamp;
    private double valor;
    private Integer assetId;

    public Measurement() {
    }

    public Measurement(Integer id, long timestamp, double valor, Integer assetId) {
        this.id = id;
        this.timestamp = timestamp;
        this.valor = valor;
        this.assetId = assetId;
    }

    public Integer getId() { return id; }
    public long getTimestamp() { return timestamp; }
    public double getValor() { return valor; }
    public Integer getAssetId() { return assetId; }

}










}