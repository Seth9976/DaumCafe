package g3;

import D0.c;
import android.content.Context;
import java.util.HashMap;

public final class m implements f {
    public final c a;
    public final k b;
    public final HashMap c;

    public m(Context context0, k k0) {
        c c0 = new c(context0, 12);
        super();
        this.c = new HashMap();
        this.a = c0;
        this.b = k0;
    }

    @Override  // g3.f
    public o get(String s) {
        o o1;
        o o0;
        __monitor_enter(this);
        try {
            if(this.c.containsKey(s)) {
                o0 = (o)this.c.get(s);
                goto label_3;
            }
            goto label_5;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_3:
        __monitor_exit(this);
        return o0;
        try {
        label_5:
            e e0 = this.a.b(s);
            if(e0 != null) {
                o1 = e0.create(j.create(this.b.a, this.b.b, this.b.c, s));
                this.c.put(s, o1);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_13:
        __monitor_exit(this);
        return o1;
    label_15:
        __monitor_exit(this);
        return null;
    }
}

