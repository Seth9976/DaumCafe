package com.kakao.adfit.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView.SurfaceTextureListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.ads.media.widget.ImageMediaView;
import com.kakao.adfit.c.c;
import com.kakao.adfit.d.e0;
import com.kakao.adfit.d.f0;
import java.util.Formatter;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h extends g implements TextureView.SurfaceTextureListener, e0 {
    public static final class a {
        private final StringBuilder a;
        private final Formatter b;

        public a() {
            super();
            StringBuilder stringBuilder0 = new StringBuilder();
            this.a = stringBuilder0;
            this.b = new Formatter(stringBuilder0);
        }

        public final String a(int v) {
            this.a.setLength(0);
            String s = this.b.format("%02d:%02d", ((int)(v / 1000 / 60)), ((int)(v / 1000 % 60))).toString();
            A.checkNotNullExpressionValue(s, "formatter.format(\"%02d:%02d\", min, sec).toString()");
            return s;
        }
    }

    public abstract class b {
        public static final int[] a;

        static {
            int[] arr_v = new int[com.kakao.adfit.d.d0.b.values().length];
            try {
                arr_v[com.kakao.adfit.d.d0.b.d.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[com.kakao.adfit.d.d0.b.a.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[com.kakao.adfit.d.d0.b.b.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[com.kakao.adfit.d.d0.b.c.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[com.kakao.adfit.d.d0.b.e.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[com.kakao.adfit.d.d0.b.f.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[com.kakao.adfit.d.d0.b.g.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            b.a = arr_v;
        }
    }

    private final a A;
    private final Runnable B;
    private final Runnable C;
    private final String m;
    private com.kakao.adfit.d.d0.b n;
    private final c o;
    private final ImageMediaView p;
    private final View q;
    private final ImageView r;
    private final ImageView s;
    private final TextView t;
    private final ProgressBar u;
    private final ViewGroup v;
    private final Button w;
    private final ImageView x;
    private Surface y;
    private float z;

    public h(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.m = "VideoTypeExpandableAdView@" + this.hashCode();
        this.n = com.kakao.adfit.d.d0.b.a;
        c c0 = new c(context0, attributeSet0, v);
        c0.setSurfaceTextureListener(this);
        c0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        this.o = c0;
        ImageMediaView imageMediaView0 = new ImageMediaView(context0, attributeSet0, v);
        imageMediaView0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageMediaView0.setAdjustViewBounds(true);
        imageMediaView0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        this.p = imageMediaView0;
        View view0 = LayoutInflater.from(context0).inflate(layout.adfit_bizboard_video_ad_layout, this.getWrapperLayout(), false);
        A.checkNotNullExpressionValue(view0, "from(context).inflate(R.…ut, wrapperLayout, false)");
        this.q = view0;
        View view1 = this.getPanelLayout().findViewById(id.videoPlayButton);
        A.checkNotNullExpressionValue(view1, "panelLayout.findViewById(R.id.videoPlayButton)");
        this.r = (ImageView)view1;
        View view2 = this.getPanelLayout().findViewById(id.videoSoundButton);
        A.checkNotNullExpressionValue(view2, "panelLayout.findViewById(R.id.videoSoundButton)");
        this.s = (ImageView)view2;
        View view3 = this.getPanelLayout().findViewById(id.videoRemainingTimeTextView);
        A.checkNotNullExpressionValue(view3, "panelLayout.findViewById…deoRemainingTimeTextView)");
        this.t = (TextView)view3;
        View view4 = this.getPanelLayout().findViewById(id.videoLoadingProgressBar);
        A.checkNotNullExpressionValue(view4, "panelLayout.findViewById….videoLoadingProgressBar)");
        this.u = (ProgressBar)view4;
        View view5 = this.getPanelLayout().findViewById(id.errorLayout);
        A.checkNotNullExpressionValue(view5, "panelLayout.findViewById(R.id.errorLayout)");
        this.v = (ViewGroup)view5;
        View view6 = this.getPanelLayout().findViewById(id.videoCtaButton);
        A.checkNotNullExpressionValue(view6, "panelLayout.findViewById(R.id.videoCtaButton)");
        this.w = (Button)view6;
        View view7 = this.getPanelLayout().findViewById(id.videoCloseButton);
        A.checkNotNullExpressionValue(view7, "panelLayout.findViewById(R.id.videoCloseButton)");
        this.x = (ImageView)view7;
        this.z = 1.777778f;
        this.A = new a();
        this.B = new p(this, 0);
        this.C = new p(this, 1);
        this.getWrapperLayout().addView(c0);
        this.getWrapperLayout().addView(this.getImageView());
        this.getWrapperLayout().addView(this.getPanelLayout());
        this.getWrapperLayout().setAspectRatio(this.getAspectRatio());
        c0.setAspectRatio(this.getAspectRatio());
        this.getImageView().setAspectRatio(this.getAspectRatio());
        ((ViewGroup)view5).setOnClickListener(new o(this, 1));
        this.getCtaButton().setOnClickListener(new o(this, 2));
        ((ImageView)view7).setOnClickListener(new o(this, 3));
    }

    public h(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final void A() {
        this.r.setVisibility(0);
        CharSequence charSequence0 = this.getResources().getText(string.adfit_play_btn_description);
        this.r.setContentDescription(charSequence0);
        o o0 = new o(this, 6);
        this.r.setOnClickListener(o0);
        this.r.setImageResource(drawable.adfit_video_play_btn);
    }

    private final void B() {
        public static final class com.kakao.adfit.e.h.c implements Animation.AnimationListener {
            final h a;

            public com.kakao.adfit.e.h.c(h h0) {
                this.a = h0;
                super();
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
                A.checkNotNullParameter(animation0, "animation");
                if(h.a(this.a) == com.kakao.adfit.d.d0.b.d) {
                    this.a.getImageView().setVisibility(4);
                }
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationRepeat(Animation animation0) {
                A.checkNotNullParameter(animation0, "animation");
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationStart(Animation animation0) {
                A.checkNotNullParameter(animation0, "animation");
            }
        }

        this.setClickable(true);
        this.o.setVisibility(0);
        if(this.getImageView().getVisibility() == 0) {
            Animation animation0 = this.getImageView().getAnimation();
            if(animation0 == null || animation0.hasEnded()) {
                AlphaAnimation alphaAnimation0 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation0.setDuration(700L);
                alphaAnimation0.setInterpolator(new AccelerateInterpolator());
                alphaAnimation0.setAnimationListener(new com.kakao.adfit.e.h.c(this));
                this.getImageView().startAnimation(alphaAnimation0);
            }
        }
        this.getImageView().setVisibility(4);
        this.getPanelLayout().setVisibility(0);
        this.v.setVisibility(8);
        this.o();
        this.E();
        this.D();
        this.n();
    }

    private final void C() {
        this.t.setVisibility(0);
        this.updateVideoAdProgress();
    }

    private final void D() {
        this.C();
        Handler handler0 = this.getHandler();
        if(handler0 != null) {
            handler0.removeCallbacks(this.C);
            handler0.postDelayed(this.C, 3000L);
        }
    }

    private final void E() {
        f0 f00 = (f0)this.getViewModel();
        if(f00 != null && f00.c() && !f00.z()) {
            this.s.setVisibility(8);
            return;
        }
        f0 f01 = (f0)this.getViewModel();
        if((f01 == null ? 0.0f : f01.y()) > 0.0f) {
            this.F();
            return;
        }
        this.G();
    }

    private final void F() {
        this.s.setVisibility(0);
        this.s.setImageResource(drawable.adfit_bizboard_ext_video_sound_on_btn);
        CharSequence charSequence0 = this.getResources().getText(string.adfit_sound_off_description);
        this.s.setContentDescription(charSequence0);
        o o0 = new o(this, 5);
        this.s.setOnClickListener(o0);
    }

    private final void G() {
        this.s.setVisibility(0);
        this.s.setImageResource(drawable.adfit_bizboard_ext_video_sound_off_btn);
        CharSequence charSequence0 = this.getResources().getText(string.adfit_sound_on_description);
        this.s.setContentDescription(charSequence0);
        o o0 = new o(this, 0);
        this.s.setOnClickListener(o0);
    }

    public void H() {
        com.kakao.adfit.d.e0.a.a(this);
    }

    public static final com.kakao.adfit.d.d0.b a(h h0) {
        return h0.n;
    }

    private static final void a(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.s();
        }
    }

    private static final void b(h h0) {
        A.checkNotNullParameter(h0, "this$0");
        if(h0.n == com.kakao.adfit.d.d0.b.d) {
            h0.o();
        }
    }

    private static final void b(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.i();
        }
    }

    private static final void c(h h0) {
        A.checkNotNullParameter(h0, "this$0");
        if(h0.n == com.kakao.adfit.d.d0.b.d) {
            h0.p();
        }
    }

    private static final void c(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.p();
        }
    }

    private static final void d(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.g();
        }
    }

    private static final void e(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.m();
        }
    }

    private static final void f(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.t();
        }
    }

    private static final void g(h h0, View view0) {
        A.checkNotNullParameter(h0, "this$0");
        f0 f00 = (f0)h0.getViewModel();
        if(f00 != null) {
            f00.h();
        }
    }

    @Override  // com.kakao.adfit.e.a
    public float getAspectRatio() {
        return this.z;
    }

    @Override  // com.kakao.adfit.e.g
    public Button getCtaButton() {
        return this.w;
    }

    @Override  // com.kakao.adfit.e.a
    public ImageView getImageView() {
        return this.getImageView();
    }

    public ImageMediaView getImageView() {
        return this.p;
    }

    @Override  // com.kakao.adfit.e.a
    public View getPanelLayout() {
        return this.q;
    }

    @Override  // com.kakao.adfit.e.a
    public void i() {
        this.setViewState(com.kakao.adfit.d.d0.b.f);
    }

    @Override  // com.kakao.adfit.e.a
    public void j() {
        super.j();
        this.updateVideoAdViewState();
    }

    @Override  // com.kakao.adfit.e.a
    public void k() {
        this.setViewState(com.kakao.adfit.d.d0.b.b);
    }

    private final void n() {
        this.u.setVisibility(8);
    }

    private final void o() {
        if(this.n == com.kakao.adfit.d.d0.b.d) {
            try {
                Object object0 = this.getContext().getSystemService("accessibility");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                if(((AccessibilityManager)object0).isEnabled() && ((AccessibilityManager)object0).isTouchExplorationEnabled()) {
                    this.x();
                    return;
                }
            }
            catch(Exception unused_ex) {
            }
        }
        this.r.setVisibility(8);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
        Surface surface0 = new Surface(surfaceTexture0);
        this.y = surface0;
        f0 f00 = (f0)this.getViewModel();
        if(f00 != null) {
            f00.a(surface0);
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
        f0 f00 = (f0)this.getViewModel();
        if(f00 != null) {
            f00.l();
        }
        Surface surface0 = this.y;
        if(surface0 != null) {
            surface0.release();
        }
        this.y = null;
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
    }

    private final void p() {
        this.t.setVisibility(4);
    }

    @Override  // android.view.View
    public boolean performClick() {
        if(this.n == com.kakao.adfit.d.d0.b.d) {
            this.y();
            this.D();
            super.performClick();
            return true;
        }
        return super.performClick();
    }

    private final void q() {
        this.s.setVisibility(4);
    }

    private final void r() {
        if(this.o.getVisibility() == 0 && this.o.isAvailable()) {
            f0 f00 = (f0)this.getViewModel();
            Integer integer0 = f00 == null ? null : f00.B();
            if(integer0 != null && ((int)integer0) > 0) {
                Bitmap bitmap0 = this.o.getBitmap();
                if(bitmap0 != null) {
                    this.getImageView().setImageBitmap(bitmap0);
                }
            }
        }
        this.o.setVisibility(4);
        this.getImageView().setVisibility(0);
        this.getPanelLayout().setVisibility(0);
        this.v.setVisibility(8);
        this.o();
        this.q();
        this.p();
        this.n();
    }

    private final void s() {
        this.o.setVisibility(4);
        this.getImageView().setVisibility(4);
        this.getPanelLayout().setVisibility(0);
        this.v.setVisibility(0);
        this.o();
        this.q();
        this.p();
        this.n();
    }

    @Override  // com.kakao.adfit.e.a
    public void setAspectRatio(float f) {
        if(this.z != f) {
            this.z = f;
            this.getWrapperLayout().setAspectRatio(f);
            this.o.setAspectRatio(f);
            this.getImageView().setAspectRatio(f);
        }
    }

    public final void setVideoAdViewModel(f0 f00) {
        if(A.areEqual(this.getViewModel(), f00)) {
            return;
        }
        this.setViewModel(f00);
        this.H();
    }

    private final void setViewState(com.kakao.adfit.d.d0.b d0$b0) {
        com.kakao.adfit.d.d0.b d0$b1 = this.n;
        if(d0$b1 == d0$b0) {
            return;
        }
        int[] arr_v = b.a;
        boolean z = true;
        if(arr_v[d0$b1.ordinal()] == 1) {
            Animation animation0 = this.getImageView().getAnimation();
            if(animation0 != null) {
                animation0.cancel();
                this.getImageView().clearAnimation();
            }
            Handler handler0 = this.getHandler();
            if(handler0 != null) {
                handler0.removeCallbacks(this.B);
                handler0.removeCallbacks(this.C);
            }
        }
        this.n = d0$b0;
        switch(arr_v[d0$b0.ordinal()]) {
            case 1: {
                this.B();
                break;
            }
            case 2: {
                this.t();
                break;
            }
            case 3: {
                this.u();
                break;
            }
            case 4: {
                this.v();
                break;
            }
            case 5: {
                this.z();
                break;
            }
            case 6: {
                this.r();
                break;
            }
            case 7: {
                this.s();
            }
        }
        c c0 = this.o;
        if(d0$b0 != com.kakao.adfit.d.d0.b.d) {
            z = false;
        }
        c0.setKeepScreenOn(z);
    }

    private final void t() {
        this.o.setVisibility(0);
        this.getImageView().setVisibility(0);
        this.getPanelLayout().setVisibility(8);
        this.v.setVisibility(8);
    }

    private final void u() {
        Drawable drawable0;
        ImageMediaView imageMediaView0 = this.getImageView();
        f0 f00 = (f0)this.getViewModel();
        if(f00 == null) {
            drawable0 = this.getDefaultImageDrawable();
        }
        else {
            drawable0 = f00.A();
            if(drawable0 == null) {
                drawable0 = this.getDefaultImageDrawable();
            }
        }
        imageMediaView0.setImageDrawable(drawable0);
        this.o.setVisibility(0);
        this.getImageView().setVisibility(0);
        this.getPanelLayout().setVisibility(8);
        this.v.setVisibility(8);
        this.o();
        this.E();
        this.C();
        this.n();
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdImage() {
        Drawable drawable0;
        if(this.n != com.kakao.adfit.d.d0.b.f && this.n != com.kakao.adfit.d.d0.b.g) {
            ImageMediaView imageMediaView0 = this.getImageView();
            f0 f00 = (f0)this.getViewModel();
            if(f00 == null) {
                drawable0 = this.getDefaultImageDrawable();
            }
            else {
                drawable0 = f00.A();
                if(drawable0 == null) {
                    drawable0 = this.getDefaultImageDrawable();
                }
            }
            imageMediaView0.setImageDrawable(drawable0);
        }
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdProgress() {
        int v;
        if(this.n == com.kakao.adfit.d.d0.b.f) {
            f0 f01 = (f0)this.getViewModel();
            v = f01 == null ? 0 : f01.e();
        }
        else {
            f0 f00 = (f0)this.getViewModel();
            v = f00 == null ? 0 : f00.j();
        }
        String s = this.A.a(v);
        this.t.setText(s);
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdSize() {
        f0 f00 = (f0)this.getViewModel();
        if(f00 == null) {
            return;
        }
        this.setAspectRatio(((float)f00.getVideoWidth()) / ((float)f00.getVideoHeight()));
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdSurface() {
        Surface surface0 = this.y;
        if(surface0 != null) {
            if(!surface0.isValid()) {
                surface0 = null;
            }
            if(surface0 != null) {
                f0 f00 = (f0)this.getViewModel();
                if(f00 != null) {
                    f00.a(surface0);
                }
            }
        }
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdViewState() {
        com.kakao.adfit.d.d0.b d0$b0;
        if(this.a()) {
            return;
        }
        f0 f00 = (f0)this.getViewModel();
        if(f00 == null) {
            d0$b0 = com.kakao.adfit.d.d0.b.a;
        }
        else {
            d0$b0 = f00.a();
            if(d0$b0 == null) {
                d0$b0 = com.kakao.adfit.d.d0.b.a;
            }
        }
        this.setViewState(d0$b0);
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdVolume() {
        f0 f00 = (f0)this.getViewModel();
        if((f00 == null ? 0.0f : f00.y()) > 0.0f) {
            this.F();
            return;
        }
        this.G();
    }

    private final void v() {
        this.o.setVisibility(0);
        this.getImageView().setVisibility(0);
        this.getPanelLayout().setVisibility(0);
        this.v.setVisibility(8);
        this.o();
        this.E();
        this.C();
        this.w();
    }

    private final void w() {
        this.u.setVisibility(0);
    }

    private final void x() {
        this.r.setVisibility(0);
        this.r.setImageResource(drawable.adfit_video_pause_btn);
        CharSequence charSequence0 = this.getResources().getText(string.adfit_pause_btn_description);
        this.r.setContentDescription(charSequence0);
        o o0 = new o(this, 4);
        this.r.setOnClickListener(o0);
    }

    private final void y() {
        this.x();
        Handler handler0 = this.getHandler();
        if(handler0 != null) {
            handler0.removeCallbacks(this.B);
            handler0.postDelayed(this.B, 3000L);
        }
    }

    private final void z() {
        this.o.setVisibility(0);
        this.getImageView().setVisibility(4);
        this.getPanelLayout().setVisibility(0);
        this.v.setVisibility(8);
        this.A();
        this.E();
        this.C();
        this.n();
    }
}

