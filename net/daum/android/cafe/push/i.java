package net.daum.android.cafe.push;

import B1.b;
import B1.d;
import U7.l;
import java.util.ArrayList;
import jeb.synthetic.TWR;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.push.PushGroup;

public final class i implements l {
    public final int b;
    public final net.daum.android.cafe.push.l c;
    public final PushGroup d;

    public i(net.daum.android.cafe.push.l l0, PushGroup pushGroup0, int v) {
        this.b = v;
        this.c = l0;
        this.d = pushGroup0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1;
        if(this.b != 0) {
            A.checkNotNullParameter(((b)object0), "_connection");
            d d0 = ((b)object0).prepare("SELECT DISTINCT notificationId FROM notificationData WHERE pushGroup is ?");
            try {
                d0.bindText(1, this.c.c.getPushGroupName(this.d));
                object1 = new ArrayList();
                while(d0.step()) {
                    ((ArrayList)object1).add(((int)d0.getLong(0)));
                }
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(d0, throwable0);
                throw throwable0;
            }
            d0.close();
            return object1;
        }
        A.checkNotNullParameter(((b)object0), "_connection");
        d d1 = ((b)object0).prepare("DELETE FROM notificationData WHERE pushGroup is ?");
        try {
            d1.bindText(1, this.c.c.getPushGroupName(this.d));
            d1.step();
        }
        catch(Throwable throwable1) {
            TWR.safeClose$NT(d1, throwable1);
            throw throwable1;
        }
        d1.close();
        return L.INSTANCE;
    }
}

