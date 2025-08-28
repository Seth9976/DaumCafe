package net.daum.android.cafe.activity.notice;

import Ca.h;
import Ca.j;
import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.extension.FlowKt;

public final class t implements p {
    public final int b;
    public final MyNoticeFragment c;

    public t(MyNoticeFragment myNoticeFragment0, int v) {
        this.b = v;
        this.c = myNoticeFragment0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        MyNoticeFragment myNoticeFragment0 = this.c;
        int v = (int)(((Integer)object1));
        if(this.b != 0) {
            if((v & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            B b0 = (B)FlowKt.collectAsStateWithLifecycle(myNoticeFragment0.n().getMyNoticeState(), null, null, ((o)object0), 0, 3).getValue();
            boolean z = ((s)(((o)object0))).changedInstance(myNoticeFragment0);
            Object object2 = ((s)(((o)object0))).rememberedValue();
            if(z || object2 == o.Companion.getEmpty()) {
                object2 = new u(myNoticeFragment0, 2);
                ((s)(((o)object0))).updateRememberedValue(object2);
            }
            boolean z1 = ((s)(((o)object0))).changedInstance(myNoticeFragment0);
            Object object3 = ((s)(((o)object0))).rememberedValue();
            if(z1 || object3 == o.Companion.getEmpty()) {
                object3 = new u(myNoticeFragment0, 3);
                ((s)(((o)object0))).updateRememberedValue(object3);
            }
            h.MyNoticeBottomBar(b0, ((a)object2), ((a)object3), ((s)(((o)object0))), 0);
            return L.INSTANCE;
        }
        if((3 & v) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        B b1 = (B)FlowKt.collectAsStateWithLifecycle(myNoticeFragment0.n().getMyNoticeState(), null, null, ((o)object0), 0, 3).getValue();
        boolean z2 = ((s)(((o)object0))).changedInstance(myNoticeFragment0);
        Object object4 = ((s)(((o)object0))).rememberedValue();
        if(z2 || object4 == o.Companion.getEmpty()) {
            object4 = new u(myNoticeFragment0, 0);
            ((s)(((o)object0))).updateRememberedValue(object4);
        }
        boolean z3 = ((s)(((o)object0))).changedInstance(myNoticeFragment0);
        Object object5 = ((s)(((o)object0))).rememberedValue();
        if(z3 || object5 == o.Companion.getEmpty()) {
            object5 = new u(myNoticeFragment0, 1);
            ((s)(((o)object0))).updateRememberedValue(object5);
        }
        j.MyNoticeNavigationBar(b1, ((a)object4), ((a)object5), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}

