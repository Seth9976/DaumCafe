package net.daum.android.cafe.activity.comment;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class e implements l {
    public final int b;

    public e(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((Throwable)object0), "obj");
            ((Throwable)object0).printStackTrace();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((List)object0), "buf");
        return Boolean.valueOf(((Number)((List)object0).get(0)).intValue() > ((Number)((List)object0).get(1)).intValue());
    }
}

