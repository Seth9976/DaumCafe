package com.airbnb.lottie;

import java.util.concurrent.Callable;
import jeb.synthetic.TWR;
import net.daum.android.cafe.db.g;
import net.daum.android.cafe.db.i;

public final class q implements Callable {
    public final int b;
    public final String c;
    public final String d;

    public q(String s, String s1, int v) {
        this.b = v;
        this.c = s;
        this.d = s1;
        super();
    }

    @Override
    public final Object call() {
        Object object0;
        if(this.b != 0) {
            g g0 = g.getInstance();
            try {
                g0.open();
                object0 = i.getRecentBoardList(g0.getDatabase(), this.c, this.d, 3);
            }
            catch(Exception unused_ex) {
                g0.close();
                return null;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(g0, throwable0);
                throw throwable0;
            }
            g0.close();
            return object0;
        }
        return r.fromJsonStringSync(this.c, this.d);
    }
}

