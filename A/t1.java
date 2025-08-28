package a;

import U7.p;
import com.kakao.kandinsky.b;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import t7.l;
import t7.n;

public final class t1 extends SuspendLambda implements p {
    public int a;
    public final b b;
    public final List c;

    public t1(b b0, List list0, d d0) {
        this.b = b0;
        this.c = list0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        return new t1(this.b, this.c, d0);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        V v0 = (V)object0;
        return new t1(this.b, this.c, ((d)object1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.a) {
            case 0: {
                r.throwOnFailure(object0);
                n n0 = this.b.c;
                this.a = 1;
                t7.b b0 = n0.a;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.c, 10));
                for(Object object2: this.c) {
                    arrayList0.add(n0.a(((KDPhoto)object2)));
                }
                Object object3 = ((l)b0).a(arrayList0, this);
                if(object3 != a.getCOROUTINE_SUSPENDED()) {
                    object3 = L.INSTANCE;
                }
                return object3 == object1 ? object1 : L.INSTANCE;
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

