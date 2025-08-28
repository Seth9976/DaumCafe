package com.google.android.exoplayer2.trackselection;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Arrays;

public final class DefaultTrackSelector.SelectionOverride implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final int data;
    public final int groupIndex;
    public final int length;
    public final int reason;
    public final int[] tracks;

    static {
        DefaultTrackSelector.SelectionOverride.CREATOR = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public DefaultTrackSelector.SelectionOverride(int v, int[] arr_v) {
        this(v, arr_v, 2, 0);
    }

    public DefaultTrackSelector.SelectionOverride(int v, int[] arr_v, int v1, int v2) {
        super();
        this.groupIndex = v;
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        this.tracks = arr_v1;
        this.length = arr_v.length;
        this.reason = v1;
        this.data = v2;
        Arrays.sort(arr_v1);
    }

    public DefaultTrackSelector.SelectionOverride(Parcel parcel0) {
        super();
        this.groupIndex = parcel0.readInt();
        int v = parcel0.readByte();
        this.length = v;
        int[] arr_v = new int[v];
        this.tracks = arr_v;
        parcel0.readIntArray(arr_v);
        this.reason = parcel0.readInt();
        this.data = parcel0.readInt();
    }

    public boolean containsTrack(int v) {
        int[] arr_v = this.tracks;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(arr_v[v1] == v) {
                return true;
            }
        }
        return false;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return DefaultTrackSelector.SelectionOverride.class == class0 && (this.groupIndex == ((DefaultTrackSelector.SelectionOverride)object0).groupIndex && Arrays.equals(this.tracks, ((DefaultTrackSelector.SelectionOverride)object0).tracks) && this.reason == ((DefaultTrackSelector.SelectionOverride)object0).reason && this.data == ((DefaultTrackSelector.SelectionOverride)object0).data);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return ((Arrays.hashCode(this.tracks) + this.groupIndex * 0x1F) * 0x1F + this.reason) * 0x1F + this.data;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.groupIndex);
        parcel0.writeInt(this.tracks.length);
        parcel0.writeIntArray(this.tracks);
        parcel0.writeInt(this.reason);
        parcel0.writeInt(this.data);
    }
}

