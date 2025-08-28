package com.google.android.exoplayer2.metadata.scte35;

import O3.a;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import j4.Y;

public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator CREATOR;
    public final byte[] commandBytes;
    public final long identifier;
    public final long ptsAdjustment;

    static {
        PrivateCommand.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public PrivateCommand(long v, byte[] arr_b, long v1) {
        super();
        this.ptsAdjustment = v1;
        this.identifier = v;
        this.commandBytes = arr_b;
    }

    public PrivateCommand(Parcel parcel0) {
        super();
        this.ptsAdjustment = parcel0.readLong();
        this.identifier = parcel0.readLong();
        this.commandBytes = (byte[])Y.castNonNull(parcel0.createByteArray());
    }

    @Override  // com.google.android.exoplayer2.metadata.scte35.SpliceCommand
    public byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override  // com.google.android.exoplayer2.metadata.scte35.SpliceCommand
    public Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeLong(this.ptsAdjustment);
        parcel0.writeLong(this.identifier);
        parcel0.writeByteArray(this.commandBytes);
    }
}

