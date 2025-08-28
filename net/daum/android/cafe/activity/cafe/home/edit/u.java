package net.daum.android.cafe.activity.cafe.home.edit;

import U7.r;
import androidx.lifecycle.X;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class u implements r {
    public final EditCafeHomeViewModel b;
    public final String c;
    public final String d;
    public final s e;

    public u(EditCafeHomeViewModel editCafeHomeViewModel0, String s, String s1, s s2) {
        super();
        this.b = editCafeHomeViewModel0;
        this.c = s;
        this.d = s1;
        this.e = s2;
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        String s = (String)object0;
        String s1 = (String)object1;
        String s2 = (String)object2;
        String s3 = (String)object3;
        A.checkNotNullParameter(s, "originalIconUrl");
        A.checkNotNullParameter(s1, "originalHomeUrl");
        X x0 = this.b.s;
        String s4 = this.c;
        if(s4 != null) {
            s = s4;
        }
        String s5 = this.d;
        if(s5 != null) {
            s1 = s5;
        }
        x0.setValue(new o(s, s1, this.e.isDefaultIconImage(), this.e.isDefaultHomeImage()));
        return L.INSTANCE;
    }
}

