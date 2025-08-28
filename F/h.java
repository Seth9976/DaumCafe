package f;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import java.util.Iterator;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import u7.b;

public final class h extends ContinuationImpl {
    public b a;
    public Bitmap b;
    public Canvas c;
    public Iterator d;
    public Absolute e;
    public int f;
    public Object g;
    public final b h;
    public int i;

    public h(b b0, d d0) {
        this.h = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.g = object0;
        this.i |= 0x80000000;
        return this.h.a(0, 0, null, this);
    }
}

