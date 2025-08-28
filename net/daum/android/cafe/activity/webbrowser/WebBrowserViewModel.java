package net.daum.android.cafe.activity.webbrowser;

import Hb.e;
import U7.p;
import android.os.Build.VERSION;
import androidx.lifecycle.D0;
import androidx.lifecycle.E0;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.l;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.util.S;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.t;
import v7.N;

public final class WebBrowserViewModel extends D0 implements CafeFlow {
    public static final int $stable = 8;
    public final X e;
    public final t f;
    public final S g;
    public final String h;
    public final String i;
    public final boolean j;
    public final boolean k;
    public final RetrofitManager l;
    public final e m;

    public WebBrowserViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "state");
        super();
        this.e = new X(c.INSTANCE);
        CafeFlow.Companion cafeFlow$Companion0 = CafeFlow.Companion;
        WebBrowserType webBrowserType0 = (WebBrowserType)r00.get("type");
        if(webBrowserType0 == null) {
            webBrowserType0 = WebBrowserType.Default;
        }
        this.f = cafeFlow$Companion0.stateFlow(new o(webBrowserType0, false, false, false, 14, null));
        this.g = S.Companion.getInstance();
        String s = (String)r00.get("returnUrl");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        this.h = s;
        String s2 = (String)r00.get("cancelUrl");
        if(s2 != null) {
            s1 = s2;
        }
        this.i = s1;
        Boolean boolean0 = (Boolean)r00.get("pcView");
        boolean z = false;
        this.j = boolean0 == null ? false : boolean0.booleanValue();
        Boolean boolean1 = (Boolean)r00.get("requestFocus");
        if(boolean1 != null) {
            z = boolean1.booleanValue();
        }
        this.k = z;
        this.l = new RetrofitManager();
        this.m = v.getCafeApi();
        l.launch$default(E0.getViewModelScope(this), null, null, new p(r00, null) {
            final r0 $state;
            int label;

            {
                WebBrowserViewModel.this = webBrowserViewModel0;
                this.$state = r00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.1(WebBrowserViewModel.this, this.$state, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(((o)((i)WebBrowserViewModel.this.getTabBarStateFlow()).getValue()).getType() == WebBrowserType.RecentNotice) {
                    WebBrowserViewModel.access$loadRecentNotice(WebBrowserViewModel.this);
                    return L.INSTANCE;
                }
                String s = (String)this.$state.get("url");
                WebBrowserViewModel.this.setUrl(s);
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public static final String access$getUrl(WebBrowserViewModel webBrowserViewModel0) {
        net.daum.android.cafe.activity.webbrowser.e e0 = (net.daum.android.cafe.activity.webbrowser.e)webBrowserViewModel0.getUrlInitStatus().getValue();
        return e0 instanceof net.daum.android.cafe.activity.webbrowser.d ? ((net.daum.android.cafe.activity.webbrowser.d)e0).getUrl() : null;
    }

    public static final void access$loadRecentNotice(WebBrowserViewModel webBrowserViewModel0) {
        webBrowserViewModel0.getClass();
        N n0 = webBrowserViewModel0.m.getEventInfo(Build.VERSION.SDK_INT, 6050101);
        A.checkNotNullExpressionValue(n0, "getEventInfo(...)");
        net.daum.android.cafe.activity.webbrowser.p p0 = new net.daum.android.cafe.activity.webbrowser.p(webBrowserViewModel0, 0);
        net.daum.android.cafe.activity.webbrowser.p p1 = new net.daum.android.cafe.activity.webbrowser.p(webBrowserViewModel0, 1);
        webBrowserViewModel0.l.subscribe(n0, p0, p1);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(net.daum.android.cafe.v5.presentation.base.r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    public final String getCancelUrl() {
        return this.i;
    }

    public final boolean getNeedRequestFocus() {
        return this.k;
    }

    public final boolean getPcView() {
        return this.j;
    }

    public final String getReturnUrl() {
        return this.h;
    }

    public final t getTabBarStateFlow() {
        return this.f;
    }

    public final androidx.lifecycle.S getUrlInitStatus() {
        return this.e;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(net.daum.android.cafe.v5.presentation.base.r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(net.daum.android.cafe.v5.presentation.base.r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    public final N0 onCloseClicked() {
        return l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            int label;

            {
                WebBrowserViewModel.this = webBrowserViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.onCloseClicked.1(WebBrowserViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.onCloseClicked.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                o o0 = (o)((i)WebBrowserViewModel.this.getTabBarStateFlow()).getValue();
                if(o0.getType() == WebBrowserType.NotOpenForever && o0.isDoNotOpen()) {
                    WebBrowserViewModel.this.g.putCloseEventForever(WebBrowserViewModel.access$getUrl(WebBrowserViewModel.this));
                    return L.INSTANCE;
                }
                if(o0.getType() == WebBrowserType.NotOpenToday && o0.isDoNotOpen()) {
                    WebBrowserViewModel.this.g.putCloseEventToday(WebBrowserViewModel.access$getUrl(WebBrowserViewModel.this));
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public final N0 setBackButtonEnabled(boolean z) {
        return l.launch$default(E0.getViewModelScope(this), null, null, new p(z, null) {
            final boolean $enabled;
            Object L$0;
            int label;

            {
                WebBrowserViewModel.this = webBrowserViewModel0;
                this.$enabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.setBackButtonEnabled.1(WebBrowserViewModel.this, this.$enabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.setBackButtonEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        o o0 = o.copy$default(((o)((i)WebBrowserViewModel.this.getTabBarStateFlow()).getValue()), null, false, this.$enabled, false, 11, null);
                        this.L$0 = null;
                        this.label = 1;
                        return WebBrowserViewModel.this.emit(WebBrowserViewModel.this.getTabBarStateFlow(), o0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        o o1 = (o)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final N0 setForwardButtonEnabled(boolean z) {
        return l.launch$default(E0.getViewModelScope(this), null, null, new p(z, null) {
            final boolean $enabled;
            Object L$0;
            int label;

            {
                WebBrowserViewModel.this = webBrowserViewModel0;
                this.$enabled = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.setForwardButtonEnabled.1(WebBrowserViewModel.this, this.$enabled, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.setForwardButtonEnabled.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        o o0 = o.copy$default(((o)((i)WebBrowserViewModel.this.getTabBarStateFlow()).getValue()), null, false, false, this.$enabled, 7, null);
                        this.L$0 = null;
                        this.label = 1;
                        return WebBrowserViewModel.this.emit(WebBrowserViewModel.this.getTabBarStateFlow(), o0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        o o1 = (o)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final void setUrl(String s) {
        net.daum.android.cafe.activity.webbrowser.d d0 = new net.daum.android.cafe.activity.webbrowser.d(s);
        this.e.setValue(d0);
    }

    public final N0 toggleDoNotOpen() {
        return l.launch$default(E0.getViewModelScope(this), null, null, new p(null) {
            Object L$0;
            int label;

            {
                WebBrowserViewModel.this = webBrowserViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.toggleDoNotOpen.1(WebBrowserViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.webbrowser.WebBrowserViewModel.toggleDoNotOpen.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        o o0 = (o)((i)WebBrowserViewModel.this.getTabBarStateFlow()).getValue();
                        o o1 = o.copy$default(o0, null, !o0.isDoNotOpen(), false, false, 13, null);
                        this.L$0 = null;
                        this.label = 1;
                        return WebBrowserViewModel.this.emit(WebBrowserViewModel.this.getTabBarStateFlow(), o1, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        o o2 = (o)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(net.daum.android.cafe.v5.presentation.base.r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

