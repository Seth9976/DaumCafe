package n6;

import G5.c;
import G5.d;
import G5.i;
import android.content.Context;
import q6.b;

public final class f implements i {
    public final int a;
    public final String b;
    public final Object c;

    public f(Object object0, int v, String s) {
        this.a = v;
        this.b = s;
        this.c = object0;
        super();
    }

    @Override  // G5.i
    public final Object create(d d0) {
        Object object0;
        if(this.a != 0) {
            c c0 = (c)this.c;
            try {
                b.pushTrace(this.b);
                object0 = c0.getFactory().create(d0);
            }
            catch(Throwable throwable0) {
                b.popTrace();
                throw throwable0;
            }
            b.popTrace();
            return object0;
        }
        Context context0 = (Context)d0.get(Context.class);
        String s = ((g)this.c).extract(context0);
        return new a(this.b, s);
    }
}

