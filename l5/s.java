package L5;

import I5.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class s {
    public final ArrayList a;
    public final int b;

    public s(int v) {
        super();
        this.a = new ArrayList();
        this.b = v;
    }

    public List getReportRolloutsState() {
        List list0 = this.getRolloutAssignmentList();
        List list1 = new ArrayList();
        for(int v = 0; v < list0.size(); ++v) {
            ((ArrayList)list1).add(((r)list0.get(v)).toReportProto());
        }
        return list1;
    }

    public List getRolloutAssignmentList() {
        List list0;
        __monitor_enter(this);
        try {
            list0 = Collections.unmodifiableList(new ArrayList(this.a));
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return list0;
    }

    public boolean updateRolloutAssignmentList(List list0) {
        boolean z1;
        boolean z;
        __monitor_enter(this);
        try {
            this.a.clear();
            if(list0.size() > this.b) {
                g.getLogger().w("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.b);
                List list1 = list0.subList(0, this.b);
                z = this.a.addAll(list1);
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        __monitor_exit(this);
        return z;
        try {
        label_8:
            z1 = this.a.addAll(list0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z1;
    }
}

