package com.google.android.exoplayer2.source;

import Q3.o0;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Arrays;

public final class TrackGroupArray implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final TrackGroupArray EMPTY;
    public final TrackGroup[] b;
    public int c;
    public final int length;

    static {
        TrackGroupArray.EMPTY = new TrackGroupArray(new TrackGroup[0]);
        TrackGroupArray.CREATOR = new o0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public TrackGroupArray(Parcel parcel0) {
        super();
        int v = parcel0.readInt();
        this.length = v;
        this.b = new TrackGroup[v];
        for(int v1 = 0; v1 < this.length; ++v1) {
            this.b[v1] = (TrackGroup)parcel0.readParcelable(TrackGroup.class.getClassLoader());
        }
    }

    public TrackGroupArray(TrackGroup[] arr_trackGroup) {
        super();
        this.b = arr_trackGroup;
        this.length = arr_trackGroup.length;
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
            return TrackGroupArray.class == class0 && (this.length == ((TrackGroupArray)object0).length && Arrays.equals(this.b, ((TrackGroupArray)object0).b));
        }
        return false;
    }

    public TrackGroup get(int v) {
        return this.b[v];
    }

    @Override
    public int hashCode() {
        if(this.c == 0) {
            this.c = Arrays.hashCode(this.b);
        }
        return this.c;
    }

    public int indexOf(TrackGroup trackGroup0) {
        for(int v = 0; v < this.length; ++v) {
            if(this.b[v] == trackGroup0) {
                return v;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.length == 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.length);
        for(int v1 = 0; v1 < this.length; ++v1) {
            parcel0.writeParcelable(this.b[v1], 0);
        }
    }
}

