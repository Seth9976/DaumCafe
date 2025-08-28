package com.google.android.exoplayer2.metadata.icy;

import B.e;
import M3.c;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import j4.a;
import java.util.Arrays;

public final class IcyInfo implements Entry {
    public static final Parcelable.Creator CREATOR;
    public final byte[] rawMetadata;
    public final String title;
    public final String url;

    static {
        IcyInfo.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public IcyInfo(Parcel parcel0) {
        super();
        this.rawMetadata = (byte[])a.checkNotNull(parcel0.createByteArray());
        this.title = parcel0.readString();
        this.url = parcel0.readString();
    }

    public IcyInfo(byte[] arr_b, String s, String s1) {
        super();
        this.rawMetadata = arr_b;
        this.title = s;
        this.url = s1;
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
            return IcyInfo.class == class0 ? Arrays.equals(this.rawMetadata, ((IcyInfo)object0).rawMetadata) : false;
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
        return Arrays.hashCode(this.rawMetadata);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("ICY: title=\"", this.title, "\", url=\"", this.url, "\", rawMetadata.length=\"");
        return e.l(this.rawMetadata.length, "\"", stringBuilder0);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeByteArray(this.rawMetadata);
        parcel0.writeString(this.title);
        parcel0.writeString(this.url);
    }
}

