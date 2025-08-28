package com.kakao.editortracker.extension;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0016\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0001H\u0000\u001A\u000E\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0005"}, d2 = {"getMetadata", "", "Landroid/content/Context;", "key", "getVersionName", "editortracker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ContextKt {
    public static final String getMetadata(Context context0, String s) {
        Object object2;
        Object object1;
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(s, "key");
        Object object0 = null;
        try {
            PackageManager packageManager0 = context0.getPackageManager();
            if(packageManager0 == null) {
                object1 = null;
            }
            else {
                A.checkNotNull(packageManager0);
                String s1 = context0.getPackageName();
                A.checkNotNullExpressionValue(s1, "getPackageName(...)");
                ApplicationInfo applicationInfo0 = PackageManagerKt.getApplicationInfoCompat(packageManager0, s1, 0x80);
                if(applicationInfo0 == null) {
                    object1 = null;
                }
                else {
                    Bundle bundle0 = applicationInfo0.metaData;
                    object1 = bundle0 == null ? null : bundle0.getString(s);
                }
            }
            object2 = object1;
        }
        catch(Throwable throwable0) {
            object2 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(!Result.isFailure-impl(object2)) {
            object0 = object2;
        }
        return (String)object0;
    }

    public static final String getVersionName(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        PackageManager packageManager0 = context0.getPackageManager();
        if(packageManager0 != null) {
            String s = context0.getPackageName();
            A.checkNotNullExpressionValue(s, "getPackageName(...)");
            PackageInfo packageInfo0 = PackageManagerKt.getPackageInfoCompat(packageManager0, s, 0);
            return packageInfo0 == null ? null : packageInfo0.versionName;
        }
        return null;
    }
}

