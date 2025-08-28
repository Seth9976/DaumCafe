package com.google.firebase.crashlytics.internal.common;

import androidx.compose.animation.j0;

public final class c extends X {
    public final String a;
    public final String b;

    public c(String s, String s1) {
        super();
        if(s == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.a = s;
        this.b = s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof X) {
            String s = ((X)object0).getCrashlyticsInstallId();
            if(this.a.equals(s)) {
                return this.b == null ? ((X)object0).getFirebaseInstallationId() == null : this.b.equals(((X)object0).getFirebaseInstallationId());
            }
            return false;
        }
        return false;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.X
    public String getCrashlyticsInstallId() {
        return this.a;
    }

    @Override  // com.google.firebase.crashlytics.internal.common.X
    public String getFirebaseInstallationId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? (v ^ 1000003) * 1000003 : (v ^ 1000003) * 1000003 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", firebaseInstallationId=");
        return j0.r(stringBuilder0, this.b, "}");
    }
}

