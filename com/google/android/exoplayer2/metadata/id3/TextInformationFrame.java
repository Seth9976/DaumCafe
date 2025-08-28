package com.google.android.exoplayer2.metadata.id3;

import N3.m;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.compose.animation.j0;
import com.google.android.exoplayer2.Format;
import j4.Y;

public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator CREATOR;
    public final String description;
    public final String value;

    static {
        TextInformationFrame.CREATOR = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public TextInformationFrame(Parcel parcel0) {
        super(((String)Y.castNonNull(parcel0.readString())));
        this.description = parcel0.readString();
        this.value = (String)Y.castNonNull(parcel0.readString());
    }

    public TextInformationFrame(String s, String s1, String s2) {
        super(s);
        this.description = s1;
        this.value = s2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return TextInformationFrame.class == class0 && (this.id.equals(((TextInformationFrame)object0).id) && Y.areEqual(this.description, ((TextInformationFrame)object0).description) && Y.areEqual(this.value, ((TextInformationFrame)object0).value));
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
        int v = j0.e(0x20F, 0x1F, this.id);
        int v1 = 0;
        int v2 = this.description == null ? 0 : this.description.hashCode();
        String s = this.value;
        if(s != null) {
            v1 = s.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": description=" + this.description + ": value=" + this.value;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.id);
        parcel0.writeString(this.description);
        parcel0.writeString(this.value);
    }
}

