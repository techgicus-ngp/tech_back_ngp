package com.nagpurproperty.NagpurProperty.tracking;

import com.nagpurproperty.NagpurProperty.Entity.LocationPoint;

import java.util.List;

public class PolylineEncoder {

    public static String encode(List<LocationPoint> points) {
        if (points == null || points.isEmpty()) return "";

        StringBuilder sb = new StringBuilder();
        long lastLat = 0, lastLng = 0;

        for (LocationPoint p : points) {
            long lat = Math.round(p.getLat() * 1e5);
            long lng = Math.round(p.getLng() * 1e5);
            encodeValue(lat - lastLat, sb);
            encodeValue(lng - lastLng, sb);
            lastLat = lat;
            lastLng = lng;
        }
        return sb.toString();
    }


    private static void encodeValue(long v, StringBuilder sb) {
        v = v < 0 ? ~(v << 1) : (v << 1);
        while (v >= 0x20) {
            sb.append((char) ((0x20 | (int) (v & 0x1f)) + 63));
            v >>= 5;
        }
        sb.append((char) ((int) v + 63));
    }


}
