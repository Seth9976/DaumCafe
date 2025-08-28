package n0;

import androidx.constraintlayout.core.widgets.analyzer.k;
import androidx.constraintlayout.core.widgets.analyzer.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class m extends f implements l {
    public f[] mWidgets;
    public int mWidgetsCount;

    public m() {
        super();
        this.mWidgets = new f[4];
        this.mWidgetsCount = 0;
    }

    @Override  // n0.l
    public void add(f f0) {
        if(f0 != this && f0 != null) {
            f[] arr_f = this.mWidgets;
            if(this.mWidgetsCount + 1 > arr_f.length) {
                this.mWidgets = (f[])Arrays.copyOf(arr_f, arr_f.length * 2);
            }
            int v = this.mWidgetsCount;
            this.mWidgets[v] = f0;
            this.mWidgetsCount = v + 1;
        }
    }

    public void addDependents(ArrayList arrayList0, int v, t t0) {
        for(int v2 = 0; v2 < this.mWidgetsCount; ++v2) {
            t0.add(this.mWidgets[v2]);
        }
        for(int v1 = 0; v1 < this.mWidgetsCount; ++v1) {
            k.findDependents(this.mWidgets[v1], v, arrayList0, t0);
        }
    }

    @Override  // n0.f
    public void copy(f f0, HashMap hashMap0) {
        super.copy(f0, hashMap0);
        this.mWidgetsCount = 0;
        int v1 = ((m)f0).mWidgetsCount;
        for(int v = 0; v < v1; ++v) {
            this.add(((f)hashMap0.get(((m)f0).mWidgets[v])));
        }
    }

    public int findGroupInDependents(int v) {
        for(int v1 = 0; v1 < this.mWidgetsCount; ++v1) {
            f f0 = this.mWidgets[v1];
            if(v == 0) {
                int v2 = f0.horizontalGroup;
                if(v2 != -1) {
                    return v2;
                }
            }
            if(v == 1) {
                int v3 = f0.verticalGroup;
                if(v3 != -1) {
                    return v3;
                }
            }
        }
        return -1;
    }

    @Override  // n0.l
    public void removeAllIds() {
        this.mWidgetsCount = 0;
        Arrays.fill(this.mWidgets, null);
    }

    @Override  // n0.l
    public void updateConstraints(g g0) {
    }
}

