package com.google.firebase.sessions.settings;

import kotlin.jvm.internal.A;

public final class f {
    public final Boolean a;
    public final Double b;
    public final Integer c;
    public final Integer d;
    public final Long e;

    public f(Boolean boolean0, Double double0, Integer integer0, Integer integer1, Long long0) {
        super();
        this.a = boolean0;
        this.b = double0;
        this.c = integer0;
        this.d = integer1;
        this.e = long0;
    }

    public final Boolean component1() {
        return this.a;
    }

    public final Double component2() {
        return this.b;
    }

    public final Integer component3() {
        return this.c;
    }

    public final Integer component4() {
        return this.d;
    }

    public final Long component5() {
        return this.e;
    }

    public final f copy(Boolean boolean0, Double double0, Integer integer0, Integer integer1, Long long0) {
        return new f(boolean0, double0, integer0, integer1, long0);
    }

    public static f copy$default(f f0, Boolean boolean0, Double double0, Integer integer0, Integer integer1, Long long0, int v, Object object0) {
        if((v & 1) != 0) {
            boolean0 = f0.a;
        }
        if((v & 2) != 0) {
            double0 = f0.b;
        }
        if((v & 4) != 0) {
            integer0 = f0.c;
        }
        if((v & 8) != 0) {
            integer1 = f0.d;
        }
        if((v & 16) != 0) {
            long0 = f0.e;
        }
        return f0.copy(boolean0, double0, integer0, integer1, long0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        if(!A.areEqual(this.a, ((f)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((f)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((f)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((f)object0).d) ? A.areEqual(this.e, ((f)object0).e) : false;
    }

    public final Integer getCacheDuration() {
        return this.d;
    }

    public final Long getCacheUpdatedTime() {
        return this.e;
    }

    public final Boolean getSessionEnabled() {
        return this.a;
    }

    public final Integer getSessionRestartTimeout() {
        return this.c;
    }

    public final Double getSessionSamplingRate() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        Long long0 = this.e;
        if(long0 != null) {
            v = long0.hashCode();
        }
        return (((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "SessionConfigs(sessionEnabled=" + this.a + ", sessionSamplingRate=" + this.b + ", sessionRestartTimeout=" + this.c + ", cacheDuration=" + this.d + ", cacheUpdatedTime=" + this.e + ')';
    }
}

