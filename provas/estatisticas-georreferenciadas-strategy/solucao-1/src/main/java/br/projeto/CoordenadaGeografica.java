package br.projeto;

public final class CoordenadaGeografica {

    private final double latitude;
    private final double longitude;

    public CoordenadaGeografica(double latitude, double longitude) {
        validarLatitude(latitude);
        validarLongitude(longitude);

        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    private void validarLatitude(double latitude) {
        if (latitude < -90.0 || latitude > 90.0) {
            throw new IllegalArgumentException("A latitude deve estar entre -90 e 90 graus.");
        }
    }

    private void validarLongitude(double longitude) {
        if (longitude < -180.0 || longitude > 180.0) {
            throw new IllegalArgumentException("A longitude deve estar entre -180 e 180 graus.");
        }
    }
}
