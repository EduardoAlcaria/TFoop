package domain;

public enum Unit {
    Lux("LUX"),
    PERCENTAGE("%"),
    DEGREES("°C"),
    LITERS("L");

    public final String unit;

    Unit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }
}
