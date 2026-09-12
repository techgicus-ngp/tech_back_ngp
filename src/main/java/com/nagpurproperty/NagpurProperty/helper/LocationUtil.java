package com.nagpurproperty.NagpurProperty.helper;

import org.springframework.stereotype.Component;

@Component
public class LocationUtil {

    private static final double EARTH_RADIUS_METERS = 6_371_000.0;

    /**
     * Haversine formula — returns distance in metres between two GPS coordinates.
     */
    public double distanceInMeters(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_METERS * c;
    }

    /**
     * Returns true if the two points are within the given radius (metres).
     */
    public boolean isWithinRadius(double lat1, double lon1,
                                  double lat2, double lon2,
                                  double radiusMeters) {
        return distanceInMeters(lat1, lon1, lat2, lon2) <= radiusMeters;
    }
}
