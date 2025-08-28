package com.google.firebase.sessions;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class b {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final LogEnvironment e;
    public final a f;

    public b(String s, String s1, String s2, String s3, LogEnvironment logEnvironment0, a a0) {
        A.checkNotNullParameter(s, "appId");
        A.checkNotNullParameter(s1, "deviceModel");
        A.checkNotNullParameter(s2, "sessionSdkVersion");
        A.checkNotNullParameter(s3, "osVersion");
        A.checkNotNullParameter(logEnvironment0, "logEnvironment");
        A.checkNotNullParameter(a0, "androidAppInfo");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = logEnvironment0;
        this.f = a0;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final String component3() {
        return this.c;
    }

    public final String component4() {
        return this.d;
    }

    public final LogEnvironment component5() {
        return this.e;
    }

    public final a component6() {
        return this.f;
    }

    public final b copy(String s, String s1, String s2, String s3, LogEnvironment logEnvironment0, a a0) {
        A.checkNotNullParameter(s, "appId");
        A.checkNotNullParameter(s1, "deviceModel");
        A.checkNotNullParameter(s2, "sessionSdkVersion");
        A.checkNotNullParameter(s3, "osVersion");
        A.checkNotNullParameter(logEnvironment0, "logEnvironment");
        A.checkNotNullParameter(a0, "androidAppInfo");
        return new b(s, s1, s2, s3, logEnvironment0, a0);
    }

    public static b copy$default(b b0, String s, String s1, String s2, String s3, LogEnvironment logEnvironment0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            s = b0.a;
        }
        if((v & 2) != 0) {
            s1 = b0.b;
        }
        if((v & 4) != 0) {
            s2 = b0.c;
        }
        if((v & 8) != 0) {
            s3 = b0.d;
        }
        if((v & 16) != 0) {
            logEnvironment0 = b0.e;
        }
        if((v & 0x20) != 0) {
            a0 = b0.f;
        }
        return b0.copy(s, s1, s2, s3, logEnvironment0, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        if(!A.areEqual(this.a, ((b)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((b)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((b)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((b)object0).d)) {
            return false;
        }
        return this.e == ((b)object0).e ? A.areEqual(this.f, ((b)object0).f) : false;
    }

    public final a getAndroidAppInfo() {
        return this.f;
    }

    public final String getAppId() {
        return this.a;
    }

    public final String getDeviceModel() {
        return this.b;
    }

    public final LogEnvironment getLogEnvironment() {
        return this.e;
    }

    public final String getOsVersion() {
        return this.d;
    }

    public final String getSessionSdkVersion() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() + j0.e(j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d)) * 0x1F;
    }

    @Override
    public String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + this.b + ", sessionSdkVersion=" + this.c + ", osVersion=" + this.d + ", logEnvironment=" + this.e + ", androidAppInfo=" + this.f + ')';
    }
}

