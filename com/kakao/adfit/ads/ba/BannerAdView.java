package com.kakao.adfit.ads.ba;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.adfit.a.l;
import com.kakao.adfit.a.m;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.ads.AdListener;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.b.a.d;
import com.kakao.adfit.b.c;
import com.kakao.adfit.b.e;
import com.kakao.adfit.b.f;
import com.kakao.adfit.n.a0;
import com.kakao.adfit.n.h0;
import com.kakao.adfit.n.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 U2\u00020\u0001:\u0001CB\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001A\u00020\f2\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\f2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001A\u00020\f2\b\u0010\u0013\u001A\u0004\u0018\u00010\u000FH\u0007\u00A2\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001A\u00020\f2\u0006\u0010\u0016\u001A\u00020\u0015\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001A\u001A\u00020\f2\u0006\u0010\u0019\u001A\u00020\u0006H\u0007\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0015\u0010\u001D\u001A\u00020\f2\u0006\u0010\u001C\u001A\u00020\u0006\u00A2\u0006\u0004\b\u001D\u0010\u001BJ!\u0010 \u001A\u00020\f2\b\u0010\u001E\u001A\u0004\u0018\u00010\u000F2\b\u0010\u001F\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b \u0010!J\u000F\u0010#\u001A\u0004\u0018\u00010\"\u00A2\u0006\u0004\b#\u0010$J\u0019\u0010\'\u001A\u00020\f2\b\u0010&\u001A\u0004\u0018\u00010%H\u0016\u00A2\u0006\u0004\b\'\u0010(J!\u0010\'\u001A\u00020\f2\u0006\u0010)\u001A\u00020\u00062\b\u0010&\u001A\u0004\u0018\u00010%H\u0016\u00A2\u0006\u0004\b\'\u0010*J\r\u0010+\u001A\u00020\f\u00A2\u0006\u0004\b+\u0010,J\r\u0010-\u001A\u00020\f\u00A2\u0006\u0004\b-\u0010,J\r\u0010.\u001A\u00020\f\u00A2\u0006\u0004\b.\u0010,J\r\u0010/\u001A\u00020\f\u00A2\u0006\u0004\b/\u0010,J\u000F\u00100\u001A\u00020\fH\u0014\u00A2\u0006\u0004\b0\u0010,J\u000F\u00101\u001A\u00020\fH\u0014\u00A2\u0006\u0004\b1\u0010,J\u0017\u00103\u001A\u00020\f2\u0006\u00102\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b3\u0010\u001BJ\u001F\u00106\u001A\u00020\f2\u0006\u00105\u001A\u0002042\u0006\u00102\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b6\u00107J\u0017\u00109\u001A\u00020\f2\u0006\u00108\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b9\u0010\u0018J7\u0010?\u001A\u00020\f2\u0006\u0010:\u001A\u00020\u00152\u0006\u0010;\u001A\u00020\u00062\u0006\u0010<\u001A\u00020\u00062\u0006\u0010=\u001A\u00020\u00062\u0006\u0010>\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b?\u0010@J\u0017\u0010C\u001A\u00020\f2\u0006\u0010B\u001A\u00020AH\u0002\u00A2\u0006\u0004\bC\u0010DR\u0016\u0010\u001E\u001A\u00020\u000F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bC\u0010ER\u0016\u0010I\u001A\u00020F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001A\u00020\u00158\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010B\u001A\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001A\u00020O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001A\u00020\u00158\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bS\u0010K\u00A8\u0006V"}, d2 = {"Lcom/kakao/adfit/ads/ba/BannerAdView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/adfit/ads/AdListener;", "listener", "Lkotlin/L;", "setAdListener", "(Lcom/kakao/adfit/ads/AdListener;)V", "", "id", "setClientId", "(Ljava/lang/String;)V", "adSize", "setAdUnitSize", "", "enabled", "setTestMode", "(Z)V", "sec", "setRequestInterval", "(I)V", "ms", "setTimeout", "name", "value", "putExtra", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "", "tag", "setTag", "(Ljava/lang/Object;)V", "key", "(ILjava/lang/Object;)V", "loadAd", "()V", "resume", "pause", "destroy", "onAttachedToWindow", "onDetachedFromWindow", "visibility", "onWindowVisibilityChanged", "Landroid/view/View;", "changedView", "onVisibilityChanged", "(Landroid/view/View;I)V", "focus", "onWindowFocusChanged", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "Lcom/kakao/adfit/b/e;", "bannerAd", "a", "(Lcom/kakao/adfit/b/e;)V", "Ljava/lang/String;", "Lcom/kakao/adfit/ads/ba/a;", "b", "Lcom/kakao/adfit/ads/ba/a;", "webViewHolder", "c", "Z", "_isAttached", "d", "Lcom/kakao/adfit/b/e;", "Lcom/kakao/adfit/b/f;", "e", "Lcom/kakao/adfit/b/f;", "presenter", "f", "fieldInitialized", "Companion", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class BannerAdView extends RelativeLayout {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final void a(View view0, int v) {
            A.checkNotNullParameter(view0, "<this>");
            view0.setBackgroundColor(v);
        }

        public final void a(TextView textView0, int v) {
            A.checkNotNullParameter(textView0, "<this>");
            textView0.setTextColor(v);
        }
    }

    public static final a Companion;
    private String a;
    private com.kakao.adfit.ads.ba.a b;
    private boolean c;
    private e d;
    private final f e;
    private boolean f;

    static {
        BannerAdView.Companion = new a(null);
    }

    public BannerAdView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public BannerAdView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public BannerAdView(Context context0, AttributeSet attributeSet0, int v) {
        public static final class b implements c {
            final Context a;
            final BannerAdView b;

            public b(Context context0, BannerAdView bannerAdView0) {
                this.a = context0;
                this.b = bannerAdView0;
                super();
            }

            @Override  // com.kakao.adfit.b.c
            public Context a() {
                return this.a;
            }

            @Override  // com.kakao.adfit.b.c
            public h0 a(e e0, U7.a a0) {
                static final class com.kakao.adfit.ads.ba.BannerAdView.b.a extends Lambda implements U7.a {
                    final U7.a a;

                    public com.kakao.adfit.ads.ba.BannerAdView.b.a(U7.a a0) {
                        this.a = a0;
                        super(0);
                    }

                    public final void a() {
                        this.a.invoke();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.a();
                        return L.INSTANCE;
                    }
                }

                A.checkNotNullParameter(e0, "bannerAd");
                A.checkNotNullParameter(a0, "onViewable");
                com.kakao.adfit.n.h0.a h0$a0 = new com.kakao.adfit.n.h0.a(BannerAdView.access$getName$p(this.b), this.b);
                Context context0 = this.a;
                d a$d0 = e0.f();
                if(a$d0 instanceof com.kakao.adfit.b.a.c) {
                    h0$a0.b(j.a(context0, ((com.kakao.adfit.b.a.c)a$d0).b()));
                    h0$a0.a(W7.d.roundToInt(j.a(context0, ((float)(((com.kakao.adfit.b.a.c)a$d0).a() * ((com.kakao.adfit.b.a.c)a$d0).b())) / ((float)((com.kakao.adfit.b.a.c)a$d0).c()))));
                }
                else if(a$d0 instanceof com.kakao.adfit.b.a.b) {
                    h0$a0.b(j.a(context0, ((com.kakao.adfit.b.a.b)a$d0).b()));
                    h0$a0.a(j.a(context0, ((com.kakao.adfit.b.a.b)a$d0).a()));
                }
                l l0 = e0.g();
                if(l0 != null) {
                    Long long0 = l0.b();
                    h0$a0.a((long0 == null ? 1000L : ((long)long0)));
                    Float float0 = l0.a();
                    h0$a0.a((float0 == null ? 0.5f : ((float)float0)));
                }
                return h0$a0.a(new com.kakao.adfit.ads.ba.BannerAdView.b.a(a0)).a();
            }

            @Override  // com.kakao.adfit.b.c
            public void a(e e0) {
                A.checkNotNullParameter(e0, "bannerAd");
                BannerAdView.access$setBannerAd$p(this.b, e0);
                BannerAdView.access$createAdWebView(this.b, e0);
            }

            @Override  // com.kakao.adfit.b.c
            public boolean b() {
                return this.b.hasWindowFocus();
            }

            // 去混淆评级： 低(20)
            @Override  // com.kakao.adfit.b.c
            public boolean c() {
                return BannerAdView.access$get_isAttached$p(this.b) && this.b.isAttachedToWindow();
            }

            @Override  // com.kakao.adfit.b.c
            public int d() {
                return this.b.getMeasuredWidth();
            }

            @Override  // com.kakao.adfit.b.c
            public int e() {
                return this.b.getMeasuredHeight();
            }

            @Override  // com.kakao.adfit.b.c
            public void f() {
                BannerAdView.access$getWebViewHolder$p(this.b).a();
            }

            @Override  // com.kakao.adfit.b.c
            public boolean g() {
                return this.b.getVisibility() == 0;
            }

            @Override  // com.kakao.adfit.b.c
            public boolean h() {
                return this.b.getWindowVisibility() == 0;
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.a = "BannerAdView@" + this.hashCode();
        this.b = new com.kakao.adfit.ads.ba.a(this);
        this.e = new f(new b(context0, this), null, 2, null);
        this.f = true;
        this.setFocusable(true);
        this.setFocusableInTouchMode(true);
        this.setHorizontalScrollBarEnabled(false);
        this.setVerticalScrollBarEnabled(false);
        this.setBackground(null);
        this.setPadding(0, 0, 0, 0);
        if(this.isInEditMode()) {
            TextView textView0 = new TextView(this.getContext());
            textView0.setText("AdFit Ad Area");
            textView0.setTextSize(j.a(context0, 25.0f));
            BannerAdView.Companion.a(textView0, -1);
            textView0.setGravity(17);
            int v1 = Color.argb(0xFF, 0, 0x99, 204);
            BannerAdView.Companion.a(textView0, v1);
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-1, -1);
            relativeLayout$LayoutParams0.addRule(13);
            textView0.setLayoutParams(relativeLayout$LayoutParams0);
            this.addView(textView0);
            return;
        }
        if(!(context0 instanceof Activity)) {
            throw new IllegalArgumentException("Context must be Activity context!");
        }
        a0.a.b(context0);
        if(attributeSet0 != null) {
            String s = attributeSet0.getAttributeValue(null, "clientId");
            if(s != null && !T.isBlank(s) == 1) {
                this.setClientId(s);
            }
        }
        com.kakao.adfit.n.f.a("initialize");
    }

    public BannerAdView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private static final void a(m m0, BannerAdView bannerAdView0, e e0) {
        A.checkNotNullParameter(bannerAdView0, "this$0");
        A.checkNotNullParameter(e0, "$bannerAd");
        if(m0.a()) {
            return;
        }
        bannerAdView0.b.a();
        bannerAdView0.b = new com.kakao.adfit.ads.ba.a(bannerAdView0);
        if(A.areEqual(bannerAdView0.d, e0)) {
            bannerAdView0.a(e0);
        }
    }

    private static final void a(m m0, BannerAdView bannerAdView0, e e0, String s) {
        A.checkNotNullParameter(bannerAdView0, "this$0");
        A.checkNotNullParameter(e0, "$bannerAd");
        if(m0.a()) {
            return;
        }
        bannerAdView0.e.a(e0);
    }

    private final void a(e e0) {
        m m0;
        if(this.b.c()) {
            return;
        }
        try {
            m0 = this.b.a(this.getContext());
        }
        catch(Throwable throwable0) {
            this.e.a(e0, AdError.FAIL_TO_DRAW, "Failed to create a WebView: " + throwable0);
            return;
        }
        d a$d0 = e0.f();
        int v = -1;
        if(a$d0 instanceof com.kakao.adfit.b.a.c) {
            m0.a(((com.kakao.adfit.b.a.c)a$d0).c(), ((com.kakao.adfit.b.a.c)a$d0).a());
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            m0.setMinimumWidth(j.a(context0, ((com.kakao.adfit.b.a.c)a$d0).b()));
            Context context1 = this.getContext();
            A.checkNotNullExpressionValue(context1, "context");
            m0.setMinimumHeight(W7.d.roundToInt(j.a(context1, ((float)(((com.kakao.adfit.b.a.c)a$d0).a() * ((com.kakao.adfit.b.a.c)a$d0).b())) / ((float)((com.kakao.adfit.b.a.c)a$d0).c()))));
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-1, -1);
            relativeLayout$LayoutParams0.addRule(13);
            m0.setLayoutParams(relativeLayout$LayoutParams0);
        }
        else if(a$d0 instanceof com.kakao.adfit.b.a.b) {
            if(((com.kakao.adfit.b.a.b)a$d0).b() != 320) {
                Context context2 = this.getContext();
                A.checkNotNullExpressionValue(context2, "context");
                v = j.a(context2, ((com.kakao.adfit.b.a.b)a$d0).b());
            }
            Context context3 = this.getContext();
            A.checkNotNullExpressionValue(context3, "context");
            RelativeLayout.LayoutParams relativeLayout$LayoutParams1 = new RelativeLayout.LayoutParams(v, j.a(context3, ((com.kakao.adfit.b.a.b)a$d0).a()));
            relativeLayout$LayoutParams1.addRule(13);
            m0.setLayoutParams(relativeLayout$LayoutParams1);
        }
        Object object0 = this.getTag(id.adfit_private);
        if(object0 instanceof OnPrivateAdEventListener) {
            m0.setOnPrivateAdEventListener(((OnPrivateAdEventListener)object0));
        }
        Object object1 = this.getTag(id.adfit_dev_arg1);
        if(object1 instanceof String && !T.isBlank(((CharSequence)object1))) {
            m0.setTag(id.adfit_dev_arg1, object1);
        }
        m0.setOnPageLoadListener(new com.kakao.adfit.ads.ba.b(m0, this, e0, 0));
        m0.setOnPageErrorListener(new com.kakao.adfit.ads.ba.b(m0, this, e0, 1));
        m0.setOnNewPageOpenListener(new com.kakao.adfit.ads.ba.b(m0, this, e0, 2));
        m0.setOnRenderProcessGoneListener(new com.kakao.adfit.ads.ba.b(m0, this, e0, 3));
        m0.a(e0.b());
    }

    public static final void access$createAdWebView(BannerAdView bannerAdView0, e e0) {
        bannerAdView0.a(e0);
    }

    public static final String access$getName$p(BannerAdView bannerAdView0) {
        return bannerAdView0.a;
    }

    public static final com.kakao.adfit.ads.ba.a access$getWebViewHolder$p(BannerAdView bannerAdView0) {
        return bannerAdView0.b;
    }

    public static final boolean access$get_isAttached$p(BannerAdView bannerAdView0) {
        return bannerAdView0.c;
    }

    public static final void access$setBannerAd$p(BannerAdView bannerAdView0, e e0) {
        bannerAdView0.d = e0;
    }

    private static final void b(m m0, BannerAdView bannerAdView0, e e0, String s) {
        A.checkNotNullParameter(bannerAdView0, "this$0");
        A.checkNotNullParameter(e0, "$bannerAd");
        if(m0.a()) {
            return;
        }
        bannerAdView0.b.a(m0);
        bannerAdView0.e.c(e0);
    }

    private static final void c(m m0, BannerAdView bannerAdView0, e e0, String s) {
        A.checkNotNullParameter(bannerAdView0, "this$0");
        A.checkNotNullParameter(e0, "$bannerAd");
        if(m0.a()) {
            return;
        }
        bannerAdView0.e.a(e0, AdError.FAIL_TO_DRAW, "Page Load Error");
    }

    public final void destroy() {
        this.e.r();
        com.kakao.adfit.n.f.c("Terminated AdFit Ad");
    }

    public final Bundle getExtras() {
        return this.e.d();
    }

    public final void loadAd() {
        this.e.a();
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        com.kakao.adfit.n.f.d("onAttachedToWindow()");
        super.onAttachedToWindow();
        if(!this.f) {
            return;
        }
        this.c = true;
        this.e.i();
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        com.kakao.adfit.n.f.d("onDetachedFromWindow()");
        super.onDetachedFromWindow();
        if(!this.f) {
            return;
        }
        this.c = false;
        this.e.i();
    }

    @Override  // android.widget.RelativeLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(!this.f) {
            return;
        }
        this.e.j();
    }

    @Override  // android.view.View
    public void onVisibilityChanged(View view0, int v) {
        A.checkNotNullParameter(view0, "changedView");
        com.kakao.adfit.n.f.d(("onVisibilityChanged(): " + v));
        super.onVisibilityChanged(view0, v);
        if(!this.f) {
            return;
        }
        this.e.l();
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.kakao.adfit.n.f.d(("onWindowFocusChanged(): " + z));
        super.onWindowFocusChanged(z);
        if(!this.f) {
            return;
        }
        this.e.m();
    }

    @Override  // android.view.View
    public void onWindowVisibilityChanged(int v) {
        com.kakao.adfit.n.f.d(("onWindowVisibilityChanged(): " + v));
        super.onWindowVisibilityChanged(v);
        if(!this.f) {
            return;
        }
        this.e.l();
    }

    public final void pause() {
        this.e.n();
        m[] arr_m = this.b.b();
        A.checkNotNullExpressionValue(arr_m, "webViewHolder.views");
        for(int v = 0; v < arr_m.length; ++v) {
            m m0 = arr_m[v];
            if(m0 != null) {
                m0.onPause();
            }
        }
    }

    public final void putExtra(String s, String s1) {
        this.e.a(s, s1);
    }

    public final void resume() {
        this.e.p();
        m[] arr_m = this.b.b();
        A.checkNotNullExpressionValue(arr_m, "webViewHolder.views");
        for(int v = 0; v < arr_m.length; ++v) {
            m m0 = arr_m[v];
            if(m0 != null) {
                m0.onResume();
            }
        }
    }

    public final void setAdListener(AdListener adListener0) {
        this.e.a(adListener0);
    }

    @kotlin.f
    public final void setAdUnitSize(String s) {
        com.kakao.adfit.n.f.e("BannerAdView#setAdUnitSize() is deprecated");
    }

    public final void setClientId(String s) {
        if(!A.areEqual(this.e.b(), s)) {
            this.a = "BannerAdView(\"" + (s == null ? "unknown" : s) + "\")@" + this.hashCode();
            this.e.a(s);
        }
    }

    @kotlin.f
    public final void setRequestInterval(int v) {
        com.kakao.adfit.n.f.e("BannerAdView#setRequestInterval() is deprecated");
    }

    @Override  // android.view.View
    public void setTag(int v, Object object0) {
        super.setTag(v, object0);
        if(!this.f) {
            return;
        }
        if(v == id.adfit_private && object0 instanceof OnPrivateAdEventListener) {
            m[] arr_m = this.b.b();
            A.checkNotNullExpressionValue(arr_m, "webViewHolder.views");
            for(int v1 = 0; v1 < arr_m.length; ++v1) {
                m m0 = arr_m[v1];
                if(m0 != null) {
                    m0.setOnPrivateAdEventListener(((OnPrivateAdEventListener)object0));
                }
            }
        }
    }

    @Override  // android.view.View
    public void setTag(Object object0) {
        super.setTag(object0);
        if(object0 instanceof OnPrivateAdEventListener) {
            this.setTag(id.adfit_private, object0);
        }
    }

    public final void setTestMode(boolean z) {
        this.e.b(z);
    }

    public final void setTimeout(int v) {
        this.e.b(v);
    }
}

