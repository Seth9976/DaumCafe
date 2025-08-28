package net.daum.android.cafe.activity.cafe.articlelist.read;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

@d(c = "net.daum.android.cafe.activity.cafe.articlelist.read.ReadUnreadExecutor$Builder$collect$1", f = "ReadUnreadExecutor.kt", i = {0, 0}, l = {0x3F}, m = "invokeSuspend", n = {"it", "$i$a$-let-ReadUnreadExecutor$Builder$collect$1$1"}, s = {"L$0", "I$0"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ReadUnreadExecutor.Builder.collect.1 extends SuspendLambda implements p {
    int I$0;
    Object L$0;
    int label;

    public ReadUnreadExecutor.Builder.collect.1(k k0, kotlin.coroutines.d d0) {
        k.this = k0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ReadUnreadExecutor.Builder.collect.1(k.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((ReadUnreadExecutor.Builder.collect.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                ReadUnreadCheckable readUnreadCheckable0 = k.access$getArticle$p(k.this);
                if(readUnreadCheckable0 != null) {
                    k k0 = k.this;
                    l l0 = k.access$getRequestor$p(k0);
                    if(l0 != null) {
                        h h0 = (h)l0.invoke(readUnreadCheckable0);
                        if(h0 != null) {
                            net.daum.android.cafe.activity.cafe.articlelist.read.ReadUnreadExecutor.Builder.collect.1.1.1 readUnreadExecutor$Builder$collect$1$1$10 = new p(null) {
                                Object L$0;
                                int label;

                                {
                                    k.this = k0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.cafe.articlelist.read.ReadUnreadExecutor.Builder.collect.1.1.1(k.this, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(object0, ((kotlin.coroutines.d)object1));
                                }

                                public final Object invoke(Object object0, kotlin.coroutines.d d0) {
                                    return ((net.daum.android.cafe.activity.cafe.articlelist.read.ReadUnreadExecutor.Builder.collect.1.1.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = this.L$0;
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    l l0 = k.access$getAction$p(k.this);
                                    if(l0 != null) {
                                        l0.invoke(object1);
                                    }
                                    return L.INSTANCE;
                                }
                            };
                            this.L$0 = null;
                            this.I$0 = 0;
                            this.label = 1;
                            if(j.collectLatest(h0, readUnreadExecutor$Builder$collect$1$1$10, this) == object1) {
                                return object1;
                            }
                        }
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                ReadUnreadCheckable readUnreadCheckable1 = (ReadUnreadCheckable)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

