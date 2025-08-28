package com.google.firebase.sessions;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.jvm.internal.A;

public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final s e;
    public final List f;

    public a(String s, String s1, String s2, String s3, s s4, List list0) {
        A.checkNotNullParameter(s, "packageName");
        A.checkNotNullParameter(s1, "versionName");
        A.checkNotNullParameter(s2, "appBuildVersion");
        A.checkNotNullParameter(s3, "deviceManufacturer");
        A.checkNotNullParameter(s4, "currentProcessDetails");
        A.checkNotNullParameter(list0, "appProcessDetails");
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = s4;
        this.f = list0;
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

    public final s component5() {
        return this.e;
    }

    public final List component6() {
        return this.f;
    }

    public final a copy(String s, String s1, String s2, String s3, s s4, List list0) {
        A.checkNotNullParameter(s, "packageName");
        A.checkNotNullParameter(s1, "versionName");
        A.checkNotNullParameter(s2, "appBuildVersion");
        A.checkNotNullParameter(s3, "deviceManufacturer");
        A.checkNotNullParameter(s4, "currentProcessDetails");
        A.checkNotNullParameter(list0, "appProcessDetails");
        return new a(s, s1, s2, s3, s4, list0);
    }

    public static a copy$default(a a0, String s, String s1, String s2, String s3, s s4, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            s = a0.a;
        }
        if((v & 2) != 0) {
            s1 = a0.b;
        }
        if((v & 4) != 0) {
            s2 = a0.c;
        }
        if((v & 8) != 0) {
            s3 = a0.d;
        }
        if((v & 16) != 0) {
            s4 = a0.e;
        }
        if((v & 0x20) != 0) {
            list0 = a0.f;
        }
        return a0.copy(s, s1, s2, s3, s4, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        if(!A.areEqual(this.a, ((a)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((a)object0).b)) {
            return false;
        }
        if(!A.areEqual(this.c, ((a)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((a)object0).d)) {
            return false;
        }
        return A.areEqual(this.e, ((a)object0).e) ? A.areEqual(this.f, ((a)object0).f) : false;
    }

    public final String getAppBuildVersion() {
        return this.c;
    }

    public final List getAppProcessDetails() {
        return this.f;
    }

    public final s getCurrentProcessDetails() {
        return this.e;
    }

    public final String getDeviceManufacturer() {
        return this.d;
    }

    public final String getPackageName() {
        return this.a;
    }

    public final String getVersionName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.f.hashCode() + (this.e.hashCode() + j0.e(j0.e(j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d)) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AndroidApplicationInfo(packageName=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", versionName=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", appBuildVersion=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", deviceManufacturer=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", currentProcessDetails=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", appProcessDetails=");
        return androidx.compose.ui.contentcapture.a.u(stringBuilder0, this.f, ')');
    }
}

