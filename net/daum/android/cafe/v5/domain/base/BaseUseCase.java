package net.daum.android.cafe.v5.domain.base;

import U7.l;
import U7.p;
import U7.q;
import java.io.IOException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeErrorCompatException;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import okhttp3.H0;
import retrofit2.HttpException;
import retrofit2.d0;

public class BaseUseCase {
    public static final int $stable;
    public static final c Companion;

    static {
        BaseUseCase.Companion = new c(null);
    }

    public BaseUseCase() {
        super();
    }

    public final void sendErrorLog(Throwable throwable0, boolean z) {
        A.checkNotNullParameter(throwable0, "throwable");
        if(z) {
            net.daum.android.cafe.external.retrofit.c.INSTANCE.sendErrorLog(throwable0);
        }
    }

    public final h toAsyncState(h h0, boolean z) {
        A.checkNotNullParameter(h0, "<this>");
        return this.toAsyncState(h0, z, new l() {
            int label;

            {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.1(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return null;
            }
        }, new l() {
            int label;

            {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.2(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return null;
            }
        }, new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.3(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.3)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return object1;
            }
        });
    }

    public final h toAsyncState(h h0, boolean z, l l0, l l1, p p0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "loading");
        A.checkNotNullParameter(l1, "error");
        A.checkNotNullParameter(p0, "success");
        return j.catch(j.onStart(new net.daum.android.cafe.v5.domain.base.d(h0, p0), new p(null) {
            final l $loading;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$loading = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.7(this.$loading, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.7)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i1;
                i i0 = (i)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.L$1 = i0;
                        this.label = 1;
                        object0 = this.$loading.invoke(this);
                        if(object0 == object1) {
                            return object1;
                        }
                        i1 = i0;
                        break;
                    }
                    case 1: {
                        i1 = (i)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                Loading cafeAsyncState$Loading0 = new Loading(object0);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                return i1.emit(cafeAsyncState$Loading0, this) == object1 ? object1 : L.INSTANCE;
            }
        }), new q(this, l1, null) {
            final l $error;
            final boolean $shouldSendLog;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$shouldSendLog = z;
                BaseUseCase.this = baseUseCase0;
                this.$error = l0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.8 baseUseCase$toAsyncState$80 = new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.8(this.$shouldSendLog, BaseUseCase.this, this.$error, d0);
                baseUseCase$toAsyncState$80.L$0 = i0;
                baseUseCase$toAsyncState$80.L$1 = throwable0;
                return baseUseCase$toAsyncState$80.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i1;
                Object object3;
                B b2;
                B b1;
                String s1;
                i i0 = (i)this.L$0;
                Throwable throwable0 = (Throwable)this.L$1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(throwable0 instanceof HttpException) {
                            if(this.$shouldSendLog) {
                                String s = BaseUseCase.this.getClass().getSimpleName();
                                W.INSTANCE.logException(s, throwable0);
                            }
                            c c0 = BaseUseCase.Companion;
                            d0 d00 = ((HttpException)throwable0).response();
                            if(d00 == null) {
                                s1 = "";
                            }
                            else {
                                H0 h00 = d00.errorBody();
                                if(h00 == null) {
                                    s1 = "";
                                }
                                else {
                                    s1 = h00.string();
                                    if(s1 == null) {
                                        s1 = "";
                                    }
                                }
                            }
                            b1 = c0.createHttpError(s1, ((HttpException)throwable0).code());
                        }
                        else if(throwable0 instanceof CafeErrorCompatException) {
                            Throwable throwable1 = ((CafeErrorCompatException)throwable0).getThrowable();
                            boolean z = ((CafeErrorCompatException)throwable0).isSendRequired();
                            BaseUseCase.this.sendErrorLog(throwable1, z);
                            b1 = new net.daum.android.cafe.v5.domain.base.q(null, 1, null);
                            ((net.daum.android.cafe.v5.domain.base.q)b1).setThrowable(((CafeErrorCompatException)throwable0).getThrowable());
                        }
                        else if(throwable0 instanceof IOException) {
                            b1 = new x();
                        }
                        else {
                            b1 = new t(null, null, 3, null);
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = b1;
                        this.L$3 = i0;
                        this.label = 1;
                        Object object2 = this.$error.invoke(this);
                        if(object2 == object1) {
                            return object1;
                        }
                        b2 = b1;
                        object3 = object2;
                        i1 = i0;
                        break;
                    }
                    case 1: {
                        i1 = (i)this.L$3;
                        b2 = (B)this.L$2;
                        r.throwOnFailure(object0);
                        object3 = object0;
                        break;
                    }
                    case 2: {
                        B b0 = (B)this.L$2;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                Error cafeAsyncState$Error0 = new Error(OcafeError.Companion.error(b2), object3, false, 4, null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                return i1.emit(cafeAsyncState$Error0, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    public static h toAsyncState$default(BaseUseCase baseUseCase0, h h0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAsyncState");
        }
        if((v & 1) != 0) {
            z = false;
        }
        return baseUseCase0.toAsyncState(h0, z);
    }

    public static h toAsyncState$default(BaseUseCase baseUseCase0, h h0, boolean z, l l0, l l1, p p0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAsyncState");
        }
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            l0 = new l(null) {
                int label;

                {
                    super(1, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(d d0) {
                    return new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.4(d0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((d)object0));
                }

                public final Object invoke(d d0) {
                    return ((net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.4)this.create(d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return null;
                }
            };
        }
        if((v & 4) != 0) {
            l1 = new l(null) {
                int label;

                {
                    super(1, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(d d0) {
                    return new net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.5(d0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((d)object0));
                }

                public final Object invoke(d d0) {
                    return ((net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState.5)this.create(d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    return null;
                }
            };
        }
        return baseUseCase0.toAsyncState(h0, z, l0, l1, p0);
    }
}

