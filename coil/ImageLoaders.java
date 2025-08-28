package coil;

import U7.p;
import android.content.Context;
import coil.request.l;
import coil.request.m;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public abstract class ImageLoaders {
    public static final i create(Context context0) {
        return new ImageLoader.Builder(context0).build();
    }

    public static final m executeBlocking(i i0, l l0) {
        return (m)j.runBlocking$default(null, new p(i0, l0, null) {
            final l $request;
            final i $this_executeBlocking;
            int label;

            {
                this.$this_executeBlocking = i0;
                this.$request = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new coil.ImageLoaders.executeBlocking.1(this.$this_executeBlocking, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((coil.ImageLoaders.executeBlocking.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = ((RealImageLoader)this.$this_executeBlocking).execute(this.$request, this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}

