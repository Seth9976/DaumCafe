package a;

import U7.p;
import a2.h;
import com.kakao.kandinsky.b;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

public final class h2 extends SuspendLambda implements p {
    public int a;
    public final b b;
    public final List c;

    public h2(b b0, List list0, d d0) {
        this.b = b0;
        this.c = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new h2(this.b, this.c, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new h2(this.b, this.c, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                this.a = 1;
                object0 = this.b.c.a(this.c, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        h h0 = new h(((List)object0));
        this.b.sendIntent(h0);
        return L.INSTANCE;
    }
}

