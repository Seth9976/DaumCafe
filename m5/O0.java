package M5;

public final class o0 extends p1 {
    public Double a;
    public Integer b;
    public Boolean c;
    public Integer d;
    public Long e;
    public Long f;

    @Override  // M5.p1
    public q1 build() {
        String s = this.b == null ? " batteryVelocity" : "";
        if(this.c == null) {
            s = s + " proximityOn";
        }
        if(this.d == null) {
            s = s + " orientation";
        }
        if(this.e == null) {
            s = s + " ramUsed";
        }
        if(this.f == null) {
            s = s + " diskUsed";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new p0(this.a, ((int)this.b), this.c.booleanValue(), ((int)this.d), ((long)this.e), ((long)this.f));
    }

    @Override  // M5.p1
    public p1 setBatteryLevel(Double double0) {
        this.a = double0;
        return this;
    }

    @Override  // M5.p1
    public p1 setBatteryVelocity(int v) {
        this.b = v;
        return this;
    }

    @Override  // M5.p1
    public p1 setDiskUsed(long v) {
        this.f = v;
        return this;
    }

    @Override  // M5.p1
    public p1 setOrientation(int v) {
        this.d = v;
        return this;
    }

    @Override  // M5.p1
    public p1 setProximityOn(boolean z) {
        this.c = Boolean.valueOf(z);
        return this;
    }

    @Override  // M5.p1
    public p1 setRamUsed(long v) {
        this.e = v;
        return this;
    }
}

