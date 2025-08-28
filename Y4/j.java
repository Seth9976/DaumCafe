package y4;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;

public abstract class j {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;
    public static Boolean e;
    public static Boolean f;
    public static Boolean g;
    public static Boolean h;
    public static Boolean i;
    public static Boolean j;
    public static Boolean k;
    public static Boolean l;

    public static boolean isAuto(Context context0) {
        boolean z = false;
        PackageManager packageManager0 = context0.getPackageManager();
        if(j.i == null) {
            if(packageManager0.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            j.i = Boolean.valueOf(z);
        }
        return j.i.booleanValue();
    }

    public static boolean isBstar(Context context0) {
        boolean z = false;
        if(j.l == null) {
            if(m.isAtLeastR() && context0.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")) {
                z = true;
            }
            j.l = Boolean.valueOf(z);
        }
        return j.l.booleanValue();
    }

    public static boolean isLatchsky(Context context0) {
        if(j.f == null) {
            PackageManager packageManager0 = context0.getPackageManager();
            j.f = Boolean.valueOf(packageManager0.hasSystemFeature("com.google.android.feature.services_updater") && packageManager0.hasSystemFeature("cn.google.services"));
        }
        return j.f.booleanValue();
    }

    public static boolean isPhone(Context context0) {
        boolean z = false;
        if(j.a == null) {
            if(!j.isTablet(context0) && !j.isWearable(context0) && !j.zzb(context0)) {
                if(j.h == null) {
                    j.h = Boolean.valueOf(context0.getPackageManager().hasSystemFeature("org.chromium.arc"));
                }
                if(!j.h.booleanValue() && !j.isAuto(context0) && !j.isTv(context0)) {
                    if(j.k == null) {
                        j.k = Boolean.valueOf(context0.getPackageManager().hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE"));
                    }
                    if(!j.k.booleanValue() && !j.isBstar(context0)) {
                        z = true;
                    }
                }
            }
            j.a = Boolean.valueOf(z);
        }
        return j.a.booleanValue();
    }

    public static boolean isSevenInchTablet(Context context0) {
        return j.zzc(context0.getResources());
    }

    @TargetApi(21)
    public static boolean isSidewinder(Context context0) {
        return j.zza(context0);
    }

    public static boolean isTablet(Context context0) {
        return j.isTablet(context0.getResources());
    }

    public static boolean isTablet(Resources resources0) {
        boolean z = false;
        if(resources0 == null) {
            return false;
        }
        if(j.b == null) {
            if((resources0.getConfiguration().screenLayout & 15) > 3) {
                z = true;
            }
            else if(j.zzc(resources0)) {
                z = true;
            }
            j.b = Boolean.valueOf(z);
        }
        return j.b.booleanValue();
    }

    public static boolean isTv(Context context0) {
        boolean z = true;
        PackageManager packageManager0 = context0.getPackageManager();
        if(j.j == null) {
            if(!packageManager0.hasSystemFeature("com.google.android.tv") && !packageManager0.hasSystemFeature("android.hardware.type.television") && !packageManager0.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            j.j = Boolean.valueOf(z);
        }
        return j.j.booleanValue();
    }

    public static boolean isUserBuild() {
        return "user".equals(Build.TYPE);
    }

    @TargetApi(20)
    public static boolean isWearable(Context context0) {
        boolean z = false;
        PackageManager packageManager0 = context0.getPackageManager();
        if(j.d == null) {
            if(packageManager0.hasSystemFeature("android.hardware.type.watch")) {
                z = true;
            }
            j.d = Boolean.valueOf(z);
        }
        return j.d.booleanValue();
    }

    @TargetApi(26)
    public static boolean isWearableWithoutPlayStore(Context context0) {
        boolean z = !j.isWearable(context0);
        return j.zza(context0) && m.isAtLeastR();
    }

    @TargetApi(21)
    public static boolean zza(Context context0) {
        boolean z = false;
        if(j.e == null) {
            if(context0.getPackageManager().hasSystemFeature("cn.google")) {
                z = true;
            }
            j.e = Boolean.valueOf(z);
        }
        return j.e.booleanValue();
    }

    public static boolean zzb(Context context0) {
        boolean z = true;
        if(j.g == null) {
            if(!context0.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context0.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z = false;
            }
            j.g = Boolean.valueOf(z);
        }
        return j.g.booleanValue();
    }

    public static boolean zzc(Resources resources0) {
        boolean z = false;
        if(resources0 == null) {
            return false;
        }
        if(j.c == null) {
            Configuration configuration0 = resources0.getConfiguration();
            if((configuration0.screenLayout & 15) <= 3 && configuration0.smallestScreenWidthDp >= 600) {
                z = true;
            }
            j.c = Boolean.valueOf(z);
        }
        return j.c.booleanValue();
    }
}

