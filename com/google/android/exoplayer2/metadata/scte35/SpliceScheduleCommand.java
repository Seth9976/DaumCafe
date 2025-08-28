package com.google.android.exoplayer2.metadata.scte35;

import O3.f;
import O3.g;
import O3.h;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator CREATOR;
    public final List events;

    static {
        SpliceScheduleCommand.CREATOR = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public SpliceScheduleCommand(Parcel parcel0) {
        super();
        int v = parcel0.readInt();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(new h(parcel0));
        }
        this.events = Collections.unmodifiableList(arrayList0);
    }

    public SpliceScheduleCommand(ArrayList arrayList0) {
        super();
        this.events = Collections.unmodifiableList(arrayList0);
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
        int v1 = this.events.size();
        parcel0.writeInt(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            h h0 = (h)this.events.get(v2);
            parcel0.writeLong(h0.spliceEventId);
            parcel0.writeByte(((byte)h0.spliceEventCancelIndicator));
            parcel0.writeByte(((byte)h0.outOfNetworkIndicator));
            parcel0.writeByte(((byte)h0.programSpliceFlag));
            int v3 = h0.componentSpliceList.size();
            parcel0.writeInt(v3);
            for(int v4 = 0; v4 < v3; ++v4) {
                g g0 = (g)h0.componentSpliceList.get(v4);
                parcel0.writeInt(g0.componentTag);
                parcel0.writeLong(g0.utcSpliceTime);
            }
            parcel0.writeLong(h0.utcSpliceTime);
            parcel0.writeByte(((byte)h0.autoReturn));
            parcel0.writeLong(h0.breakDurationUs);
            parcel0.writeInt(h0.uniqueProgramId);
            parcel0.writeInt(h0.availNum);
            parcel0.writeInt(h0.availsExpected);
        }
    }
}

