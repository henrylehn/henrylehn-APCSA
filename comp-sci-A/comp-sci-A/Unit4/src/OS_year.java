public class OS_year {
    public final int date;
    public final double windows;
    public final double macOS;
    public final double unknown;
    public final double linux;
    public final double chromeOS;
    public final double iOS;
    public final double android;
    public final double playstation;
    public final double other;

    public OS_year(int date, double windows, double macOS, double unknown, double linux, double chromeOS, double iOS, double android, double playstation, double other) {
        this.date = date;
        this.windows = windows;
        this.macOS = macOS;
        this.unknown = unknown;
        this.linux = linux;
        this.chromeOS = chromeOS;
        this.iOS = iOS;
        this.android = android;
        this.playstation = playstation;
        this.other = other;
    }

    public int getDate() {
        return date;
    }
}
