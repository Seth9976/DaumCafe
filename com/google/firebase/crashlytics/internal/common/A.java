package com.google.firebase.crashlytics.internal.common;

import I5.f;
import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.List;

public final class a {
    public final String buildId;
    public final List buildIdInfoList;
    public final f developmentPlatformProvider;
    public final String googleAppId;
    public final String installerPackageName;
    public final String packageName;
    public final String versionCode;
    public final String versionName;

    public a(String s, String s1, List list0, String s2, String s3, String s4, String s5, f f0) {
        super();
        this.googleAppId = s;
        this.buildId = s1;
        this.buildIdInfoList = list0;
        this.installerPackageName = s2;
        this.packageName = s3;
        this.versionCode = s4;
        this.versionName = s5;
        this.developmentPlatformProvider = f0;
    }

    public static a create(Context context0, W w0, String s, String s1, List list0, f f0) {
        String s2 = context0.getPackageName();
        String s3 = w0.getInstallerPackageName();
        PackageInfo packageInfo0 = context0.getPackageManager().getPackageInfo(s2, 0);
        return new a(s, s1, list0, s3, s2, Long.toString(packageInfo0.getLongVersionCode()), (packageInfo0.versionName == null ? "0.0" : packageInfo0.versionName), f0);
    }
}

