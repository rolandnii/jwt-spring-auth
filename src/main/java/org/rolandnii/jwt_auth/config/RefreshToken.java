package org.rolandnii.jwt_auth.config;

import java.time.temporal.ChronoUnit;


public class RefreshToken {

    private long duration;
    private ChronoUnit unit;

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public ChronoUnit getUnit() {
        return unit;
    }

    public void setUnit(ChronoUnit unit) {
        this.unit = unit;
    }
}
