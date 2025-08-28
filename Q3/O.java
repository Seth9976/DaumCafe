package Q3;

import java.util.ArrayList;
import java.util.List;

public final class o {
    public final List activeMediaPeriodIds;
    public int childIndex;
    public int firstWindowIndexInChild;
    public boolean isRemoved;
    public final A mediaSource;
    public final Object uid;

    public o(F f0, boolean z) {
        super();
        this.mediaSource = new A(f0, z);
        this.activeMediaPeriodIds = new ArrayList();
        this.uid = new Object();
    }

    public void reset(int v, int v1) {
        this.childIndex = v;
        this.firstWindowIndexInChild = v1;
        this.isRemoved = false;
        this.activeMediaPeriodIds.clear();
    }
}

