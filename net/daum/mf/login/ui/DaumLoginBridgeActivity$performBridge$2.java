package net.daum.mf.login.ui;

import O7.d;
import U7.p;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.G;
import com.kakao.sdk.auth.model.OAuthToken;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.mf.login.api.DaumLoginKakaoApi;
import net.daum.mf.login.ui.login.DaumLoginInfoActivity;
import net.daum.mf.login.ui.web.DaumLoginMailCreationActivity;

@d(c = "net.daum.mf.login.ui.DaumLoginBridgeActivity$performBridge$2", f = "DaumLoginBridgeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;", "mode", "Lkotlin/L;", "<anonymous>", "(Lnet/daum/mf/login/ui/DaumLoginBridgeUiMode;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginBridgeActivity.performBridge.2 extends SuspendLambda implements p {
    final Bundle $savedInstanceState;
    Object L$0;
    int label;

    public DaumLoginBridgeActivity.performBridge.2(DaumLoginBridgeActivity daumLoginBridgeActivity0, Bundle bundle0, kotlin.coroutines.d d0) {
        DaumLoginBridgeActivity.this = daumLoginBridgeActivity0;
        this.$savedInstanceState = bundle0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DaumLoginBridgeActivity.performBridge.2(DaumLoginBridgeActivity.this, this.$savedInstanceState, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((DaumLoginBridgeUiMode)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(DaumLoginBridgeUiMode daumLoginBridgeUiMode0, kotlin.coroutines.d d0) {
        return ((DaumLoginBridgeActivity.performBridge.2)this.create(daumLoginBridgeUiMode0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        DaumLoginBridgeUiMode daumLoginBridgeUiMode0 = (DaumLoginBridgeUiMode)this.L$0;
        DaumLoginBridgeActivity.access$getViewModel(DaumLoginBridgeActivity.this).consumeMode();
        if(daumLoginBridgeUiMode0 instanceof ShowLoginInfo) {
            if(this.$savedInstanceState == null && !daumLoginBridgeUiMode0.isRestored()) {
                DaumLoginBridgeActivity.access$getLauncher$p(DaumLoginBridgeActivity.this).launch(new Intent(DaumLoginBridgeActivity.this, DaumLoginInfoActivity.class));
                return L.INSTANCE;
            }
        }
        else if(daumLoginBridgeUiMode0 instanceof TryLogin) {
            if(daumLoginBridgeUiMode0.isRestored()) {
                DaumLoginBridgeActivity.access$onFailure(DaumLoginBridgeActivity.this);
                return L.INSTANCE;
            }
            if(this.$savedInstanceState == null) {
                l.launch$default(G.getLifecycleScope(DaumLoginBridgeActivity.this), null, null, new p(null) {
                    int label;

                    {
                        DaumLoginBridgeActivity.this = daumLoginBridgeActivity0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.mf.login.ui.DaumLoginBridgeActivity.performBridge.2.1(DaumLoginBridgeActivity.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.mf.login.ui.DaumLoginBridgeActivity.performBridge.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object2;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                object2 = DaumLoginKakaoApi.login-0E7RQCE$default(DaumLoginKakaoApi.INSTANCE, DaumLoginBridgeActivity.this, null, this, 2, null);
                                if(object2 == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                object2 = ((Result)object0).unbox-impl();
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        DaumLoginBridgeViewModel daumLoginBridgeViewModel0 = DaumLoginBridgeActivity.access$getViewModel(DaumLoginBridgeActivity.this);
                        if(Result.isSuccess-impl(object2)) {
                            daumLoginBridgeViewModel0.performLogin(((OAuthToken)object2));
                        }
                        DaumLoginBridgeViewModel daumLoginBridgeViewModel1 = DaumLoginBridgeActivity.access$getViewModel(DaumLoginBridgeActivity.this);
                        Throwable throwable0 = Result.exceptionOrNull-impl(object2);
                        if(throwable0 != null) {
                            daumLoginBridgeViewModel1.onFailureLogin(throwable0);
                        }
                        return L.INSTANCE;
                    }
                }, 3, null);
                return L.INSTANCE;
            }
        }
        else if(daumLoginBridgeUiMode0 instanceof IntegrateAccount) {
            if(daumLoginBridgeUiMode0.isRestored()) {
                DaumLoginBridgeActivity.access$onFailure(DaumLoginBridgeActivity.this);
                return L.INSTANCE;
            }
            if(this.$savedInstanceState == null) {
                l.launch$default(G.getLifecycleScope(DaumLoginBridgeActivity.this), null, null, new p(null) {
                    int label;

                    {
                        DaumLoginBridgeActivity.this = daumLoginBridgeActivity0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.mf.login.ui.DaumLoginBridgeActivity.performBridge.2.2(DaumLoginBridgeActivity.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.mf.login.ui.DaumLoginBridgeActivity.performBridge.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object2;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                object2 = DaumLoginKakaoApi.INSTANCE.unifyDaum-gIAlu-s(DaumLoginBridgeActivity.this, this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                object2 = ((Result)object0).unbox-impl();
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        DaumLoginBridgeViewModel daumLoginBridgeViewModel0 = DaumLoginBridgeActivity.access$getViewModel(DaumLoginBridgeActivity.this);
                        if(Result.isSuccess-impl(object2)) {
                            daumLoginBridgeViewModel0.performLogin(((OAuthToken)object2));
                        }
                        DaumLoginBridgeViewModel daumLoginBridgeViewModel1 = DaumLoginBridgeActivity.access$getViewModel(DaumLoginBridgeActivity.this);
                        Throwable throwable0 = Result.exceptionOrNull-impl(object2);
                        if(throwable0 != null) {
                            daumLoginBridgeViewModel1.onFailureLogin(throwable0);
                        }
                        return L.INSTANCE;
                    }
                }, 3, null);
                return L.INSTANCE;
            }
        }
        else if(daumLoginBridgeUiMode0 instanceof CreateMail && this.$savedInstanceState == null && !daumLoginBridgeUiMode0.isRestored()) {
            DaumLoginMailCreationActivity.Companion.launch(DaumLoginBridgeActivity.this, DaumLoginBridgeActivity.access$getLauncher$p(DaumLoginBridgeActivity.this));
        }
        return L.INSTANCE;
    }
}

