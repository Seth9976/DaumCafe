package com.google.android.exoplayer2.source;

import Q3.n0;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import j4.a;
import java.util.Arrays;

public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final Format[] b;
    public int c;
    public final int length;

    static {
        TrackGroup.CREATOR = new n0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public TrackGroup(Parcel parcel0) {
        super();
        int v = parcel0.readInt();
        this.length = v;
        this.b = new Format[v];
        for(int v1 = 0; v1 < this.length; ++v1) {
            this.b[v1] = (Format)parcel0.readParcelable(Format.class.getClassLoader());
        }
    }

    public TrackGroup(Format[] arr_format) {
        super();
        a.checkState(arr_format.length > 0);
        this.b = arr_format;
        this.length = arr_format.length;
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
            return TrackGroup.class == class0 && (this.length == ((TrackGroup)object0).length && Arrays.equals(this.b, ((TrackGroup)object0).b));
        }
        return false;
    }

    public Format getFormat(int v) {
        return this.b[v];
    }

    @Override
    public int hashCode() {
        if(this.c == 0) {
            this.c = Arrays.hashCode(this.b) + 0x20F;
        }
        return this.c;
    }

    public int indexOf(Format format0) {
        for(int v = 0; true; ++v) {
            Format[] arr_format = this.b;
            if(v >= arr_format.length) {
                break;
            }
            if(format0 == arr_format[v]) {
                return v;
            }
        }
        return -1;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.length);
        for(int v1 = 0; v1 < this.length; ++v1) {
            parcel0.writeParcelable(this.b[v1], 0);
        }
    }
}

