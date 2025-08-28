package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k {
    public k(s s0) {
        super();
    }

    public final OpenPostItemType from(String s) {
        for(Object object0: OpenPostItemType.getEntries()) {
            if(A.areEqual(((OpenPostItemType)object0).getItem(), s)) {
                return (OpenPostItemType)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}

