package com.google.android.exoplayer2.metadata.scte35;

import O3.e;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;

public final class SpliceNullCommand extends SpliceCommand {
    public static final Parcelable.Creator CREATOR;

    static {
        SpliceNullCommand.CREATOR = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public SpliceNullCommand() {
        super();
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
    }
}

