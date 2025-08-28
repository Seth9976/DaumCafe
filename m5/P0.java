package M5;

import B.e;

public final class p0 extends q1 {
    public final Double a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;

    public p0(Double double0, int v, boolean z, int v1, long v2, long v3) {
        super();
        this.a = double0;
        this.b = v;
        this.c = z;
        this.d = v1;
        this.e = v2;
        this.f = v3;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof q1) {
            Double double0 = this.a;
            if(double0 != null) {
                if(double0.equals(((q1)object0).getBatteryLevel())) {
                label_8:
                    int v = ((q1)object0).getBatteryVelocity();
                    if(this.b == v) {
                        boolean z = ((q1)object0).isProximityOn();
                        if(this.c == z) {
                            int v1 = ((q1)object0).getOrientation();
                            if(this.d == v1) {
                                long v2 = ((q1)object0).getRamUsed();
                                if(this.e == v2) {
                                    long v3 = ((q1)object0).getDiskUsed();
                                    return this.f == v3;
                                }
                            }
                        }
                    }
                }
            }
            else if(((q1)object0).getBatteryLevel() == null) {
                goto label_8;
            }
            return false;
        }
        return false;
    }

    @Override  // M5.q1
    public Double getBatteryLevel() {
        return this.a;
    }

    @Override  // M5.q1
    public int getBatteryVelocity() {
        return this.b;
    }

    @Override  // M5.q1
    public long getDiskUsed() {
        return this.f;
    }

    @Override  // M5.q1
    public int getOrientation() {
        return this.d;
    }

    @Override  // M5.q1
    public long getRamUsed() {
        return this.e;
    }

    @Override
    public int hashCode() {
        int v = (((this.a == null ? 0 : this.a.hashCode()) ^ 1000003) * 1000003 ^ this.b) * 1000003;
        return this.c ? (((v ^ 0x4CF) * 1000003 ^ this.d) * 1000003 ^ ((int)(this.e ^ this.e >>> 0x20))) * 1000003 ^ ((int)(this.f ^ this.f >>> 0x20)) : (((v ^ 0x4D5) * 1000003 ^ this.d) * 1000003 ^ ((int)(this.e ^ this.e >>> 0x20))) * 1000003 ^ ((int)(this.f ^ this.f >>> 0x20));
    }

    @Override  // M5.q1
    public boolean isProximityOn() {
        return this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Device{batteryLevel=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", batteryVelocity=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", proximityOn=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", orientation=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", ramUsed=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", diskUsed=");
        return e.n(this.f, "}", stringBuilder0);
    }
}

