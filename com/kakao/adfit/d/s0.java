package com.kakao.adfit.d;

import U7.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.y;
import com.kakao.adfit.ads.OnPrivateAdEventListener;
import com.kakao.adfit.ads.media.MediaAdView;
import com.kakao.adfit.ads.media.NativeAdBinder.AdClickListener;
import com.kakao.adfit.ads.media.NativeAdBinder;
import com.kakao.adfit.ads.media.NativeAdLayout.ImageResIds;
import com.kakao.adfit.ads.media.NativeAdLayout;
import com.kakao.adfit.ads.media.NativeAdVideoPlayPolicy;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.v;
import java.util.ArrayList;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class s0 {
    static final class a extends t1 implements c {
        private final MediaAdView b;
        private final j0 c;

        public a(MediaAdView mediaAdView0, b x0$b0, String s, v0 v00) {
            A.checkNotNullParameter(mediaAdView0, "view");
            A.checkNotNullParameter(x0$b0, "image");
            A.checkNotNullParameter(v00, "imageLoader");
            super();
            this.b = mediaAdView0;
            j0 j00 = new j0(mediaAdView0, x0$b0);
            this.c = j00;
            v00.a(x0$b0.b(), this);
            mediaAdView0.setViewModel(j00);
            mediaAdView0.setContentDescription(s);
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s) {
            com.kakao.adfit.d.v0.c.a.a(this, s);
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, Bitmap bitmap0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(bitmap0, "image");
            BitmapDrawable bitmapDrawable0 = new BitmapDrawable(this.b.getResources(), bitmap0);
            this.c.a(bitmapDrawable0);
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, k k0) {
            com.kakao.adfit.d.v0.c.a.a(this, s, k0);
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, Exception exception0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(exception0, "e");
        }

        @Override  // com.kakao.adfit.d.t1
        public void b() {
            this.b.setViewModel(null);
        }
    }

    static final class com.kakao.adfit.d.s0.b extends t1 implements c {
        private final MediaAdView b;
        private s1 c;
        private k d;

        public com.kakao.adfit.d.s0.b(MediaAdView mediaAdView0, f x0$f0, String s, NativeAdVideoPlayPolicy nativeAdVideoPlayPolicy0, com.kakao.adfit.a.c c0, com.kakao.adfit.n.j0 j00, v0 v00) {
            public static final class com.kakao.adfit.d.s0.b.a extends Lambda implements l {
                final com.kakao.adfit.n.j0 a;
                final com.kakao.adfit.d.s0.b b;
                final com.kakao.adfit.a.c c;

                public com.kakao.adfit.d.s0.b.a(com.kakao.adfit.n.j0 j00, com.kakao.adfit.d.s0.b s0$b0, com.kakao.adfit.a.c c0) {
                    this.a = j00;
                    this.b = s0$b0;
                    this.c = c0;
                    super(1);
                }

                public final void a(float f) {
                    com.kakao.adfit.d.s0.b.a(this.b).a(f >= com.kakao.adfit.n.j0.a(this.a), this.c.f().b());
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.a(((Number)object0).floatValue());
                    return L.INSTANCE;
                }
            }

            A.checkNotNullParameter(mediaAdView0, "view");
            A.checkNotNullParameter(x0$f0, "video");
            A.checkNotNullParameter(nativeAdVideoPlayPolicy0, "policy");
            A.checkNotNullParameter(c0, "event");
            A.checkNotNullParameter(j00, "viewableTracker");
            A.checkNotNullParameter(v00, "imageLoader");
            super();
            this.b = mediaAdView0;
            Context context0 = mediaAdView0.getContext();
            A.checkNotNullExpressionValue(context0, "view.context");
            this.c = new s1(context0, mediaAdView0, x0$f0, nativeAdVideoPlayPolicy0);
            b x0$b0 = x0$f0.b();
            String s1 = x0$b0 == null ? null : x0$b0.b();
            if(s1 != null) {
                v00.a(s1, this);
            }
            mediaAdView0.setViewModel(this.c);
            mediaAdView0.setContentDescription(s);
            this.d = j00.a(new com.kakao.adfit.d.s0.b.a(j00, this, c0));
        }

        public static final s1 a(com.kakao.adfit.d.s0.b s0$b0) {
            return s0$b0.c;
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s) {
            com.kakao.adfit.d.v0.c.a.a(this, s);
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, Bitmap bitmap0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(bitmap0, "image");
            this.c.a(new BitmapDrawable(this.b.getResources(), bitmap0));
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, k k0) {
            com.kakao.adfit.d.v0.c.a.a(this, s, k0);
        }

        @Override  // com.kakao.adfit.d.v0$c
        public void a(String s, Exception exception0) {
            A.checkNotNullParameter(s, "url");
            A.checkNotNullParameter(exception0, "e");
        }

        @Override  // com.kakao.adfit.d.t1
        public void b() {
            this.b.setViewModel(null);
            this.c.f();
            k k0 = this.d;
            if(k0 != null) {
                k0.a();
            }
            this.d = null;
        }
    }

    private final NativeAdBinder a;
    private final NativeAdLayout b;
    private final y c;
    private final x0 d;
    private final ArrayList e;
    private final j f;
    private final l g;
    private final l h;
    private final k i;
    private final com.kakao.adfit.n.j0 j;

    public s0(NativeAdBinder nativeAdBinder0, NativeAdLayout nativeAdLayout0, y y0, x0 x00, v0 v00) {
        static final class com.kakao.adfit.d.s0.c extends Lambda implements l {
            final s0 a;

            public com.kakao.adfit.d.s0.c(s0 s00) {
                this.a = s00;
                super(1);
            }

            public final Boolean a(String s) {
                A.checkNotNullParameter(s, "url");
                OnPrivateAdEventListener onPrivateAdEventListener0 = this.a.a().getPrivateAdEventListener();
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


        static final class d extends Lambda implements l {
            final s0 a;

            public d(s0 s00) {
                this.a = s00;
                super(1);
            }

            public final void a(View view0) {
                A.checkNotNullParameter(view0, "it");
                s0.a(this.a).i().a().c();
                AdClickListener nativeAdBinder$AdClickListener0 = this.a.a().getAdClickListener();
                if(nativeAdBinder$AdClickListener0 != null) {
                    nativeAdBinder$AdClickListener0.onAdClicked(this.a.a());
                }
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((View)object0));
                return L.INSTANCE;
            }
        }


        public static final class e implements v {
            final s0 a;

            public e(s0 s00) {
                this.a = s00;
                super();
            }

            @Override  // com.kakao.adfit.n.v
            public void a() {
            }

            public void a(Lifecycle.Event lifecycle$Event0) {
                A.checkNotNullParameter(lifecycle$Event0, "next");
                if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
                    this.a.a().unbind();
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

        A.checkNotNullParameter(nativeAdBinder0, "binder");
        A.checkNotNullParameter(nativeAdLayout0, "layout");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(x00, "ad");
        A.checkNotNullParameter(v00, "imageLoader");
        super();
        this.a = nativeAdBinder0;
        this.b = nativeAdLayout0;
        this.c = y0;
        this.d = x00;
        ArrayList arrayList0 = new ArrayList();
        this.e = arrayList0;
        this.f = new j();
        this.g = new com.kakao.adfit.d.s0.c(this);
        this.h = new d(this);
        this.i = com.kakao.adfit.common.lifecycle.a.a(y0, new e(this));
        u1 u10 = this.c(nativeAdLayout0.getContainerView());
        this.j = u10.d();
        arrayList0.add(u10);
        if(nativeAdLayout0.getContainerViewClickable()) {
            arrayList0.add(this.b(nativeAdLayout0.getContainerView()));
        }
        TextView textView0 = nativeAdLayout0.getTitleView();
        if(textView0 != null) {
            arrayList0.add(this.a(textView0, x00.s()));
            if(nativeAdLayout0.getTitleViewClickable()) {
                arrayList0.add(this.b(textView0));
            }
        }
        TextView textView1 = nativeAdLayout0.getBodyView();
        if(textView1 != null) {
            arrayList0.add(this.a(textView1, x00.e()));
            if(nativeAdLayout0.getBodyViewClickable()) {
                arrayList0.add(this.b(textView1));
            }
        }
        Button button0 = nativeAdLayout0.getCallToActionButton();
        if(button0 != null) {
            arrayList0.add(this.a(button0, x00.f()));
            arrayList0.add(this.b(button0));
        }
        ImageView imageView0 = nativeAdLayout0.getAdInfoIconView();
        if(imageView0 != null) {
            if(x00.t()) {
                ImageResIds nativeAdLayout$ImageResIds0 = nativeAdLayout0.getAdInfoIconResIds();
                A.checkNotNull(nativeAdLayout$ImageResIds0);
                arrayList0.add(this.a(imageView0, x00.a(), nativeAdLayout$ImageResIds0, v00));
            }
            if(x00.u()) {
                arrayList0.add(this.a(imageView0));
            }
            else {
                arrayList0.add(this.b(imageView0));
            }
        }
        ImageView imageView1 = nativeAdLayout0.getProfileIconView();
        if(imageView1 != null) {
            ImageResIds nativeAdLayout$ImageResIds1 = nativeAdLayout0.getProfileIconResIds();
            A.checkNotNull(nativeAdLayout$ImageResIds1);
            arrayList0.add(this.b(imageView1, x00.p(), nativeAdLayout$ImageResIds1, v00));
            if(nativeAdLayout0.getProfileIconViewClickable()) {
                arrayList0.add(this.b(imageView1));
            }
        }
        TextView textView2 = nativeAdLayout0.getProfileNameView();
        if(textView2 != null) {
            arrayList0.add(this.a(textView2, x00.q()));
            if(nativeAdLayout0.getProfileNameViewClickable()) {
                arrayList0.add(this.b(textView2));
            }
        }
        MediaAdView mediaAdView0 = nativeAdLayout0.getMediaAdView();
        if(mediaAdView0 != null) {
            com.kakao.adfit.d.x0.d x0$d0 = x00.m();
            if(x0$d0 instanceof b) {
                arrayList0.add(this.a(mediaAdView0, ((b)x00.m()), v00));
                if(nativeAdLayout0.getMediaAdViewClickable()) {
                    arrayList0.add(this.b(mediaAdView0));
                }
            }
            else if(x0$d0 instanceof f) {
                arrayList0.add(this.a(mediaAdView0, ((f)x00.m()), v00));
            }
        }
        x00.i().e().c();
    }

    private final com.kakao.adfit.d.a a(ImageView imageView0, b x0$b0, ImageResIds nativeAdLayout$ImageResIds0, v0 v00) {
        return new com.kakao.adfit.d.a(imageView0, x0$b0, nativeAdLayout$ImageResIds0.getDefaultResId(), nativeAdLayout$ImageResIds0.getErrorResId(), v00);
    }

    private final com.kakao.adfit.d.k a(View view0) {
        return new com.kakao.adfit.d.k(view0, this.d.b(), this.f, this.g);
    }

    private final p1 a(TextView textView0, com.kakao.adfit.d.x0.e x0$e0) {
        return new p1(textView0, x0$e0);
    }

    private final a a(MediaAdView mediaAdView0, b x0$b0, v0 v00) {
        return new a(mediaAdView0, x0$b0, this.d.d(), v00);
    }

    private final com.kakao.adfit.d.s0.b a(MediaAdView mediaAdView0, f x0$f0, v0 v00) {
        NativeAdVideoPlayPolicy nativeAdVideoPlayPolicy0 = this.a.getVideoPlayPolicy();
        A.checkNotNull(nativeAdVideoPlayPolicy0);
        return new com.kakao.adfit.d.s0.b(mediaAdView0, x0$f0, this.d.d(), nativeAdVideoPlayPolicy0, this.d.i(), this.j, v00);
    }

    public static final x0 a(s0 s00) {
        return s00.d;
    }

    public final NativeAdBinder a() {
        return this.a;
    }

    private final k0 b(ImageView imageView0, b x0$b0, ImageResIds nativeAdLayout$ImageResIds0, v0 v00) {
        return new k0(imageView0, x0$b0, nativeAdLayout$ImageResIds0.getDefaultResId(), nativeAdLayout$ImageResIds0.getErrorResId(), v00);
    }

    private final com.kakao.adfit.d.l b(View view0) {
        return new com.kakao.adfit.d.l(view0, this.d.l(), this.d.i().b(), this.f, this.g, this.h);
    }

    public final NativeAdLayout b() {
        return this.b;
    }

    private final u1 c(View view0) {
        com.kakao.adfit.a.l l0 = this.d.v();
        boolean z = this.d.w();
        return new u1(view0, this.b.getName$library_kakaoRelease(), this.c, this.d.i(), l0, z);
    }

    public final void c() {
        this.i.a();
        for(Object object0: this.e) {
            ((t1)object0).c();
        }
        this.e.clear();
    }
}

