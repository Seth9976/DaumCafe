package androidx.datastore.core;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public abstract class StorageConnectionKt {
    public static final Object readData(J j0, d d0) {
        return j0.readScope(new q(null) {
            private Object L$0;
            int label;

            {
                super(3, d0);
            }

            public final Object invoke(D d0, boolean z, d d1) {
                androidx.datastore.core.StorageConnectionKt.readData.2 storageConnectionKt$readData$20 = new androidx.datastore.core.StorageConnectionKt.readData.2(d1);
                storageConnectionKt$readData$20.L$0 = d0;
                return storageConnectionKt$readData$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((D)object0), ((Boolean)object1).booleanValue(), ((d)object2));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = ((D)this.L$0).readData(this);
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
        }, d0);
    }

    public static final Object writeData(J j0, Object object0, d d0) {
        Object object1 = j0.writeScope(new p(object0, null) {
            final Object $value;
            private Object L$0;
            int label;

            {
                this.$value = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.core.StorageConnectionKt.writeData.2(this.$value, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(P p0, d d0) {
                return ((androidx.datastore.core.StorageConnectionKt.writeData.2)this.create(p0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((P)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ((P)this.L$0).writeData(this.$value, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

