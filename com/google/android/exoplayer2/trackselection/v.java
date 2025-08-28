package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import j4.Y;
import java.util.Locale;

public class v {
    public String a;
    public String b;
    public int c;
    public boolean d;
    public int e;

    @Deprecated
    public v() {
        super();
        this.a = null;
        this.b = null;
        this.c = 0;
        this.d = false;
        this.e = 0;
    }

    public v(Context context0) {
        this();
        this.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(context0);
    }

    public v(TrackSelectionParameters trackSelectionParameters0) {
        super();
        this.a = trackSelectionParameters0.preferredAudioLanguage;
        this.b = trackSelectionParameters0.preferredTextLanguage;
        this.c = trackSelectionParameters0.preferredTextRoleFlags;
        this.d = trackSelectionParameters0.selectUndeterminedTextLanguage;
        this.e = trackSelectionParameters0.disabledTextTrackSelectionFlags;
    }

    public TrackSelectionParameters build() {
        return new TrackSelectionParameters(this.a, this.b, this.c, this.d, this.e);
    }

    public v setDisabledTextTrackSelectionFlags(int v) {
        this.e = v;
        return this;
    }

    public v setPreferredAudioLanguage(String s) {
        this.a = s;
        return this;
    }

    public v setPreferredTextLanguage(String s) {
        this.b = s;
        return this;
    }

    public v setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context context0) {
        if(Y.SDK_INT >= 19 && (Y.SDK_INT >= 23 || Looper.myLooper() != null)) {
            CaptioningManager captioningManager0 = (CaptioningManager)context0.getSystemService("captioning");
            if(captioningManager0 != null && captioningManager0.isEnabled()) {
                this.c = 0x440;
                Locale locale0 = captioningManager0.getLocale();
                if(locale0 != null) {
                    this.b = Y.getLocaleLanguageTag(locale0);
                }
            }
        }
        return this;
    }

    public v setPreferredTextRoleFlags(int v) {
        this.c = v;
        return this;
    }

    public v setSelectUndeterminedTextLanguage(boolean z) {
        this.d = z;
        return this;
    }
}

