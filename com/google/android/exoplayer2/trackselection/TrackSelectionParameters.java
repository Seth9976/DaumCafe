package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.TextUtils;
import j4.Y;

public class TrackSelectionParameters implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    @Deprecated
    public static final TrackSelectionParameters DEFAULT;
    public static final TrackSelectionParameters DEFAULT_WITHOUT_CONTEXT;
    public final int disabledTextTrackSelectionFlags;
    public final String preferredAudioLanguage;
    public final String preferredTextLanguage;
    public final int preferredTextRoleFlags;
    public final boolean selectUndeterminedTextLanguage;

    static {
        TrackSelectionParameters trackSelectionParameters0 = new v().build();
        TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT = trackSelectionParameters0;
        TrackSelectionParameters.DEFAULT = trackSelectionParameters0;
        TrackSelectionParameters.CREATOR = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public TrackSelectionParameters(Parcel parcel0) {
        super();
        this.preferredAudioLanguage = parcel0.readString();
        this.preferredTextLanguage = parcel0.readString();
        this.preferredTextRoleFlags = parcel0.readInt();
        this.selectUndeterminedTextLanguage = Y.readBoolean(parcel0);
        this.disabledTextTrackSelectionFlags = parcel0.readInt();
    }

    public TrackSelectionParameters(String s, String s1, int v, boolean z, int v1) {
        super();
        this.preferredAudioLanguage = Y.normalizeLanguageCode(s);
        this.preferredTextLanguage = Y.normalizeLanguageCode(s1);
        this.preferredTextRoleFlags = v;
        this.selectUndeterminedTextLanguage = z;
        this.disabledTextTrackSelectionFlags = v1;
    }

    public v buildUpon() {
        return new v(this);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && (TextUtils.equals(this.preferredAudioLanguage, ((TrackSelectionParameters)object0).preferredAudioLanguage) && TextUtils.equals(this.preferredTextLanguage, ((TrackSelectionParameters)object0).preferredTextLanguage) && this.preferredTextRoleFlags == ((TrackSelectionParameters)object0).preferredTextRoleFlags && this.selectUndeterminedTextLanguage == ((TrackSelectionParameters)object0).selectUndeterminedTextLanguage && this.disabledTextTrackSelectionFlags == ((TrackSelectionParameters)object0).disabledTextTrackSelectionFlags);
    }

    public static TrackSelectionParameters getDefaults(Context context0) {
        return new v(context0).build();
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.preferredAudioLanguage == null ? 0 : this.preferredAudioLanguage.hashCode();
        String s = this.preferredTextLanguage;
        if(s != null) {
            v = s.hashCode();
        }
        return ((((v1 + 0x1F) * 0x1F + v) * 0x1F + this.preferredTextRoleFlags) * 0x1F + this.selectUndeterminedTextLanguage) * 0x1F + this.disabledTextTrackSelectionFlags;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.preferredAudioLanguage);
        parcel0.writeString(this.preferredTextLanguage);
        parcel0.writeInt(this.preferredTextRoleFlags);
        Y.writeBoolean(parcel0, this.selectUndeterminedTextLanguage);
        parcel0.writeInt(this.disabledTextTrackSelectionFlags);
    }
}

