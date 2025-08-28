package com.google.android.exoplayer2.metadata.id3;

import N3.a;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import j4.Y;
import java.util.Arrays;

public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator CREATOR = null;
    public static final String ID = "APIC";
    public final String description;
    public final String mimeType;
    public final byte[] pictureData;
    public final int pictureType;

    static {
        ApicFrame.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ApicFrame(Parcel parcel0) {
        super("APIC");
        this.mimeType = (String)Y.castNonNull(parcel0.readString());
        this.description = parcel0.readString();
        this.pictureType = parcel0.readInt();
        this.pictureData = (byte[])Y.castNonNull(parcel0.createByteArray());
    }

    public ApicFrame(String s, String s1, int v, byte[] arr_b) {
        super("APIC");
        this.mimeType = s;
        this.description = s1;
        this.pictureType = v;
        this.pictureData = arr_b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return ApicFrame.class == class0 && (this.pictureType == ((ApicFrame)object0).pictureType && Y.areEqual(this.mimeType, ((ApicFrame)object0).mimeType) && Y.areEqual(this.description, ((ApicFrame)object0).description) && Arrays.equals(this.pictureData, ((ApicFrame)object0).pictureData));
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
        int v = (this.pictureType + 0x20F) * 0x1F;
        int v1 = 0;
        int v2 = this.mimeType == null ? 0 : this.mimeType.hashCode();
        String s = this.description;
        if(s != null) {
            v1 = s.hashCode();
        }
        return Arrays.hashCode(this.pictureData) + ((v + v2) * 0x1F + v1) * 0x1F;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": mimeType=" + this.mimeType + ", description=" + this.description;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.mimeType);
        parcel0.writeString(this.description);
        parcel0.writeInt(this.pictureType);
        parcel0.writeByteArray(this.pictureData);
    }
}

