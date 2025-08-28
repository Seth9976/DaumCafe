package a;

import U7.p;
import com.kakao.kandinsky.b;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import t7.l;
import t7.m;

public final class g2 extends SuspendLambda implements p {
    public int a;
    public final b b;
    public final KDPhoto c;

    public g2(b b0, KDPhoto kDPhoto0, d d0) {
        this.b = b0;
        this.c = kDPhoto0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new g2(this.b, this.c, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new g2(this.b, this.c, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                this.a = 1;
                m m0 = this.b.c.a(this.c);
                Object object2 = ((l)this.b.c.a).a(m0, this);
                if(object2 != a.getCOROUTINE_SUSPENDED()) {
                    object2 = L.INSTANCE;
                }
                return object2 == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

