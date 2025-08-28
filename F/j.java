package f;

import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import u7.b;

public final class j extends ContinuationImpl {
    public b a;
    public KDPhoto b;
    public Ref.ObjectRef c;
    public Ref.ObjectRef d;
    public Object e;
    public final b f;
    public int g;

    public j(b b0, d d0) {
        this.f = b0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.e = object0;
        this.g |= 0x80000000;
        return this.f.a(null, this);
    }
}

