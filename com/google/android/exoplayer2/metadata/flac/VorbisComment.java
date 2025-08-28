package com.google.android.exoplayer2.metadata.flac;

import L3.b;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.compose.animation.j0;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import j4.Y;

public final class VorbisComment implements Entry {
    public static final Parcelable.Creator CREATOR;
    public final String key;
    public final String value;

    static {
        VorbisComment.CREATOR = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public VorbisComment(Parcel parcel0) {
        super();
        this.key = (String)Y.castNonNull(parcel0.readString());
        this.value = (String)Y.castNonNull(parcel0.readString());
    }

    public VorbisComment(String s, String s1) {
        super();
        this.key = s;
        this.value = s1;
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
            return VorbisComment.class == class0 && (this.key.equals(((VorbisComment)object0).key) && this.value.equals(((VorbisComment)object0).value));
        }
        return false;
    }

    @Override  // com.google.android.exoplayer2.metadata.Metadata$Entry
    public byte[] getWrappedMetadataBytes() {
        return Entry.super.getWrappedMetadataBytes();
    }

    @Override  // com.google.android.exoplayer2.metadata.Metadata$Entry
    public Format getWrappedMetadataFormat() {
        return Entry.super.getWrappedMetadataFormat();
    }

    @Override
    public int hashCode() {
        return this.value.hashCode() + j0.e(0x20F, 0x1F, this.key);
    }

    @Override
    public String toString() {
        return "VC: " + this.key + "=" + this.value;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.key);
        parcel0.writeString(this.value);
    }
}

