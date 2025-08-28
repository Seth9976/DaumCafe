package net.daum.android.cafe.external.retrofit;

import U7.p;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.k;
import net.daum.android.cafe.login.LoginFacade;
import okhttp3.D0;
import okhttp3.e0;
import okhttp3.h0;
import okhttp3.w0;

public final class HeaderInterceptor implements h0 {
    public static final int $stable;
    public final LoginStatus a;

    public HeaderInterceptor() {
        this(null, 1, null);
    }

    public HeaderInterceptor(LoginStatus loginStatus0) {
        A.checkNotNullParameter(loginStatus0, "loginStatus");
        super();
        this.a = loginStatus0;
    }

    public HeaderInterceptor(LoginStatus loginStatus0, int v, s s0) {
        if((v & 1) != 0) {
            loginStatus0 = LoginStatus.NEED_LOGIN;
        }
        this(loginStatus0);
    }

    public final HeaderInterceptor copy(LoginStatus loginStatus0) {
        A.checkNotNullParameter(loginStatus0, "loginStatus");
        return new HeaderInterceptor(loginStatus0);
    }

    public static HeaderInterceptor copy$default(HeaderInterceptor headerInterceptor0, LoginStatus loginStatus0, int v, Object object0) {
        if((v & 1) != 0) {
            loginStatus0 = headerInterceptor0.a;
        }
        return headerInterceptor0.copy(loginStatus0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HeaderInterceptor ? this.a == ((HeaderInterceptor)object0).a : false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // okhttp3.h0
    public D0 intercept(e0 e00) {
        A.checkNotNullParameter(e00, "chain");
        switch(h.$EnumSwitchMapping$0[this.a.ordinal()]) {
            case 1: {
                return (D0)k.runBlocking$default(null, new p(null) {
                    final e0 $chain;
                    int label;

                    {
                        this.$chain = e00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.external.retrofit.HeaderInterceptor.intercept.1(this.$chain, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.external.retrofit.HeaderInterceptor.intercept.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                net.daum.android.cafe.external.retrofit.HeaderInterceptor.intercept.1.1 headerInterceptor$intercept$1$10 = new p() {
                                    int label;

                                    {
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new net.daum.android.cafe.external.retrofit.HeaderInterceptor.intercept.1.1(d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((net.daum.android.cafe.external.retrofit.HeaderInterceptor.intercept.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                object0 = LoginFacade.INSTANCE.awaitLoginResult(this);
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
                                };
                                this.label = 1;
                                if(TimeoutKt.withTimeoutOrNull(5000L, headerInterceptor$intercept$1$10, this) == object1) {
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
                        w0 w00 = i.access$createRequestBuilder(this.$chain).build();
                        return ((ce.i)this.$chain).proceed(w00);
                    }
                }, 1, null);
            }
            case 2: {
                return ((ce.i)e00).proceed(i.access$createRequestBuilder(e00).build());
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override
    public String toString() {
        return "HeaderInterceptor(loginStatus=" + this.a + ")";
    }
}

