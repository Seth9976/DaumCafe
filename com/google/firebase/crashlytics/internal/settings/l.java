package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.Y;

public final class l {
    public final String buildVersion;
    public final String deviceModel;
    public final String displayVersion;
    public final String googleAppId;
    public final Y installIdProvider;
    public final String instanceId;
    public final String osBuildVersion;
    public final String osDisplayVersion;
    public final int source;

    public l(String s, String s1, String s2, String s3, Y y0, String s4, String s5, String s6, int v) {
        super();
        this.googleAppId = s;
        this.deviceModel = s1;
        this.osBuildVersion = s2;
        this.osDisplayVersion = s3;
        this.installIdProvider = y0;
        this.instanceId = s4;
        this.displayVersion = s5;
        this.buildVersion = s6;
        this.source = v;
    }
}

