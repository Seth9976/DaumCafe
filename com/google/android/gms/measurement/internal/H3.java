package com.google.android.gms.measurement.internal;

public abstract class h3 {
    public static final String[] zza;
    public static final String[] zzb;

    static {
        h3.zza = new String[]{"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "gbraid", "session_number", "session_id"};
        h3.zzb = new String[]{"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_gbraid", "_sno", "_sid"};
    }

    public static String zza(String s) {
        return h4.zza(s, h3.zza, h3.zzb);
    }
}

