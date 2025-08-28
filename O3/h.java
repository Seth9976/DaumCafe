package O3;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class h {
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final List componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final int uniqueProgramId;
    public final long utcSpliceTime;

    public h(long v, boolean z, boolean z1, boolean z2, ArrayList arrayList0, long v1, boolean z3, long v2, int v3, int v4, int v5) {
        super();
        this.spliceEventId = v;
        this.spliceEventCancelIndicator = z;
        this.outOfNetworkIndicator = z1;
        this.programSpliceFlag = z2;
        this.componentSpliceList = Collections.unmodifiableList(arrayList0);
        this.utcSpliceTime = v1;
        this.autoReturn = z3;
        this.breakDurationUs = v2;
        this.uniqueProgramId = v3;
        this.availNum = v4;
        this.availsExpected = v5;
    }

    public h(Parcel parcel0) {
        super();
        this.spliceEventId = parcel0.readLong();
        boolean z = false;
        this.spliceEventCancelIndicator = parcel0.readByte() == 1;
        this.outOfNetworkIndicator = parcel0.readByte() == 1;
        this.programSpliceFlag = parcel0.readByte() == 1;
        int v = parcel0.readInt();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(new g(parcel0.readInt(), parcel0.readLong()));
        }
        this.componentSpliceList = Collections.unmodifiableList(arrayList0);
        this.utcSpliceTime = parcel0.readLong();
        if(parcel0.readByte() == 1) {
            z = true;
        }
        this.autoReturn = z;
        this.breakDurationUs = parcel0.readLong();
        this.uniqueProgramId = parcel0.readInt();
        this.availNum = parcel0.readInt();
        this.availsExpected = parcel0.readInt();
    }
}

