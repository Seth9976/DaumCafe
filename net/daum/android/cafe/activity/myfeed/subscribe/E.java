package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import oa.f;

public final class e implements l {
    public final int b;
    public final f c;

    public e(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        f f0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNull(((FilterType)object0));
                f0.setType(((FilterType)object0));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNull(((String)object0));
                f0.setKeyword(((String)object0));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNull(((String[])object0));
                f0.setKeywordArray(((String[])object0));
                return L.INSTANCE;
            }
        }
    }
}

