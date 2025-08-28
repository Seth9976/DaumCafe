package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.text.TextUtils;
import s4.h;
import u4.s;

public final class x2 {
    public final Resources a;
    public final String b;

    public x2(Context context0, String s) {
        super();
        s.checkNotNull(context0);
        this.a = context0.getResources();
        if(!TextUtils.isEmpty(s)) {
            this.b = s;
            return;
        }
        this.b = x2.zza(context0);
    }

    public static String zza(Context context0) {
        try {
            return context0.getResources().getResourcePackageName(h.common_google_play_services_unknown_issue);
        }
        catch(Resources.NotFoundException unused_ex) {
            return context0.getPackageName();
        }
    }

    public final String zza(String s) {
        Resources resources0 = this.a;
        int v = resources0.getIdentifier(s, "string", this.b);
        if(v == 0) {
            return null;
        }
        try {
            return resources0.getString(v);
        }
        catch(Resources.NotFoundException unused_ex) {
            return null;
        }
    }
}

