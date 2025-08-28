package com.google.android.exoplayer2.metadata.scte35;

import O3.i;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import j4.E;

public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator CREATOR;
    public final long playbackPositionUs;
    public final long ptsTime;

    static {
        TimeSignalCommand.CREATOR = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public TimeSignalCommand(long v, long v1) {
        super();
        this.ptsTime = v;
        this.playbackPositionUs = v1;
    }

    public static long a(E e0, long v) {
        long v1 = (long)e0.readUnsignedByte();
        return (0x80L & v1) == 0L ? 0x8000000000000001L : 0x1FFFFFFFFL & ((v1 & 1L) << 0x20 | e0.readUnsignedInt()) + v;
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
        parcel0.writeLong(this.ptsTime);
        parcel0.writeLong(this.playbackPositionUs);
    }
}

