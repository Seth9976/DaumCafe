package androidx.compose.ui.platform;

import U7.l;
import U7.p;
import android.view.View;
import androidx.compose.runtime.N1;
import androidx.compose.ui.SessionMutex;
import com.google.common.base.z;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1 implements c1 {
    public final c1 b;
    public final c1 c;
    public final AtomicReference d;
    public final ChainedPlatformTextInputInterceptor e;

    public ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1(c1 c10, AtomicReference atomicReference0, ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0) {
        super();
        this.c = c10;
        this.d = atomicReference0;
        this.e = chainedPlatformTextInputInterceptor0;
        this.b = c10;
    }

    @Override  // androidx.compose.ui.platform.c1
    public m getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override  // androidx.compose.ui.platform.c1
    public View getView() {
        return this.b.getView();
    }

    @Override  // androidx.compose.ui.platform.c1
    public Object startInputMethod(Z0 z00, d d0) {
        androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.1 chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10;
        if(d0 instanceof androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.1) {
            chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10 = (androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.1)d0;
            int v = chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10.label;
            if((v & 0x80000000) == 0) {
                chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.this = chainedPlatformTextInputInterceptor$textInputSession$2$scope$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.this.startInputMethod(null, this);
                    }
                };
            }
            else {
                chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10.label = v ^ 0x80000000;
            }
        }
        else {
            chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.this = chainedPlatformTextInputInterceptor$textInputSession$2$scope$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.this.startInputMethod(null, this);
                }
            };
        }
        Object object0 = chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.3 chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$30 = new p(z00, this.c, null) {
                    final c1 $parentSession;
                    final Z0 $request;
                    int label;

                    {
                        ChainedPlatformTextInputInterceptor.this = chainedPlatformTextInputInterceptor0;
                        this.$request = z00;
                        this.$parentSession = c10;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.3(ChainedPlatformTextInputInterceptor.this, this.$request, this.$parentSession, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((L)object0), ((d)object1));
                    }

                    public final Object invoke(L l0, d d0) {
                        return ((androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.3)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                h h0 = N1.snapshotFlow(new U7.a() {
                                    {
                                        ChainedPlatformTextInputInterceptor.this = chainedPlatformTextInputInterceptor0;
                                        super(0);
                                    }

                                    public final Y0 invoke() {
                                        ChainedPlatformTextInputInterceptor.access$getInterceptor(ChainedPlatformTextInputInterceptor.this);
                                        return null;
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return null;
                                    }
                                });
                                androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.3.2 chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$20 = new p(this.$parentSession, null) {
                                    final c1 $parentSession;
                                    final Z0 $request;
                                    Object L$0;
                                    int label;

                                    {
                                        this.$request = z00;
                                        this.$parentSession = c10;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.3.2(this.$request, this.$parentSession, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(Y0 y00, d d0) {
                                        return ((androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.3.2)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        z.y(object0);
                                        return this.invoke(null, ((d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                z.y(this.L$0);
                                                this.label = 1;
                                                throw null;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                throw new KotlinNothingValueException();
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                    }
                                };
                                this.label = 1;
                                if(j.collectLatest(h0, chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$20, this) == object1) {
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
                        throw new IllegalStateException("Interceptors flow should never terminate.");
                    }
                };
                chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10.label = 1;
                if(SessionMutex.withSessionCancellingPrevious-impl(this.d, androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.2.INSTANCE, chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$30, chainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$10) == object1) {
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
        throw new KotlinNothingValueException();

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/V;", "it", "Lkotlin/L;", "invoke", "(Lkotlinx/coroutines/V;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.2 extends Lambda implements l {
            public static final androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.2 INSTANCE;

            static {
                androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.2.INSTANCE = new androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.2();
            }

            public androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1.startInputMethod.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((V)object0));
                return L.INSTANCE;
            }

            public final void invoke(V v0) {
            }
        }

    }
}

