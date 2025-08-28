package ua;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.myhome.adapter.MyCafeAdapter.Type;

public final class g {
    public g(s s0) {
        super();
    }

    public final MyCafeAdapter.Type getType(int v) {
        for(Object object0: MyCafeAdapter.Type.getEntries()) {
            MyCafeAdapter.Type myCafeAdapter$Type0 = (MyCafeAdapter.Type)object0;
            if(myCafeAdapter$Type0.ordinal() == v) {
                return myCafeAdapter$Type0;
            }
            if(false) {
                break;
            }
        }
        return MyCafeAdapter.Type.CafeItem;
    }
}

