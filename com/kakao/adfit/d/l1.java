package com.kakao.adfit.d;

import U7.a;
import U7.l;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.y;
import com.kakao.adfit.a.g;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.raw;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.ads.media.AdFitVideoAutoPlayPolicy;
import com.kakao.adfit.ads.media.widget.ImageMediaView;
import com.kakao.adfit.ads.talk.TalkMediaAdView;
import com.kakao.adfit.ads.talk.TalkNativeAdBinder.AdClickListener;
import com.kakao.adfit.ads.talk.TalkNativeAdLayout;
import com.kakao.adfit.c.b;
import com.kakao.adfit.common.inappbrowser.activity.IABActivity;
import com.kakao.adfit.e.c;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.j0;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.t;
import com.kakao.adfit.n.v;
import com.kakao.adfit.n.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;

public final class l1 {
    public static final class d {
        private d() {
            super();
        }

        public d(s s0) {
            this();
        }

        private final void a(ViewGroup viewGroup0, View view0) {
            if(A.areEqual((view0 == null ? null : view0.getParent()), viewGroup0)) {
                try {
                    viewGroup0.removeView(view0);
                }
                catch(Exception unused_ex) {
                }
            }
        }
    }

    static abstract class e extends t1 {
        private final TalkMediaAdView b;
        private final FrameLayout c;
        private final o d;
        private final j0 e;
        private final l f;
        private final l g;
        private a h;
        private a i;
        private k j;
        private com.kakao.adfit.e.a k;

        public e(int v, TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, o o0, j0 j00, l l0, l l1) {
            A.checkNotNullParameter(talkMediaAdView0, "mediaAdView");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(o0, "expandableAd");
            A.checkNotNullParameter(j00, "viewableTracker");
            A.checkNotNullParameter(l0, "handleOpenLandingPage");
            A.checkNotNullParameter(l1, "notifyOnClick");
            super();
            this.b = talkMediaAdView0;
            this.c = frameLayout0;
            this.d = o0;
            this.e = j00;
            this.f = l0;
            this.g = l1;
            c c0 = talkMediaAdView0.getHintView();
            c0.setHintImageType(v);
            c0.setHintImageResId(this.a(v));
            c0.setVisibility(0);
            c0.setOnClickListener(new B(this));
        }

        private final int a(int v) {
            return v == 0 ? raw.adfit_bizboard_hint_video_animated_icon : raw.adfit_bizboard_hint_image_animated_icon;
        }

        private final String a(String s, View view0) {
            if(T.contains$default(s, "analytics.ad.daum.net", false, 2, null)) {
                try {
                    String s1 = Uri.parse(s).buildUpon().appendQueryParameter("b", (view0.isShown() ? "F" : "B")).appendQueryParameter("r", (z.c(view0.getContext()) ? "R" : "N")).build().toString();
                    A.checkNotNullExpressionValue(s1, "parse(url)\n             …              .toString()");
                    return s1;
                }
                catch(Exception exception0) {
                }
                f.b(("Failed to append query parameters. [error = " + exception0 + ']'));
            }
            return s;
        }

        private final void a(Context context0, String s) {
            if(b0.a.a(context0, s)) {
                return;
            }
            if(((Boolean)this.f.invoke(s)).booleanValue()) {
                return;
            }
            try {
                context0.startActivity(IABActivity.d.a(context0, s));
            }
            catch(Exception exception0) {
                f.b(("Failed to start IABActivity. [error = " + exception0 + ']'));
            }
        }

        private static final void a(e l1$e0, View view0) {
            A.checkNotNullParameter(l1$e0, "this$0");
            if(l1$e0.a()) {
                l1$e0.d.a(true);
                l1$e0.e();
            }
        }

        public abstract com.kakao.adfit.e.a a(Context arg1);

        public final void a(a a0) {
            this.i = a0;
        }

        public final void a(Context context0, List list0) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(list0, "clickTrackers");
            g.a(context0).a(list0);
        }

        public final void a(View view0, com.kakao.adfit.d.r0.f r0$f0) {
            A.checkNotNullParameter(view0, "view");
            A.checkNotNullParameter(r0$f0, "link");
            if(!this.a()) {
                return;
            }
            String s = this.a(r0$f0.b(), view0);
            Context context0 = view0.getContext();
            A.checkNotNullExpressionValue(context0, "view.context");
            this.a(context0, s);
            Context context1 = view0.getContext();
            A.checkNotNullExpressionValue(context1, "view.context");
            this.a(context1, r0$f0.a());
            this.g.invoke(view0);
        }

        public abstract void a(com.kakao.adfit.e.a arg1);

        public final boolean a(View view0) {
            A.checkNotNullParameter(view0, "v");
            if(view0.isAccessibilityFocused()) {
                return true;
            }
            if(view0 instanceof ViewGroup) {
                int v = ((ViewGroup)view0).getChildCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    View view1 = ((ViewGroup)view0).getChildAt(v1);
                    if(view1 != null && this.a(view1)) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override  // com.kakao.adfit.d.t1
        public void b() {
            this.h = null;
            this.i = null;
            this.f();
            if(this.b.getImportantForAccessibility() == 4) {
                this.b.setImportantForAccessibility(1);
            }
            c c0 = this.b.getHintView();
            c0.setVisibility(8);
            c0.setHintImageResId(-1);
            c0.setOnClickListener(null);
        }

        public final void b(a a0) {
            this.h = a0;
        }

        public static void d(e l1$e0, View view0) {
            e.a(l1$e0, view0);
        }

        public final void d() {
            com.kakao.adfit.e.a a0 = this.k;
            if(a0 != null) {
                this.b.setImportantForAccessibility(1);
                a0.l();
                if(this.a(a0)) {
                    this.b.performAccessibilityAction(0x40, null);
                }
                if(!a0.a()) {
                    this.f();
                }
            }
        }

        public final void e() {
            public static final class com.kakao.adfit.d.l1.e.a extends Lambda implements l {
                final j0 a;
                final com.kakao.adfit.e.a b;
                final Ref.LongRef c;
                final com.kakao.adfit.a.c.e d;
                final com.kakao.adfit.a.c.e e;
                final e f;

                public com.kakao.adfit.d.l1.e.a(j0 j00, com.kakao.adfit.e.a a0, Ref.LongRef ref$LongRef0, com.kakao.adfit.a.c.e c$e0, com.kakao.adfit.a.c.e c$e1, e l1$e0) {
                    this.a = j00;
                    this.b = a0;
                    this.c = ref$LongRef0;
                    this.d = c$e0;
                    this.e = c$e1;
                    this.f = l1$e0;
                    super(1);
                }

                public final void a(float f) {
                    if(Float.compare(f, j0.a(this.a)) < 0 || this.b.a()) {
                        this.c.element = 0L;
                    }
                    else {
                        this.d.c();
                        long v = SystemClock.elapsedRealtime();
                        Ref.LongRef ref$LongRef0 = this.c;
                        long v1 = ref$LongRef0.element;
                        if(v1 <= 0L) {
                            ref$LongRef0.element = v;
                            return;
                        }
                        if(v - v1 >= 1000L) {
                            this.e.c();
                            k k0 = this.f.j;
                            if(k0 != null) {
                                k0.a();
                            }
                            this.f.j = null;
                        }
                    }
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }

            if(this.k != null) {
                return;
            }
            Context context0 = this.c.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            com.kakao.adfit.e.a a0 = this.a(context0);
            this.k = a0;
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(-1, -2, 17);
            this.c.addView(a0, frameLayout$LayoutParams0);
            k k0 = this.j;
            if(k0 != null) {
                k0.a();
            }
            this.j = null;
            com.kakao.adfit.a.c c0 = this.d.a();
            com.kakao.adfit.a.c.e c$e0 = c0.c();
            com.kakao.adfit.a.c.e c$e1 = c0.f();
            Ref.LongRef ref$LongRef0 = new Ref.LongRef();
            if(!c$e1.b()) {
                com.kakao.adfit.d.l1.e.a l1$e$a0 = new com.kakao.adfit.d.l1.e.a(this.e, a0, ref$LongRef0, c$e0, c$e1, this);
                this.j = this.e.a(l1$e$a0);
            }
            a0.setContentDescription(this.b.getContentDescription());
            a0.m();
            c0.a().c();
            this.a(context0, c0.b());
            c0.e().c();
            if(this.a(this.b)) {
                a0.performAccessibilityAction(0x40, null);
            }
            this.b.setImportantForAccessibility(4);
        }

        public final void f() {
            com.kakao.adfit.e.a a0 = this.k;
            if(a0 != null) {
                ViewParent viewParent0 = a0.getParent();
                ViewGroup viewGroup0 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
                if(viewGroup0 != null) {
                    l1.j.a(viewGroup0, a0);
                }
                this.a(a0);
                this.k = null;
            }
            k k0 = this.j;
            if(k0 != null) {
                k0.a();
            }
            this.j = null;
        }

        public final o g() {
            return this.d;
        }

        public final TalkMediaAdView h() {
            return this.b;
        }

        public final a i() {
            return this.i;
        }

        public final a j() {
            return this.h;
        }

        public final j0 k() {
            return this.e;
        }
    }

    static final class com.kakao.adfit.d.l1.f extends t1 {
        public abstract class com.kakao.adfit.d.l1.f.a {
            public static final int[] a;

            static {
                int[] arr_v = new int[AdFitVideoAutoPlayPolicy.values().length];
                try {
                    arr_v[AdFitVideoAutoPlayPolicy.ALWAYS.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[AdFitVideoAutoPlayPolicy.WIFI_ONLY.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                com.kakao.adfit.d.l1.f.a.a = arr_v;
            }
        }

        private final TalkMediaAdView b;
        private b c;
        private a d;
        private o0 e;
        private k f;

        public com.kakao.adfit.d.l1.f(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, n1 n10, boolean z, AdFitVideoAutoPlayPolicy adFitVideoAutoPlayPolicy0, j0 j00) {
            A.checkNotNullParameter(talkMediaAdView0, "view");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(n10, "nativeAd");
            A.checkNotNullParameter(adFitVideoAutoPlayPolicy0, "videoAutoPlayPolicy");
            A.checkNotNullParameter(j00, "viewableTracker");
            super();
            this.b = talkMediaAdView0;
            talkMediaAdView0.clearAnimation();
            d1 d10 = n10.m();
            if(d10 instanceof m0) {
                this.a(talkMediaAdView0, frameLayout0, n10, ((m0)d10), z, adFitVideoAutoPlayPolicy0, j00);
            }
            else if(d10 instanceof m) {
                this.a(talkMediaAdView0, frameLayout0, n10, ((m)d10), j00);
            }
            else {
                this.a(talkMediaAdView0, frameLayout0, n10, j00);
            }
            talkMediaAdView0.setAdInfoPosition(n10.j());
            talkMediaAdView0.setContentDescription(n10.g());
        }

        private final Drawable a(FrameLayout frameLayout0, View view0) {
            return com.kakao.adfit.e.a.l.a(frameLayout0, view0).getBackground();
        }

        public final void a(a a0) {
            this.d = a0;
        }

        public final void a(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, n1 n10, m0 m00, boolean z, AdFitVideoAutoPlayPolicy adFitVideoAutoPlayPolicy0, j0 j00) {
            static final class com.kakao.adfit.d.l1.f.d extends Lambda implements l {
                final Ref.LongRef a;
                final com.kakao.adfit.d.l1.f b;
                final com.kakao.adfit.d.l1.f.f c;

                public com.kakao.adfit.d.l1.f.d(Ref.LongRef ref$LongRef0, com.kakao.adfit.d.l1.f l1$f0, com.kakao.adfit.d.l1.f.f l1$f$f0) {
                    this.a = ref$LongRef0;
                    this.b = l1$f0;
                    this.c = l1$f$f0;
                    super(1);
                }

                public final void a(float f) {
                    if(Float.compare(f, 0.5f) < 0) {
                        this.a.element = 0L;
                        return;
                    }
                    long v = SystemClock.elapsedRealtime();
                    Ref.LongRef ref$LongRef0 = this.a;
                    long v1 = ref$LongRef0.element;
                    if(v1 <= 0L) {
                        ref$LongRef0.element = v;
                        return;
                    }
                    if(v - v1 < 1000L) {
                        return;
                    }
                    k k0 = this.b.f;
                    if(k0 != null) {
                        k0.a();
                    }
                    this.b.f = null;
                    this.c.h();
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }


            static final class com.kakao.adfit.d.l1.f.e extends Lambda implements l {
                final com.kakao.adfit.d.l1.f a;
                final TalkMediaAdView b;
                final m0 c;

                public com.kakao.adfit.d.l1.f.e(com.kakao.adfit.d.l1.f l1$f0, TalkMediaAdView talkMediaAdView0, m0 m00) {
                    this.a = l1$f0;
                    this.b = talkMediaAdView0;
                    this.c = m00;
                    super(1);
                }

                public final void a(float f) {
                    if(f <= 0.0f) {
                        return;
                    }
                    k k0 = this.a.f;
                    if(k0 != null) {
                        k0.a();
                    }
                    this.a.f = null;
                    this.b.startMotionBizBoardAnimation(this.c.b());
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }


            public static final class com.kakao.adfit.d.l1.f.f extends o0 {
                final com.kakao.adfit.d.l1.f k;
                final m0 l;
                final com.kakao.adfit.c.c m;
                final ImageMediaView n;
                final b o;
                final TalkMediaAdView p;

                public com.kakao.adfit.d.l1.f.f(Context context0, com.kakao.adfit.d.l1.f l1$f0, m0 m00, com.kakao.adfit.c.c c0, ImageMediaView imageMediaView0, b b0, TalkMediaAdView talkMediaAdView0, com.kakao.adfit.d.x0.f x0$f0) {
                    this.k = l1$f0;
                    this.l = m00;
                    this.m = c0;
                    this.n = imageMediaView0;
                    this.o = b0;
                    this.p = talkMediaAdView0;
                    A.checkNotNullExpressionValue(context0, "context");
                    super(context0, x0$f0);
                }

                private final Matrix a(TextureView textureView0, int v, int v1) {
                    float f2;
                    float f1;
                    Matrix matrix0 = new Matrix();
                    int v2 = textureView0.getMeasuredWidth() - textureView0.getPaddingRight() - textureView0.getPaddingLeft();
                    int v3 = textureView0.getMeasuredHeight() - textureView0.getPaddingTop() - textureView0.getPaddingBottom();
                    if(v == v2 && v1 == v3) {
                        return matrix0;
                    }
                    matrix0.setScale(((float)v) / ((float)v2), ((float)v1) / ((float)v3));
                    float f = 0.0f;
                    if(v * v3 > v2 * v1) {
                        f1 = ((float)v3) / ((float)v1);
                        f2 = 0.0f;
                        f = (((float)v2) - ((float)v) * f1) * 0.5f;
                    }
                    else {
                        float f3 = ((float)v2) / ((float)v);
                        f2 = (((float)v3) - ((float)v1) * f3) * 0.5f;
                        f1 = f3;
                    }
                    matrix0.postScale(f1, f1);
                    matrix0.postTranslate(f, f2);
                    return matrix0;
                }

                private static final void a(TalkMediaAdView talkMediaAdView0, b b0) {
                    A.checkNotNullParameter(talkMediaAdView0, "$view");
                    A.checkNotNullParameter(b0, "$videoLayout");
                    l1.j.a(talkMediaAdView0, b0);
                }

                private static final void a(b b0, ImageMediaView imageMediaView0) {
                    A.checkNotNullParameter(b0, "$videoLayout");
                    A.checkNotNullParameter(imageMediaView0, "$imageMediaView");
                    l1.j.a(b0, imageMediaView0);
                }

                private static final void a(com.kakao.adfit.d.l1.f l1$f0, TalkMediaAdView talkMediaAdView0, b b0, m0 m00) {
                    A.checkNotNullParameter(l1$f0, "this$0");
                    A.checkNotNullParameter(talkMediaAdView0, "$view");
                    A.checkNotNullParameter(b0, "$videoLayout");
                    A.checkNotNullParameter(m00, "$motion");
                    o0 o00 = l1$f0.e;
                    if(o00 != null) {
                        o00.i();
                    }
                    l1$f0.e = null;
                    l1.j.a(talkMediaAdView0, b0);
                    talkMediaAdView0.startMotionBizBoardAnimation(m00.b());
                }

                @Override  // com.kakao.adfit.d.o0
                public void e() {
                    this.o.animate().alpha(0.0f).setInterpolator(new AccelerateInterpolator()).setDuration(500L).withEndAction(new C(this.k, this.p, this.o, this.l));
                }

                @Override  // com.kakao.adfit.d.o0
                public void f() {
                    if(this.o.getParent() != null) {
                        Bd.e e0 = new Bd.e(25, this.p, this.o);
                        this.p.post(e0);
                    }
                    this.p.startMotionBizBoardAnimation(this.l.b());
                }

                @Override  // com.kakao.adfit.d.o0
                public void g() {
                    a a0 = this.k.e();
                    if(a0 != null) {
                        a0.invoke();
                    }
                    this.k.a(null);
                    this.l.g();
                    k k0 = this.k.f;
                    if(k0 != null) {
                        k0.a();
                    }
                    this.k.f = null;
                    Matrix matrix0 = this.a(this.m, this.d(), this.c());
                    this.m.setTransform(matrix0);
                    this.n.setVisibility(8);
                    Bd.e e0 = new Bd.e(24, this.o, this.n);
                    this.n.post(e0);
                }

                public static void k(com.kakao.adfit.d.l1.f l1$f0, TalkMediaAdView talkMediaAdView0, b b0, m0 m00) {
                    com.kakao.adfit.d.l1.f.f.a(l1$f0, talkMediaAdView0, b0, m00);
                }
            }

            A.checkNotNullParameter(talkMediaAdView0, "view");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(n10, "nativeAd");
            A.checkNotNullParameter(m00, "motion");
            A.checkNotNullParameter(adFitVideoAutoPlayPolicy0, "videoAutoPlayPolicy");
            A.checkNotNullParameter(j00, "viewableTracker");
            com.kakao.adfit.e.b b0 = talkMediaAdView0.getFakeBackgroundView();
            ImageMediaView imageMediaView0 = talkMediaAdView0.getMainImageView();
            ImageView imageView0 = talkMediaAdView0.getObjectImageView();
            c c0 = talkMediaAdView0.getHintView();
            b0.setImageDrawable(m00.a().b());
            b0.setBackground(null);
            b0.setVisibility(0);
            Drawable drawable0 = this.a(frameLayout0, talkMediaAdView0);
            if(drawable0 != null) {
                drawable0.setAlpha(0);
            }
            u0 u00 = m00.c();
            talkMediaAdView0.setMediaSize(u00.c(), u00.a());
            imageMediaView0.setImageDrawable(u00.b());
            imageMediaView0.setVisibility(0);
            imageMediaView0.setAlpha(0.0f);
            u0 u01 = (u0)s0.first(m00.b());
            talkMediaAdView0.setObjectImageSize(u01.c(), u01.a());
            imageView0.setImageDrawable(u01.b());
            imageView0.setVisibility(0);
            imageView0.setAlpha(0.0f);
            if(n10.n() == null) {
                c0.setVisibility(8);
            }
            else {
                c0.setVisibility(0);
                c0.setAlpha(0.0f);
            }
            Context context0 = talkMediaAdView0.getContext();
            if(!z && m00.f()) {
                A.checkNotNullExpressionValue(context0, "context");
                if(this.a(context0, adFitVideoAutoPlayPolicy0)) {
                    com.kakao.adfit.c.c c1 = new com.kakao.adfit.c.c(context0, null, 0, 6, null);
                    c1.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                    ImageMediaView imageMediaView1 = new ImageMediaView(context0, null, 0, 6, null);
                    imageMediaView1.setImageDrawable(m00.e().b());
                    imageMediaView1.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    imageMediaView1.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                    b b1 = new b(context0, null, 0, 6, null);
                    b1.setImportantForAccessibility(4);
                    b1.addView(c1);
                    b1.addView(imageMediaView1);
                    b1.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                    talkMediaAdView0.addView(b1);
                    this.c = b1;
                    com.kakao.adfit.d.l1.f.f l1$f$f0 = new com.kakao.adfit.d.l1.f.f(context0, this, m00, c1, imageMediaView1, b1, talkMediaAdView0, m00.d());
                    this.e = l1$f$f0;
                    float f = ((float)l1$f$f0.d()) / ((float)l1$f$f0.c());
                    c1.setAspectRatio(f);
                    c1.setSurfaceTextureListener(l1$f$f0);
                    imageMediaView1.setAspectRatio(f);
                    this.f = j00.a(new com.kakao.adfit.d.l1.f.d(new Ref.LongRef(), this, l1$f$f0));
                    return;
                }
            }
            this.f = j00.a(new com.kakao.adfit.d.l1.f.e(this, talkMediaAdView0, m00));
        }

        public final void a(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, n1 n10, m m0, j0 j00) {
            static final class com.kakao.adfit.d.l1.f.c extends Lambda implements l {
                final o a;
                final com.kakao.adfit.d.l1.f b;
                final Ref.LongRef c;
                final c d;

                public com.kakao.adfit.d.l1.f.c(o o0, com.kakao.adfit.d.l1.f l1$f0, Ref.LongRef ref$LongRef0, c c0) {
                    this.a = o0;
                    this.b = l1$f0;
                    this.c = ref$LongRef0;
                    this.d = c0;
                    super(1);
                }

                public final void a(float f) {
                    if(this.a.b()) {
                        k k0 = this.b.f;
                        if(k0 != null) {
                            k0.a();
                        }
                        this.b.f = null;
                        return;
                    }
                    if(Float.compare(f, 1.0f) < 0) {
                        this.c.element = 0L;
                        return;
                    }
                    long v = SystemClock.elapsedRealtime();
                    Ref.LongRef ref$LongRef0 = this.c;
                    long v1 = ref$LongRef0.element;
                    if(v1 <= 0L) {
                        ref$LongRef0.element = v;
                        return;
                    }
                    if(v - v1 < 1000L) {
                        return;
                    }
                    k k1 = this.b.f;
                    if(k1 != null) {
                        k1.a();
                    }
                    this.b.f = null;
                    c.a(this.d, 0, 1, null);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }

            A.checkNotNullParameter(talkMediaAdView0, "view");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(n10, "nativeAd");
            A.checkNotNullParameter(m0, "custom");
            A.checkNotNullParameter(j00, "viewableTracker");
            com.kakao.adfit.e.b b0 = talkMediaAdView0.getFakeBackgroundView();
            ImageMediaView imageMediaView0 = talkMediaAdView0.getMainImageView();
            ImageView imageView0 = talkMediaAdView0.getObjectImageView();
            c c0 = talkMediaAdView0.getHintView();
            b0.setImageDrawable(m0.a().b());
            b0.setBackground(null);
            b0.setVisibility(0);
            Drawable drawable0 = this.a(frameLayout0, talkMediaAdView0);
            if(drawable0 != null) {
                drawable0.setAlpha(0);
            }
            u0 u00 = m0.c();
            talkMediaAdView0.setMediaSize(u00.c(), u00.a());
            imageMediaView0.setImageDrawable(u00.b());
            imageMediaView0.setVisibility(0);
            u0 u01 = m0.b();
            if(u01 == null) {
                imageView0.setVisibility(8);
                imageView0.setImageDrawable(null);
            }
            else {
                talkMediaAdView0.setObjectImageSize(u01.c(), u01.a());
                imageView0.setImageDrawable(u01.b());
                imageView0.setVisibility(0);
            }
            o o0 = n10.n();
            if(o0 == null) {
                c0.setVisibility(8);
            }
            else {
                c0.setVisibility(0);
                c0.setAlpha(1.0f);
                if(!o0.b()) {
                    this.f = j00.a(new com.kakao.adfit.d.l1.f.c(o0, this, new Ref.LongRef(), c0));
                }
            }
        }

        public final void a(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, n1 n10, j0 j00) {
            static final class com.kakao.adfit.d.l1.f.b extends Lambda implements l {
                final o a;
                final com.kakao.adfit.d.l1.f b;
                final Ref.LongRef c;
                final c d;

                public com.kakao.adfit.d.l1.f.b(o o0, com.kakao.adfit.d.l1.f l1$f0, Ref.LongRef ref$LongRef0, c c0) {
                    this.a = o0;
                    this.b = l1$f0;
                    this.c = ref$LongRef0;
                    this.d = c0;
                    super(1);
                }

                public final void a(float f) {
                    if(this.a.b()) {
                        k k0 = this.b.f;
                        if(k0 != null) {
                            k0.a();
                        }
                        this.b.f = null;
                        return;
                    }
                    if(Float.compare(f, 1.0f) < 0) {
                        this.c.element = 0L;
                        return;
                    }
                    long v = SystemClock.elapsedRealtime();
                    Ref.LongRef ref$LongRef0 = this.c;
                    long v1 = ref$LongRef0.element;
                    if(v1 <= 0L) {
                        ref$LongRef0.element = v;
                        return;
                    }
                    if(v - v1 < 1000L) {
                        return;
                    }
                    k k1 = this.b.f;
                    if(k1 != null) {
                        k1.a();
                    }
                    this.b.f = null;
                    c.a(this.d, 0, 1, null);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }

            A.checkNotNullParameter(talkMediaAdView0, "view");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(n10, "nativeAd");
            A.checkNotNullParameter(j00, "viewableTracker");
            com.kakao.adfit.e.b b0 = talkMediaAdView0.getFakeBackgroundView();
            ImageMediaView imageMediaView0 = talkMediaAdView0.getMainImageView();
            ImageView imageView0 = talkMediaAdView0.getObjectImageView();
            c c0 = talkMediaAdView0.getHintView();
            if(imageView0.getVisibility() != 8) {
                imageView0.setVisibility(8);
                imageView0.setImageDrawable(null);
            }
            if(b0.getVisibility() != 8) {
                b0.setVisibility(8);
                b0.setImageDrawable(null);
                Drawable drawable0 = this.a(frameLayout0, talkMediaAdView0);
                if(drawable0 != null && drawable0.getAlpha() <= 0) {
                    drawable0.setAlpha(0xFF);
                }
            }
            talkMediaAdView0.setMediaSize(n10.e(), n10.c());
            imageMediaView0.setImageDrawable(n10.t());
            imageMediaView0.setAlpha(1.0f);
            o o0 = n10.n();
            if(o0 == null) {
                c0.setVisibility(8);
            }
            else {
                c0.setVisibility(0);
                c0.setAlpha(1.0f);
                if(!o0.b()) {
                    this.f = j00.a(new com.kakao.adfit.d.l1.f.b(o0, this, new Ref.LongRef(), c0));
                }
            }
        }

        public final boolean a(Context context0, AdFitVideoAutoPlayPolicy adFitVideoAutoPlayPolicy0) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(adFitVideoAutoPlayPolicy0, "autoPlayPolicy");
            switch(com.kakao.adfit.d.l1.f.a.a[adFitVideoAutoPlayPolicy0.ordinal()]) {
                case 1: {
                    return true;
                }
                case 2: {
                    return t.d(context0);
                }
                default: {
                    return false;
                }
            }
        }

        @Override  // com.kakao.adfit.d.t1
        public void b() {
            k k0 = this.f;
            if(k0 != null) {
                k0.a();
            }
            this.f = null;
            this.d = null;
            o0 o00 = this.e;
            if(o00 != null) {
                o00.i();
            }
            this.e = null;
            c c0 = this.b.getHintView();
            if(c0.getVisibility() == 0) {
                c0.setVisibility(8);
                c0.setHintImageResId(-1);
            }
            l1.j.a(this.b, this.c);
            this.b.clearAnimation();
        }

        public final void d() {
            k k0 = this.f;
            if(k0 != null) {
                k0.a();
            }
            this.f = null;
            this.b.clearAnimation();
        }

        public final a e() {
            return this.d;
        }

        public final b f() {
            return this.c;
        }

        public final void g() {
            if(this.b.getHintView().getVisibility() == 0) {
                this.b.startHintAnimationLoop();
            }
        }
    }

    static final class com.kakao.adfit.d.l1.g extends e {
        public com.kakao.adfit.d.l1.g(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, h0 h00, j0 j00, l l0, l l1) {
            A.checkNotNullParameter(talkMediaAdView0, "mediaAdView");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(h00, "expandableAd");
            A.checkNotNullParameter(j00, "viewableTracker");
            A.checkNotNullParameter(l0, "handleOpenLandingPage");
            A.checkNotNullParameter(l1, "notifyOnClick");
            super(1, talkMediaAdView0, frameLayout0, h00, j00, l0, l1);
        }

        private final i0 a(Context context0, com.kakao.adfit.e.d d0, h0 h00) {
            public static final class com.kakao.adfit.d.l1.g.a extends i0 {
                final com.kakao.adfit.e.d j;
                final h0 k;
                final com.kakao.adfit.d.l1.g l;

                public com.kakao.adfit.d.l1.g.a(Context context0, com.kakao.adfit.e.d d0, h0 h00, com.kakao.adfit.d.l1.g l1$g0) {
                    this.j = d0;
                    this.k = h00;
                    this.l = l1$g0;
                    super(context0, d0, h00);
                }

                @Override  // com.kakao.adfit.d.b0
                public void i() {
                    com.kakao.adfit.d.l1.g l1$g0 = this.l;
                    com.kakao.adfit.e.d d0 = this.j;
                    com.kakao.adfit.d.r0.k r0$k0 = this.k.c();
                    if(r0$k0 != null) {
                        com.kakao.adfit.d.r0.f r0$f0 = r0$k0.b();
                        if(r0$f0 != null) {
                            l1$g0.a(d0, r0$f0);
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.i0
                public void n() {
                    super.n();
                    if(this.l.a()) {
                        a a0 = this.l.j();
                        if(a0 != null) {
                            a0.invoke();
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.r
                public void o() {
                    this.l.f();
                    if(this.l.a()) {
                        a a0 = this.l.i();
                        if(a0 != null) {
                            a0.invoke();
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.i0
                public void u() {
                    this.l.d();
                }

                @Override  // com.kakao.adfit.d.v
                public void w() {
                    com.kakao.adfit.d.l1.g l1$g0 = this.l;
                    com.kakao.adfit.e.d d0 = this.j;
                    com.kakao.adfit.d.r0.f r0$f0 = this.k.e().b();
                    if(r0$f0 == null) {
                        return;
                    }
                    l1$g0.a(d0, r0$f0);
                }
            }

            return new com.kakao.adfit.d.l1.g.a(context0, d0, h00, this);
        }

        @Override  // com.kakao.adfit.d.l1$e
        public com.kakao.adfit.e.a a(Context context0) {
            return this.b(context0);
        }

        @Override  // com.kakao.adfit.d.l1$e
        public void a(com.kakao.adfit.e.a a0) {
            this.a(((com.kakao.adfit.e.d)a0));
        }

        public void a(com.kakao.adfit.e.d d0) {
            A.checkNotNullParameter(d0, "view");
            d0.setImageAdViewModel(null);
            d0.e();
        }

        public com.kakao.adfit.e.d b(Context context0) {
            A.checkNotNullParameter(context0, "context");
            com.kakao.adfit.e.d d0 = new com.kakao.adfit.e.d(context0, null, 0, 6, null);
            d0.setImageAdViewModel(this.a(context0, d0, ((h0)this.g())));
            d0.setTargetBizBoardAdView(this.h());
            return d0;
        }
    }

    static final class h extends e {
        private k l;

        public h(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, p0 p00, j0 j00, l l0, l l1) {
            A.checkNotNullParameter(talkMediaAdView0, "mediaAdView");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(p00, "expandableAd");
            A.checkNotNullParameter(j00, "viewableTracker");
            A.checkNotNullParameter(l0, "handleOpenLandingPage");
            A.checkNotNullParameter(l1, "notifyOnClick");
            super(1, talkMediaAdView0, frameLayout0, p00, j00, l0, l1);
        }

        private final q0 a(Context context0, com.kakao.adfit.e.f f0, p0 p00) {
            public static final class com.kakao.adfit.d.l1.h.a extends q0 {
                final Context e;
                final com.kakao.adfit.e.f f;
                final p0 g;
                final h h;

                public com.kakao.adfit.d.l1.h.a(Context context0, com.kakao.adfit.e.f f0, p0 p00, h l1$h0) {
                    this.e = context0;
                    this.f = f0;
                    this.g = p00;
                    this.h = l1$h0;
                    super(context0, f0, p00);
                }

                @Override  // com.kakao.adfit.d.q0
                public void a(com.kakao.adfit.d.r0.f r0$f0) {
                    A.checkNotNullParameter(r0$f0, "link");
                    this.h.a(this.f, r0$f0);
                }

                @Override  // com.kakao.adfit.d.q0
                public void c() {
                    this.h.d();
                }

                private final void e() {
                    static final class com.kakao.adfit.d.l1.h.a.a extends Lambda implements l {
                        final com.kakao.adfit.e.f a;
                        final Ref.LongRef b;
                        final h c;
                        final Context d;
                        final List e;

                        public com.kakao.adfit.d.l1.h.a.a(com.kakao.adfit.e.f f0, Ref.LongRef ref$LongRef0, h l1$h0, Context context0, List list0) {
                            this.a = f0;
                            this.b = ref$LongRef0;
                            this.c = l1$h0;
                            this.d = context0;
                            this.e = list0;
                            super(1);
                        }

                        public final void a(float f) {
                            if(Float.compare(f, 1.0f) >= 0 && !this.a.n()) {
                                long v = SystemClock.elapsedRealtime();
                                Ref.LongRef ref$LongRef0 = this.b;
                                long v1 = ref$LongRef0.element;
                                if(v1 <= 0L) {
                                    ref$LongRef0.element = v;
                                    return;
                                }
                                if(v - v1 < 1000L) {
                                    return;
                                }
                                k k0 = h.a(this.c);
                                if(k0 != null) {
                                    k0.a();
                                }
                                h.a(this.c, null);
                                this.c.a(this.d, this.e);
                                return;
                            }
                            this.b.element = 0L;
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.a(((Number)object0).floatValue());
                            return L.INSTANCE;
                        }
                    }

                    int v = this.f.getCurrentItemPosition();
                    int v1 = this.f.a(v);
                    com.kakao.adfit.d.p0.b p0$b0 = (com.kakao.adfit.d.p0.b)s0.getOrNull(this.g.d(), v1);
                    if(p0$b0 == null) {
                        return;
                    }
                    List list0 = p0$b0.c();
                    Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                    k k0 = h.a(this.h);
                    if(k0 != null) {
                        k0.a();
                    }
                    k k1 = this.h.k().a(new com.kakao.adfit.d.l1.h.a.a(this.f, ref$LongRef0, this.h, this.e, list0));
                    h.a(this.h, k1);
                }

                @Override  // com.kakao.adfit.d.q0
                public void n() {
                    super.n();
                    if(this.h.a()) {
                        a a0 = this.h.j();
                        if(a0 != null) {
                            a0.invoke();
                        }
                        if(!this.f.a()) {
                            this.e();
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.r
                public void o() {
                    this.h.f();
                    if(this.h.a()) {
                        a a0 = this.h.i();
                        if(a0 != null) {
                            a0.invoke();
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.q0
                public void r() {
                    super.r();
                    k k0 = h.a(this.h);
                    if(k0 != null) {
                        k0.a();
                    }
                    h.a(this.h, null);
                }

                @Override  // com.kakao.adfit.d.q0
                public void v() {
                    super.v();
                    if(this.f.getCurrentItemPosition() != this.f.getDraggingStartPosition() && !this.f.a()) {
                        this.e();
                    }
                }
            }

            return new com.kakao.adfit.d.l1.h.a(context0, f0, p00, this);
        }

        public static final k a(h l1$h0) {
            return l1$h0.l;
        }

        public static final void a(h l1$h0, k k0) {
            l1$h0.l = k0;
        }

        @Override  // com.kakao.adfit.d.l1$e
        public com.kakao.adfit.e.a a(Context context0) {
            return this.b(context0);
        }

        @Override  // com.kakao.adfit.d.l1$e
        public void a(com.kakao.adfit.e.a a0) {
            this.a(((com.kakao.adfit.e.f)a0));
        }

        public void a(com.kakao.adfit.e.f f0) {
            A.checkNotNullParameter(f0, "view");
            f0.setMultiAdViewModel(null);
            f0.e();
            k k0 = this.l;
            if(k0 != null) {
                k0.a();
            }
            this.l = null;
        }

        public com.kakao.adfit.e.f b(Context context0) {
            A.checkNotNullParameter(context0, "context");
            com.kakao.adfit.e.f f0 = new com.kakao.adfit.e.f(context0, null, 0, 6, null);
            f0.setMultiAdViewModel(this.a(context0, f0, ((p0)this.g())));
            f0.setTargetBizBoardAdView(this.h());
            return f0;
        }

        @Override  // com.kakao.adfit.d.l1$e
        public void b() {
            super.b();
            k k0 = this.l;
            if(k0 != null) {
                k0.a();
            }
            this.l = null;
        }
    }

    static final class i extends e {
        private k l;

        public i(TalkMediaAdView talkMediaAdView0, FrameLayout frameLayout0, q1 q10, j0 j00, l l0, l l1) {
            A.checkNotNullParameter(talkMediaAdView0, "mediaAdView");
            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(q10, "expandableAd");
            A.checkNotNullParameter(j00, "viewableTracker");
            A.checkNotNullParameter(l0, "handleOpenLandingPage");
            A.checkNotNullParameter(l1, "notifyOnClick");
            super(0, talkMediaAdView0, frameLayout0, q10, j00, l0, l1);
        }

        private final r1 a(Context context0, com.kakao.adfit.e.h h0, q1 q10) {
            public static final class com.kakao.adfit.d.l1.i.a extends r1 {
                final com.kakao.adfit.e.h u;
                final q1 v;
                final i w;

                public com.kakao.adfit.d.l1.i.a(Context context0, com.kakao.adfit.e.h h0, q1 q10, i l1$i0) {
                    this.u = h0;
                    this.v = q10;
                    this.w = l1$i0;
                    super(context0, h0, q10);
                }

                @Override  // com.kakao.adfit.d.r1
                public void I() {
                    this.w.d();
                }

                @Override  // com.kakao.adfit.d.b0
                public void i() {
                    i l1$i0 = this.w;
                    com.kakao.adfit.e.h h0 = this.u;
                    com.kakao.adfit.d.r0.k r0$k0 = this.v.c();
                    if(r0$k0 != null) {
                        com.kakao.adfit.d.r0.f r0$f0 = r0$k0.b();
                        if(r0$f0 != null) {
                            l1$i0.a(h0, r0$f0);
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.r1
                public void n() {
                    super.n();
                    if(this.w.a()) {
                        a a0 = this.w.j();
                        if(a0 != null) {
                            a0.invoke();
                        }
                    }
                }

                @Override  // com.kakao.adfit.d.r
                public void o() {
                    this.w.f();
                    if(this.w.a()) {
                        a a0 = this.w.i();
                        if(a0 != null) {
                            a0.invoke();
                        }
                    }
                }
            }

            return new com.kakao.adfit.d.l1.i.a(context0, h0, q10, this);
        }

        @Override  // com.kakao.adfit.d.l1$e
        public com.kakao.adfit.e.a a(Context context0) {
            return this.b(context0);
        }

        @Override  // com.kakao.adfit.d.l1$e
        public void a(com.kakao.adfit.e.a a0) {
            this.a(((com.kakao.adfit.e.h)a0));
        }

        public void a(com.kakao.adfit.e.h h0) {
            A.checkNotNullParameter(h0, "view");
            h0.setVideoAdViewModel(null);
            h0.e();
            k k0 = this.l;
            if(k0 != null) {
                k0.a();
            }
            this.l = null;
        }

        public com.kakao.adfit.e.h b(Context context0) {
            public static final class com.kakao.adfit.d.l1.i.b extends Lambda implements l {
                final j0 a;
                final com.kakao.adfit.e.h b;
                final r1 c;

                public com.kakao.adfit.d.l1.i.b(j0 j00, com.kakao.adfit.e.h h0, r1 r10) {
                    this.a = j00;
                    this.b = h0;
                    this.c = r10;
                    super(1);
                }

                public final void a(float f) {
                    boolean z = f >= j0.a(this.a) && !this.b.a();
                    this.c.a(z);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }

            A.checkNotNullParameter(context0, "context");
            com.kakao.adfit.e.h h0 = new com.kakao.adfit.e.h(context0, null, 0, 6, null);
            r1 r10 = this.a(context0, h0, ((q1)this.g()));
            h0.setVideoAdViewModel(r10);
            h0.setTargetBizBoardAdView(this.h());
            k k0 = this.l;
            if(k0 != null) {
                k0.a();
            }
            j0 j00 = this.k();
            this.l = j00.a(new com.kakao.adfit.d.l1.i.b(j00, h0, r10));
            return h0;
        }

        @Override  // com.kakao.adfit.d.l1$e
        public void b() {
            super.b();
            k k0 = this.l;
            if(k0 != null) {
                k0.a();
            }
            this.l = null;
        }
    }

    static final class j extends t1 implements View.OnClickListener {
        private final String b;
        private final l c;
        private k d;

        public j(FrameLayout frameLayout0, TalkMediaAdView talkMediaAdView0, String s, l l0) {
            public static final class com.kakao.adfit.d.l1.j.a implements k {
                private boolean b;
                final WeakReference c;

                public com.kakao.adfit.d.l1.j.a(WeakReference weakReference0) {
                    this.c = weakReference0;
                    super();
                }

                @Override  // com.kakao.adfit.n.k
                public void a() {
                    if(this.b()) {
                        return;
                    }
                    this.b = true;
                    ImageMediaView imageMediaView0 = (ImageMediaView)this.c.get();
                    if(imageMediaView0 != null) {
                        imageMediaView0.setOnClickListener(null);
                    }
                }

                public boolean b() {
                    return this.b;
                }
            }

            A.checkNotNullParameter(frameLayout0, "containerView");
            A.checkNotNullParameter(talkMediaAdView0, "mediaAdView");
            A.checkNotNullParameter(l0, "handleOpenLandingPage");
            super();
            this.b = s;
            this.c = l0;
            ImageMediaView imageMediaView0 = (ImageMediaView)frameLayout0.findViewById(id.adfit_xray_icon_view);
            ViewGroup viewGroup0 = null;
            if(s != null) {
                if(imageMediaView0 == null) {
                    Context context0 = frameLayout0.getContext();
                    A.checkNotNullExpressionValue(context0, "context");
                    imageMediaView0 = new ImageMediaView(context0, null, 0, 6, null);
                    imageMediaView0.setId(id.adfit_xray_icon_view);
                    imageMediaView0.setImageResource(drawable.adfit_xray_icon);
                    imageMediaView0.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    imageMediaView0.setContentDescription(imageMediaView0.getResources().getString(string.adfit_ad_info_description));
                    imageMediaView0.setAccessibilityDelegate(com.kakao.adfit.n.a.a.a());
                    int v = com.kakao.adfit.n.j.a(context0, 3);
                    imageMediaView0.setPadding(v, v, v, v);
                    int v1 = com.kakao.adfit.n.j.a(context0, 20);
                    imageMediaView0.setLayoutParams(new FrameLayout.LayoutParams(v1, v1, 0x800035));
                    View view0 = com.kakao.adfit.e.a.l.a(frameLayout0, talkMediaAdView0);
                    if(view0 instanceof FrameLayout) {
                        viewGroup0 = (FrameLayout)view0;
                    }
                    if(viewGroup0 != null) {
                        talkMediaAdView0 = viewGroup0;
                    }
                    talkMediaAdView0.addView(imageMediaView0);
                }
                imageMediaView0.setClickable(true);
                imageMediaView0.setOnClickListener(this);
                imageMediaView0.setAccessibilityDelegate(com.kakao.adfit.n.a.a.a());
                this.d = new com.kakao.adfit.d.l1.j.a(new WeakReference(imageMediaView0));
            }
            else if(imageMediaView0 != null) {
                ViewParent viewParent0 = imageMediaView0.getParent();
                if(viewParent0 instanceof ViewGroup) {
                    viewGroup0 = (ViewGroup)viewParent0;
                }
                if(viewGroup0 != null) {
                    viewGroup0.removeView(imageMediaView0);
                }
            }
        }

        private final String a(String s, View view0) {
            if(!A.areEqual(b0.a.c(), Boolean.TRUE) && !A.areEqual(b0.a.b(), Boolean.FALSE)) {
                com.kakao.adfit.n.e e0 = com.kakao.adfit.n.d.b(view0.getContext());
                A.checkNotNullExpressionValue(e0, "getInfo(v.context)");
                if(e0.b()) {
                    return s;
                }
                if(!N.endsWith$default(s, "id=", false, 2, null)) {
                    return s;
                }
                StringBuilder stringBuilder0 = androidx.compose.animation.j0.s(s);
                stringBuilder0.append(Uri.encode(e0.a()));
                return stringBuilder0.toString();
            }
            return s;
        }

        private final void a(Context context0, String s) {
            if(b0.a.a(context0, s)) {
                return;
            }
            if(((Boolean)this.c.invoke(s)).booleanValue()) {
                return;
            }
            try {
                context0.startActivity(IABActivity.d.a(context0, s));
            }
            catch(Exception exception0) {
                f.b(("Failed to start IABActivity. [error = " + exception0 + ']'));
            }
        }

        @Override  // com.kakao.adfit.d.t1
        public void b() {
            k k0 = this.d;
            if(k0 != null) {
                k0.a();
            }
            this.d = null;
        }

        @Override  // android.view.View$OnClickListener
        public void onClick(View view0) {
            A.checkNotNullParameter(view0, "v");
            if(this.a()) {
                String s = this.b;
                if(s != null) {
                    String s1 = this.a(s, view0);
                    Context context0 = view0.getContext();
                    A.checkNotNullExpressionValue(context0, "v.context");
                    this.a(context0, s1);
                }
            }
        }
    }

    private final k1 a;
    private final TalkNativeAdLayout b;
    private final ArrayList c;
    private e d;
    private final com.kakao.adfit.d.j e;
    private final l f;
    private final l g;
    private final l h;
    private k i;
    public static final d j;

    static {
        l1.j = new d(null);
    }

    public l1(k1 k10, TalkNativeAdLayout talkNativeAdLayout0, y y0, n1 n10, com.kakao.adfit.a.c c0) {
        static final class com.kakao.adfit.d.l1.a extends Lambda implements a {
            final l1 a;

            public com.kakao.adfit.d.l1.a(l1 l10) {
                this.a = l10;
                super(0);
            }

            public final void a() {
                this.a.b().a(true);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.l1.b extends Lambda implements a {
            final com.kakao.adfit.d.l1.f a;

            public com.kakao.adfit.d.l1.b(com.kakao.adfit.d.l1.f l1$f0) {
                this.a = l1$f0;
                super(0);
            }

            public final void a() {
                this.a.d();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.l1.c extends Lambda implements a {
            final com.kakao.adfit.d.l1.f a;

            public com.kakao.adfit.d.l1.c(com.kakao.adfit.d.l1.f l1$f0) {
                this.a = l1$f0;
                super(0);
            }

            public final void a() {
                this.a.g();
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.l1.k extends Lambda implements l {
            final l1 a;

            public com.kakao.adfit.d.l1.k(l1 l10) {
                this.a = l10;
                super(1);
            }

            public final Boolean a(String s) {
                A.checkNotNullParameter(s, "url");
                OnPrivateAdEventListener onPrivateAdEventListener0 = this.a.b().getPrivateAdEventListener();
                if(onPrivateAdEventListener0 != null) {
                    onPrivateAdEventListener0.onPrivateAdEvent(s);
                    return L.INSTANCE == null ? false : true;
                }
                return false;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.a(((String)object0));
            }
        }


        static final class com.kakao.adfit.d.l1.l extends Lambda implements l {
            final com.kakao.adfit.a.c a;
            final l1 b;

            public com.kakao.adfit.d.l1.l(com.kakao.adfit.a.c c0, l1 l10) {
                this.a = c0;
                this.b = l10;
                super(1);
            }

            public final void a(View view0) {
                A.checkNotNullParameter(view0, "it");
                this.a.a().c();
                AdClickListener talkNativeAdBinder$AdClickListener0 = this.b.b().getAdClickListener();
                if(talkNativeAdBinder$AdClickListener0 != null) {
                    talkNativeAdBinder$AdClickListener0.onAdClicked(this.b.b());
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((View)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.l1.m extends Lambda implements l {
            final l1 a;

            public com.kakao.adfit.d.l1.m(l1 l10) {
                this.a = l10;
                super(1);
            }

            public final void a(View view0) {
                A.checkNotNullParameter(view0, "it");
                AdClickListener talkNativeAdBinder$AdClickListener0 = this.a.b().getAdClickListener();
                if(talkNativeAdBinder$AdClickListener0 != null) {
                    talkNativeAdBinder$AdClickListener0.onAdClicked(this.a.b());
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((View)object0));
                return L.INSTANCE;
            }
        }


        public static final class n implements v {
            final l1 a;

            public n(l1 l10) {
                this.a = l10;
                super();
            }

            @Override  // com.kakao.adfit.n.v
            public void a() {
            }

            public void a(Lifecycle.Event lifecycle$Event0) {
                A.checkNotNullParameter(lifecycle$Event0, "next");
                if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
                    this.a.b().unbind();
                }
            }

            @Override  // com.kakao.adfit.n.v
            public void a(k k0) {
                com.kakao.adfit.n.v.a.a(this, k0);
            }

            @Override  // com.kakao.adfit.n.v
            public void a(Object object0) {
                this.a(((Lifecycle.Event)object0));
            }
        }

        A.checkNotNullParameter(k10, "binder");
        com.kakao.adfit.d.l1.f l1$f1;
        j0 j01;
        A.checkNotNullParameter(talkNativeAdLayout0, "layout");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(n10, "model");
        A.checkNotNullParameter(c0, "event");
        super();
        this.a = k10;
        this.b = talkNativeAdLayout0;
        ArrayList arrayList0 = new ArrayList();
        this.c = arrayList0;
        com.kakao.adfit.d.j j0 = new com.kakao.adfit.d.j();
        this.e = j0;
        com.kakao.adfit.d.l1.k l1$k0 = new com.kakao.adfit.d.l1.k(this);
        this.f = l1$k0;
        com.kakao.adfit.d.l1.l l1$l0 = new com.kakao.adfit.d.l1.l(c0, this);
        this.g = l1$l0;
        com.kakao.adfit.d.l1.m l1$m0 = new com.kakao.adfit.d.l1.m(this);
        this.h = l1$m0;
        this.i = com.kakao.adfit.common.lifecycle.a.a(y0, new n(this));
        FrameLayout frameLayout0 = talkNativeAdLayout0.getContainerView();
        u1 u10 = new u1(frameLayout0, talkNativeAdLayout0.getName$library_kakaoRelease(), y0, c0, n10.l(), n10.f(), n10.p());
        j0 j00 = u10.d();
        arrayList0.add(u10);
        if(talkNativeAdLayout0.getContainerViewClickable()) {
            arrayList0.add(new com.kakao.adfit.d.l(frameLayout0, n10.b(), n10.q(), j0, l1$k0, l1$l0));
        }
        arrayList0.add(new j(frameLayout0, talkNativeAdLayout0.getMediaAdView(), n10.o(), l1$k0));
        TalkMediaAdView talkMediaAdView0 = talkNativeAdLayout0.getMediaAdView();
        FrameLayout frameLayout1 = talkNativeAdLayout0.getContainerView();
        boolean z = k10.a();
        AdFitVideoAutoPlayPolicy adFitVideoAutoPlayPolicy0 = k10.getVideoAutoPlayPolicy();
        com.kakao.adfit.d.l1.g l1$g0 = null;
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("viewableTracker");
            j01 = null;
        }
        else {
            j01 = j00;
        }
        com.kakao.adfit.d.l1.f l1$f0 = new com.kakao.adfit.d.l1.f(talkMediaAdView0, frameLayout1, n10, z, adFitVideoAutoPlayPolicy0, j01);
        arrayList0.add(l1$f0);
        arrayList0.add(new com.kakao.adfit.d.l(talkMediaAdView0, n10.b(), n10.q(), j0, l1$k0, l1$l0));
        b b0 = l1$f0.f();
        if(b0 == null) {
            l1$f1 = l1$f0;
        }
        else {
            arrayList0.add(new com.kakao.adfit.d.l(b0, n10.b(), n10.q(), j0, l1$k0, l1$l0));
            l1$f1 = l1$f0;
            l1$f1.a(new com.kakao.adfit.d.l1.a(this));
        }
        if(n10.j() != null) {
            arrayList0.add(new com.kakao.adfit.d.k(talkMediaAdView0.getAdInfoPositionView(), n10.d(), j0, l1$k0));
        }
        o o0 = n10.n();
        if(o0 instanceof h0) {
            l1$g0 = new com.kakao.adfit.d.l1.g(talkMediaAdView0, talkNativeAdLayout0.getContainerView(), ((h0)o0), j00, l1$k0, l1$m0);
        }
        else if(o0 instanceof q1) {
            l1$g0 = new i(talkMediaAdView0, talkNativeAdLayout0.getContainerView(), ((q1)o0), j00, l1$k0, l1$m0);
        }
        else if(o0 instanceof p0) {
            l1$g0 = new h(talkMediaAdView0, talkNativeAdLayout0.getContainerView(), ((p0)o0), j00, l1$k0, l1$m0);
        }
        else {
            talkMediaAdView0.getHintView().setVisibility(8);
        }
        this.d = l1$g0;
        if(l1$g0 != null) {
            arrayList0.add(l1$g0);
            l1$g0.b(new com.kakao.adfit.d.l1.b(l1$f1));
            if(n10.m() instanceof m0) {
                l1$g0.a(new com.kakao.adfit.d.l1.c(l1$f1));
            }
        }
        c0.e().c();
    }

    public final void a() {
        e l1$e0 = this.d;
        if(l1$e0 != null) {
            l1$e0.d();
        }
    }

    public final k1 b() {
        return this.a;
    }

    public final TalkNativeAdLayout c() {
        return this.b;
    }

    public final void d() {
        this.d = null;
        this.i.a();
        for(Object object0: this.c) {
            ((t1)object0).c();
        }
        this.c.clear();
    }
}

