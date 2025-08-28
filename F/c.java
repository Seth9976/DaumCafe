package f;

import U7.q;
import android.graphics.Canvas;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import u7.b;

public final class c extends ContinuationImpl {
    public Object a;
    public Object b;
    public Canvas c;
    public Object d;
    public q e;
    public q f;
    public q g;
    public int h;
    public float i;
    public float j;
    public float k;
    public Object l;
    public final b m;
    public int n;

    public c(b b0, d d0) {
        this.m = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.l = object0;
        this.n |= 0x80000000;
        return this.m.a(null, null, this);
    }
}

