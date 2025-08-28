package com.google.android.exoplayer2.metadata.scte35;

import O3.c;
import O3.d;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator CREATOR;
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final List componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final long programSplicePlaybackPositionUs;
    public final long programSplicePts;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final boolean spliceImmediateFlag;
    public final int uniqueProgramId;

    static {
        SpliceInsertCommand.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public SpliceInsertCommand(long v, boolean z, boolean z1, boolean z2, boolean z3, long v1, long v2, List list0, boolean z4, long v3, int v4, int v5, int v6) {
        super();
        this.spliceEventId = v;
        this.spliceEventCancelIndicator = z;
        this.outOfNetworkIndicator = z1;
        this.programSpliceFlag = z2;
        this.spliceImmediateFlag = z3;
        this.programSplicePts = v1;
        this.programSplicePlaybackPositionUs = v2;
        this.componentSpliceList = Collections.unmodifiableList(list0);
        this.autoReturn = z4;
        this.breakDurationUs = v3;
        this.uniqueProgramId = v4;
        this.availNum = v5;
        this.availsExpected = v6;
    }

    public SpliceInsertCommand(Parcel parcel0) {
        super();
        this.spliceEventId = parcel0.readLong();
        boolean z = true;
        this.spliceEventCancelIndicator = parcel0.readByte() == 1;
        this.outOfNetworkIndicator = parcel0.readByte() == 1;
        this.programSpliceFlag = parcel0.readByte() == 1;
        this.spliceImmediateFlag = parcel0.readByte() == 1;
        this.programSplicePts = parcel0.readLong();
        this.programSplicePlaybackPositionUs = parcel0.readLong();
        int v = parcel0.readInt();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(d.createFromParcel(parcel0));
        }
        this.componentSpliceList = Collections.unmodifiableList(arrayList0);
        if(parcel0.readByte() != 1) {
            z = false;
        }
        this.autoReturn = z;
        this.breakDurationUs = parcel0.readLong();
        this.uniqueProgramId = parcel0.readInt();
        this.availNum = parcel0.readInt();
        this.availsExpected = parcel0.readInt();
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
        parcel0.writeLong(this.spliceEventId);
        parcel0.writeByte(((byte)this.spliceEventCancelIndicator));
        parcel0.writeByte(((byte)this.outOfNetworkIndicator));
        parcel0.writeByte(((byte)this.programSpliceFlag));
        parcel0.writeByte(((byte)this.spliceImmediateFlag));
        parcel0.writeLong(this.programSplicePts);
        parcel0.writeLong(this.programSplicePlaybackPositionUs);
        int v1 = this.componentSpliceList.size();
        parcel0.writeInt(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            ((d)this.componentSpliceList.get(v2)).writeToParcel(parcel0);
        }
        parcel0.writeByte(((byte)this.autoReturn));
        parcel0.writeLong(this.breakDurationUs);
        parcel0.writeInt(this.uniqueProgramId);
        parcel0.writeInt(this.availNum);
        parcel0.writeInt(this.availsExpected);
    }
}

