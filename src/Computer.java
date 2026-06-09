public class Computer extends Asset {
    private String ram;
    private String cpu;

    public Computer(String assetCode, String name, double purchasePrice, String ram, String cpu) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.8;
    }

    @Override
    public String toString() {
        return "[Computer] " + super.toString() + ", RAM: " + ram + ", CPU: " + cpu + ", Giá hiện tại: " + getMarketValue();
    }
}
