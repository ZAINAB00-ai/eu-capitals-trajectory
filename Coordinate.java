public class Coordinate {

    private double latitude;
    private double longitude;

    public Coordinate(double lat, double lon){
        if(lat > 90 || lat < -90){
            throw new IllegalArgumentException("Latitude range is [-90, 90], but found " + lat);
        }
        if(lon > 180 || lon < -180){
            throw new IllegalArgumentException("Longitude range is [-180, 180], but found " + lon);
        }

        latitude = lat;
        longitude = lon;
    }

    public double getLatitude(){ return latitude; }
    public double getLongitude(){ return longitude; }

    @Override
    public String toString() {
        String ns = latitude >= 0 ? "N" : "S";
        String ew = longitude >= 0 ? "E" : "W";

        return String.format("%.4f° %s, %.4f° %s",
                Math.abs(latitude), ns,
                Math.abs(longitude), ew);
    }

    private int sign(double deg){
        return deg >= 0 ? 1 : -1;
    }

    private String sexagecimalDegrees(double deg) {
        double abs = Math.abs(deg);

        int degrees = (int) abs;
        double remainder = abs - degrees;

        int minutes = (int)(remainder * 60);
        double secondsRaw = (remainder * 60 - minutes) * 60;
        int seconds = (int)Math.round(secondsRaw);

        // Fix for 60 seconds/minutes
        if (seconds == 60) {
            seconds = 0;
            minutes++;
        }
        if (minutes == 60) {
            minutes = 0;
            degrees++;
        }

        return degrees + "° " + minutes + "’ " + seconds + "\"";
    }

    public String toSexagecimal() {
        String lat = sexagecimalDegrees(latitude);
        String lon = sexagecimalDegrees(longitude);

        String ns = latitude >= 0 ? "N" : "S";
        String ew = longitude >= 0 ? "E" : "W";

        return lat + " " + ns + ", " + lon + " " + ew;
    }

    private double haversine(double angle){
        return Math.pow(Math.sin(angle / 2.0), 2.0);
    }

    public double distanceTo(Coordinate that){
        double earthRadius = 6371.01; // km

        double dLat = Math.toRadians(that.latitude - this.latitude);
        double dLon = Math.toRadians(that.longitude - this.longitude);

        double a = haversine(dLat)
                 + Math.cos(Math.toRadians(this.latitude))
                 * Math.cos(Math.toRadians(that.latitude))
                 * haversine(dLon);

        double c = 2.0 * Math.atan2(Math.sqrt(a), Math.sqrt(1.0 - a));

        return earthRadius * c;
    }

    public static void main(String[] args){
        Coordinate c1 = new Coordinate(56.6744, 12.8578);
        Coordinate c2 = new Coordinate(56.0465, 12.6945);

        System.out.println("Halmstad is at " + c1.toString() + " or " + c1.toSexagecimal());
        System.out.println("Helsingborg is at " + c2.toString() + " or " + c2.toSexagecimal());
        System.out.println("The distance between them is " + c1.distanceTo(c2) + " km");
    }
}
