package com.google.android.exoplayer2.video;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.google.common.base.z;
import j4.Y;
import java.util.Arrays;
import k4.b;

public final class ColorInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public int b;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    public final byte[] hdrStaticInfo;

    static {
        ColorInfo.CREATOR = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ColorInfo(int v, int v1, int v2, byte[] arr_b) {
        super();
        this.colorSpace = v;
        this.colorRange = v1;
        this.colorTransfer = v2;
        this.hdrStaticInfo = arr_b;
    }

    public ColorInfo(Parcel parcel0) {
        super();
        this.colorSpace = parcel0.readInt();
        this.colorRange = parcel0.readInt();
        this.colorTransfer = parcel0.readInt();
        this.hdrStaticInfo = Y.readBoolean(parcel0) ? parcel0.createByteArray() : null;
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
            return ColorInfo.class == class0 && (this.colorSpace == ((ColorInfo)object0).colorSpace && this.colorRange == ((ColorInfo)object0).colorRange && this.colorTransfer == ((ColorInfo)object0).colorTransfer && Arrays.equals(this.hdrStaticInfo, ((ColorInfo)object0).hdrStaticInfo));
        }
        return false;
    }

    @Override
    public int hashCode() {
        if(this.b == 0) {
            this.b = Arrays.hashCode(this.hdrStaticInfo) + (((this.colorSpace + 0x20F) * 0x1F + this.colorRange) * 0x1F + this.colorTransfer) * 0x1F;
        }
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ColorInfo(");
        stringBuilder0.append(this.colorSpace);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.colorRange);
        stringBuilder0.append(", ");
        stringBuilder0.append(this.colorTransfer);
        stringBuilder0.append(", ");
        return this.hdrStaticInfo == null ? z.l(stringBuilder0, false, ")") : z.l(stringBuilder0, true, ")");
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.colorSpace);
        parcel0.writeInt(this.colorRange);
        parcel0.writeInt(this.colorTransfer);
        Y.writeBoolean(parcel0, this.hdrStaticInfo != null);
        byte[] arr_b = this.hdrStaticInfo;
        if(arr_b != null) {
            parcel0.writeByteArray(arr_b);
        }
    }
}

