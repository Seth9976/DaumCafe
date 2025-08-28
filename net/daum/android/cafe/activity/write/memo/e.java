package net.daum.android.cafe.activity.write.memo;

import Bb.b;
import Kd.c;
import U7.l;
import java.util.ArrayList;
import kotlin.L;

public final class e implements l {
    public final int b;
    public final TempWriteListActivity c;

    public e(TempWriteListActivity tempWriteListActivity0, int v) {
        this.b = v;
        this.c = tempWriteListActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            b b0 = this.c.r;
            if(b0 != null) {
                b0.onUpdateData(((ArrayList)object0));
            }
            return L.INSTANCE;
        }
        Boolean boolean0 = (Boolean)object0;
        TempWriteListActivity tempWriteListActivity0 = this.c;
        int v = tempWriteListActivity0.u;
        if(v <= 0) {
            c c0 = tempWriteListActivity0.s;
            if(c0 != null) {
                c0.dismiss();
                return L.INSTANCE;
            }
        }
        else {
            tempWriteListActivity0.u = v - 1;
            tempWriteListActivity0.h(((Number)tempWriteListActivity0.t.get(v - 1)).intValue());
        }
        return L.INSTANCE;
    }
}

