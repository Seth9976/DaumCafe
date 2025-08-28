package f;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import u7.b;

public final class k extends ContinuationImpl {
    public Bitmap a;
    public Uri b;
    public Object c;
    public final b d;
    public int e;

    public k(b b0, d d0) {
        this.d = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.c = object0;
        this.e |= 0x80000000;
        return this.d.a(null, null, this);
    }
}

