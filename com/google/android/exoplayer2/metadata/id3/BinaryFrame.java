package com.google.android.exoplayer2.metadata.id3;

import N3.b;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import androidx.compose.animation.j0;
import com.google.android.exoplayer2.Format;
import j4.Y;
import java.util.Arrays;

public final class BinaryFrame extends Id3Frame {
    public static final Parcelable.Creator CREATOR;
    public final byte[] data;

    static {
        BinaryFrame.CREATOR = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public BinaryFrame(Parcel parcel0) {
        super(((String)Y.castNonNull(parcel0.readString())));
        this.data = (byte[])Y.castNonNull(parcel0.createByteArray());
    }

    public BinaryFrame(String s, byte[] arr_b) {
        super(s);
        this.data = arr_b;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return BinaryFrame.class == class0 && (this.id.equals(((BinaryFrame)object0).id) && Arrays.equals(this.data, ((BinaryFrame)object0).data));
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
        return Arrays.hashCode(this.data) + j0.e(0x20F, 0x1F, this.id);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.id);
        parcel0.writeByteArray(this.data);
    }
}

