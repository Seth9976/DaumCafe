package com.google.android.exoplayer2.metadata.id3;

import N3.l;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import j4.Y;
import java.util.Arrays;

public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator CREATOR = null;
    public static final String ID = "PRIV";
    public final String owner;
    public final byte[] privateData;

    static {
        PrivFrame.CREATOR = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public PrivFrame(Parcel parcel0) {
        super("PRIV");
        this.owner = (String)Y.castNonNull(parcel0.readString());
        this.privateData = (byte[])Y.castNonNull(parcel0.createByteArray());
    }

    public PrivFrame(String s, byte[] arr_b) {
        super("PRIV");
        this.owner = s;
        this.privateData = arr_b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return PrivFrame.class == class0 && (Y.areEqual(this.owner, ((PrivFrame)object0).owner) && Arrays.equals(this.privateData, ((PrivFrame)object0).privateData));
        }
        return false;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override
    public int hashCode() {
        return this.owner == null ? Arrays.hashCode(this.privateData) + 0x3FD1 : Arrays.hashCode(this.privateData) + (this.owner.hashCode() + 0x20F) * 0x1F;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": owner=" + this.owner;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.owner);
        parcel0.writeByteArray(this.privateData);
    }
}

