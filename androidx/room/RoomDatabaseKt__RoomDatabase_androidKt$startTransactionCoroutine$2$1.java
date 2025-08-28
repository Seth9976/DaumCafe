package androidx.room;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class RoomDatabaseKt__RoomDatabase_androidKt.startTransactionCoroutine.2.1 implements Runnable {
    public final m b;
    public final s c;
    public final RoomDatabase d;
    public final p e;

    public RoomDatabaseKt__RoomDatabase_androidKt.startTransactionCoroutine.2.1(m m0, s s0, RoomDatabase roomDatabase0, p p0) {
        super();
        this.b = m0;
        this.c = s0;
        this.d = roomDatabase0;
        this.e = p0;
    }

    @Override
    public final void run() {
        s s0;
        try {
            s0 = this.c;
            j.runBlocking(this.b.minusKey(g.Key), new p(s0, this.e, null) {
                final r $continuation;
                final RoomDatabase $this_startTransactionCoroutine;
                final p $transactionBlock;
                private Object L$0;
                int label;

                {
                    this.$this_startTransactionCoroutine = roomDatabase0;
                    this.$continuation = r0;
                    this.$transactionBlock = p0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.startTransactionCoroutine.2.1.1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.startTransactionCoroutine.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    d d0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            k k0 = ((V)this.L$0).getCoroutineContext().get(g.Key);
                            A.checkNotNull(k0);
                            m m0 = RoomDatabaseKt__RoomDatabase_androidKt.access$createTransactionContext(this.$this_startTransactionCoroutine, ((g)k0));
                            r r0 = this.$continuation;
                            this.L$0 = r0;
                            this.label = 1;
                            object0 = j.withContext(m0, this.$transactionBlock, this);
                            if(object0 == object1) {
                                return object1;
                            }
                            d0 = r0;
                            break;
                        }
                        case 1: {
                            d0 = (d)this.L$0;
                            kotlin.r.throwOnFailure(object0);
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    d0.resumeWith(object0);
                    return L.INSTANCE;
                }
            });
        }
        catch(Throwable throwable0) {
            s0.cancel(throwable0);
        }
    }
}

