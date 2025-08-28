package f;

import android.graphics.Bitmap;
import android.graphics.Paint;
import com.kakao.kandinsky.core.kdphoto.Signature;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import u7.b;

public final class g extends ContinuationImpl {
    public b a;
    public Bitmap b;
    public Signature c;
    public Paint d;
    public long e;
    public long f;
    public Object g;
    public final b h;
    public int i;

    public g(b b0, d d0) {
        this.h = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.g = object0;
        this.i |= 0x80000000;
        return this.h.a(null, null, this);
    }
}

