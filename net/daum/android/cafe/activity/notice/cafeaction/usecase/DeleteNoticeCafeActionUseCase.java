package net.daum.android.cafe.activity.notice.cafeaction.usecase;

import U7.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;
import net.daum.android.cafe.activity.notice.cafeaction.c;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemCompat;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;

public final class DeleteNoticeCafeActionUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final c a;

    public DeleteNoticeCafeActionUseCase(c c0) {
        A.checkNotNullParameter(c0, "repository");
        super();
        this.a = c0;
    }

    public final Object invoke(List list0, d d0) {
        return W.coroutineScope(new p(this, null) {
            final List $noticeCafeAction;
            private Object L$0;
            int label;

            {
                this.$noticeCafeAction = list0;
                DeleteNoticeCafeActionUseCase.this = deleteNoticeCafeActionUseCase0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2(this.$noticeCafeAction, DeleteNoticeCafeActionUseCase.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v0 = (V)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        DeleteNoticeCafeActionUseCase deleteNoticeCafeActionUseCase0 = DeleteNoticeCafeActionUseCase.this;
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.$noticeCafeAction, 10));
                        for(Object object2: this.$noticeCafeAction) {
                            arrayList0.add(l.async$default(v0, null, null, new p(((NoticeCafeItemCompat)object2), null) {
                                final NoticeCafeItemCompat $item;
                                int I$0;
                                Object L$0;
                                int label;

                                {
                                    DeleteNoticeCafeActionUseCase.this = deleteNoticeCafeActionUseCase0;
                                    this.$item = noticeCafeItemCompat0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2.1.1(DeleteNoticeCafeActionUseCase.this, this.$item, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            h h0 = DeleteNoticeCafeActionUseCase.this.a.deleteNoticeCafeAction(this.$item);
                                            h h1 = BaseUseCase.toAsyncState$default(DeleteNoticeCafeActionUseCase.this, h0, false, 1, null);
                                            net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2.1.1.invokeSuspend..inlined.firstState.1 deleteNoticeCafeActionUseCase$invoke$2$1$1$invokeSuspend$$inlined$firstState$10 = new p() {
                                                Object L$0;
                                                int label;

                                                {
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    d d1 = new net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2.1.1.invokeSuspend..inlined.firstState.1(d0);
                                                    d1.L$0 = object0;
                                                    return d1;
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((CafeAsyncState)object0), ((d)object1));
                                                }

                                                public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                                                    return ((net.daum.android.cafe.activity.notice.cafeaction.usecase.DeleteNoticeCafeActionUseCase.invoke.2.1.1.invokeSuspend..inlined.firstState.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                                                    if(this.label != 0) {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                    r.throwOnFailure(object0);
                                                    return cafeAsyncState0 instanceof Success || cafeAsyncState0 instanceof Error ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
                                                }
                                            };
                                            this.L$0 = null;
                                            this.I$0 = 0;
                                            this.label = 1;
                                            object0 = j.first(h1, deleteNoticeCafeActionUseCase$invoke$2$1$1$invokeSuspend$$inlined$firstState$10, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                            break;
                                        }
                                        case 1: {
                                            h h2 = (h)this.L$0;
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    if(!(((CafeAsyncState)object0) instanceof Success)) {
                                        object0 = null;
                                    }
                                    return ((CafeAsyncState)object0) != null ? this.$item : null;
                                }
                            }, 3, null));
                        }
                        this.L$0 = null;
                        this.label = 1;
                        object0 = AwaitKt.awaitAll(arrayList0, this);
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
}

