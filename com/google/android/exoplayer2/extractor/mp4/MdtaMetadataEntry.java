package com.google.android.exoplayer2.extractor.mp4;

import D3.q;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.compose.animation.j0;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import j4.Y;
import java.util.Arrays;

public final class MdtaMetadataEntry implements Entry {
    public static final Parcelable.Creator CREATOR;
    public final String key;
    public final int localeIndicator;
    public final int typeIndicator;
    public final byte[] value;

    static {
        MdtaMetadataEntry.CREATOR = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MdtaMetadataEntry(Parcel parcel0) {
        super();
        this.key = (String)Y.castNonNull(parcel0.readString());
        byte[] arr_b = new byte[parcel0.readInt()];
        this.value = arr_b;
        parcel0.readByteArray(arr_b);
        this.localeIndicator = parcel0.readInt();
        this.typeIndicator = parcel0.readInt();
    }

    public MdtaMetadataEntry(String s, byte[] arr_b, int v, int v1) {
        super();
        this.key = s;
        this.value = arr_b;
        this.localeIndicator = v;
        this.typeIndicator = v1;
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
            return MdtaMetadataEntry.class == class0 && (this.key.equals(((MdtaMetadataEntry)object0).key) && Arrays.equals(this.value, ((MdtaMetadataEntry)object0).value) && this.localeIndicator == ((MdtaMetadataEntry)object0).localeIndicator && this.typeIndicator == ((MdtaMetadataEntry)object0).typeIndicator);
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
        return ((Arrays.hashCode(this.value) + j0.e(0x20F, 0x1F, this.key)) * 0x1F + this.localeIndicator) * 0x1F + this.typeIndicator;
    }

    @Override
    public String toString() {
        return "mdta: key=" + this.key;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.key);
        parcel0.writeInt(this.value.length);
        parcel0.writeByteArray(this.value);
        parcel0.writeInt(this.localeIndicator);
        parcel0.writeInt(this.typeIndicator);
    }
}

