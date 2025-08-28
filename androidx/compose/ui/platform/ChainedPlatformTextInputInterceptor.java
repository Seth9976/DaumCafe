package androidx.compose.ui.platform;

import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.SessionMutex;
import androidx.compose.ui.node.X0;
import com.google.common.base.z;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class ChainedPlatformTextInputInterceptor {
    public final ChainedPlatformTextInputInterceptor a;
    public final D0 b;

    public ChainedPlatformTextInputInterceptor(Y0 y00, ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0) {
        super();
        this.a = chainedPlatformTextInputInterceptor0;
        this.b = S1.mutableStateOf$default(y00, null, 2, null);
    }

    public static final Y0 access$getInterceptor(ChainedPlatformTextInputInterceptor chainedPlatformTextInputInterceptor0) {
        z.y(chainedPlatformTextInputInterceptor0.b.getValue());
        return null;
    }

    public final Object textInputSession(X0 x00, p p0, d d0) {
        androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.1 chainedPlatformTextInputInterceptor$textInputSession$10;
        if(d0 instanceof androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.1) {
            chainedPlatformTextInputInterceptor$textInputSession$10 = (androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.1)d0;
            int v = chainedPlatformTextInputInterceptor$textInputSession$10.label;
            if((v & 0x80000000) == 0) {
                chainedPlatformTextInputInterceptor$textInputSession$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        ChainedPlatformTextInputInterceptor.this = chainedPlatformTextInputInterceptor0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ChainedPlatformTextInputInterceptor.this.textInputSession(null, null, this);
                    }
                };
            }
            else {
                chainedPlatformTextInputInterceptor$textInputSession$10.label = v ^ 0x80000000;
            }
        }
        else {
            chainedPlatformTextInputInterceptor$textInputSession$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    ChainedPlatformTextInputInterceptor.this = chainedPlatformTextInputInterceptor0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ChainedPlatformTextInputInterceptor.this.textInputSession(null, null, this);
                }
            };
        }
        Object object0 = chainedPlatformTextInputInterceptor$textInputSession$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(chainedPlatformTextInputInterceptor$textInputSession$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2 chainedPlatformTextInputInterceptor$textInputSession$20 = new p(this, null) {
                    final p $session;
                    private Object L$0;
                    int label;

                    {
                        this.$session = p0;
                        ChainedPlatformTextInputInterceptor.this = chainedPlatformTextInputInterceptor0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2(this.$session, ChainedPlatformTextInputInterceptor.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(c1 c10, d d0) {
                        return ((androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor.textInputSession.2)this.create(c10, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((c1)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1 chainedPlatformTextInputInterceptor$textInputSession$2$scope$10 = new ChainedPlatformTextInputInterceptor.textInputSession.2.scope.1(((c1)this.L$0), SessionMutex.constructor-impl(), ChainedPlatformTextInputInterceptor.this);
                                this.label = 1;
                                if(this.$session.invoke(chainedPlatformTextInputInterceptor$textInputSession$2$scope$10, this) == object1) {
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
                    }
                };
                chainedPlatformTextInputInterceptor$textInputSession$10.label = 1;
                if(PlatformTextInputModifierNodeKt.access$interceptedTextInputSession(x00, this.a, chainedPlatformTextInputInterceptor$textInputSession$20, chainedPlatformTextInputInterceptor$textInputSession$10) == object1) {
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
    }

    public final void updateInterceptor(Y0 y00) {
        this.b.setValue(y00);
    }
}

