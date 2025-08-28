package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.regex.Pattern;

public abstract class q2 {
    public static final Uri zza;
    public static final Uri zzb;
    public static final Pattern zzc;
    public static final Pattern zzd;

    static {
        q2.zza = Uri.parse("content://com.google.android.gsf.gservices");
        q2.zzb = Uri.parse("content://com.google.android.gsf.gservices/prefix");
        q2.zzc = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        q2.zzd = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    }
}

