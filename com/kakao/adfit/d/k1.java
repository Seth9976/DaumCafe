package com.kakao.adfit.d;

import U7.a;
import android.content.Context;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import com.kakao.adfit.a.c;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.ads.media.AdFitVideoAutoPlayPolicy;
import com.kakao.adfit.ads.talk.TalkNativeAdBinder.AdClickListener;
import com.kakao.adfit.ads.talk.TalkNativeAdBinder;
import com.kakao.adfit.ads.talk.TalkNativeAdLayout;
import com.kakao.adfit.n.k;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class k1 implements TalkNativeAdBinder {
    private final n1 a;
    private final String b;
    private AdFitVideoAutoPlayPolicy c;
    private final String d;
    private OnPrivateAdEventListener e;
    private AdClickListener f;
    private boolean g;
    private final c h;
    private l1 i;

    public k1(Context context0, n1 n10, a a0) {
        static final class com.kakao.adfit.d.k1.a extends Lambda implements a {
            final k1 a;

            public com.kakao.adfit.d.k1.a(k1 k10) {
                this.a = k10;
                super(0);
            }

            public final void a() {
                k1.a(this.a).h();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements a {
            final k1 a;

            public b(k1 k10) {
                this.a = k10;
                super(0);
            }

            public final void a() {
                k1.a(this.a).r();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.k1.c extends Lambda implements a {
            final k1 a;
            final a b;

            public com.kakao.adfit.d.k1.c(k1 k10, a a0) {
                this.a = k10;
                this.b = a0;
                super(0);
            }

            public final void a() {
                k1.a(this.a).a();
                a a0 = this.b;
                if(a0 != null) {
                    a0.invoke();
                }
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class d extends Lambda implements a {
            final k1 a;

            public d(k1 k10) {
                this.a = k10;
                super(0);
            }

            public final void a() {
                k1.a(this.a).u();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class e extends Lambda implements a {
            final k1 a;

            public e(k1 k10) {
                this.a = k10;
                super(0);
            }

            public final void a() {
                k1.a(this.a).i();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        public static final class f extends Lambda implements a {
            final Ref.ObjectRef a;
            final k1 b;

            public f(Ref.ObjectRef ref$ObjectRef0, k1 k10) {
                this.a = ref$ObjectRef0;
                this.b = k10;
                super(0);
            }

            public final void a() {
                k1.a(this.b).k();
                ((k)this.a.element).a();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(n10, "model");
        super();
        this.a = n10;
        this.b = n10.getName() + '@' + this.hashCode();
        this.c = AdFitVideoAutoPlayPolicy.Companion.default();
        this.d = n10.getFeedbackUrl();
        c c0 = new c(null, 1, null);
        c0.e().b(new com.kakao.adfit.d.k1.a(this));
        c0.c().b(new b(this));
        c0.f().b(new com.kakao.adfit.d.k1.c(this, a0));
        c0.a().b(new d(this));
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        ref$ObjectRef0.element = k.a.a();
        ref$ObjectRef0.element = c0.a().b(new f(ref$ObjectRef0, this));
        c0.d().b(new e(this));
        this.h = c0;
    }

    public k1(Context context0, n1 n10, a a0, int v, s s0) {
        if((v & 4) != 0) {
            a0 = null;
        }
        this(context0, n10, a0);
    }

    public static final n1 a(k1 k10) {
        return k10.a;
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final boolean a() {
        return this.g;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void bind(y y0, TalkNativeAdLayout talkNativeAdLayout0) {
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(talkNativeAdLayout0, "layout");
        if(this.isBound() && A.areEqual(this.getLayout(), talkNativeAdLayout0) && A.areEqual(talkNativeAdLayout0.getBinder(), this)) {
            return;
        }
        this.unbind();
        TalkNativeAdBinder talkNativeAdBinder0 = talkNativeAdLayout0.getBinder();
        if(talkNativeAdBinder0 != null) {
            talkNativeAdBinder0.unbind();
        }
        if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        talkNativeAdLayout0.setBinder$library_kakaoRelease(this);
        talkNativeAdLayout0.setAdUnitId$library_kakaoRelease(this.a.s());
        this.i = new l1(this, talkNativeAdLayout0, y0, this.a, this.h);
        com.kakao.adfit.n.f.a((this.b + " is bound. [layout = " + talkNativeAdLayout0.getName$library_kakaoRelease() + ']'));
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void block() {
        this.h.d().c();
        com.kakao.adfit.n.f.a((this.b + " is blocked."));
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void closeExpandableAdView() {
        l1 l10 = this.i;
        if(l10 != null) {
            l10.a();
        }
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public AdClickListener getAdClickListener() {
        return this.f;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public String getFeedbackUrl() {
        return this.d;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public TalkNativeAdLayout getLayout() {
        return this.i == null ? null : this.i.c();
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public OnPrivateAdEventListener getPrivateAdEventListener() {
        return this.e;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public AdFitVideoAutoPlayPolicy getVideoAutoPlayPolicy() {
        return this.c;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public boolean isBound() {
        return this.i != null;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void setAdClickListener(AdClickListener talkNativeAdBinder$AdClickListener0) {
        this.f = talkNativeAdBinder$AdClickListener0;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void setPrivateAdEventListener(OnPrivateAdEventListener onPrivateAdEventListener0) {
        this.e = onPrivateAdEventListener0;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void setVideoAutoPlayPolicy(AdFitVideoAutoPlayPolicy adFitVideoAutoPlayPolicy0) {
        A.checkNotNullParameter(adFitVideoAutoPlayPolicy0, "<set-?>");
        this.c = adFitVideoAutoPlayPolicy0;
    }

    @Override  // com.kakao.adfit.ads.talk.TalkNativeAdBinder
    public void unbind() {
        l1 l10 = this.i;
        if(l10 == null) {
            return;
        }
        this.i = null;
        l10.c().setBinder$library_kakaoRelease(null);
        l10.d();
        com.kakao.adfit.n.f.a((this.b + " is unbound. [layout = " + l10.c().getName$library_kakaoRelease() + ']'));
    }
}

