package com.kakao.adfit.ads.media;

import U7.l;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.d.d0.b;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.r;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@r
@Metadata(d1 = {"\u0000\u008E\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\r\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001A\u00020\f2\u0006\u0010\u0013\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0010J\u000F\u0010\r\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\r\u0010\u0012J#\u0010\r\u001A\u00020\f*\u00020\u00152\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\r\u0010\u0019R\u0017\u0010\u001E\u001A\u00020\u001A8\u0006\u00A2\u0006\f\n\u0004\b\r\u0010\u001B\u001A\u0004\b\u001C\u0010\u001DR\u001C\u0010!\u001A\n \u001F*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0011\u0010 R\u001C\u0010%\u001A\n \u001F*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b#\u0010$R\u001F\u0010+\u001A\n \u001F*\u0004\u0018\u00010&0&8\u0006\u00A2\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*R\u001C\u0010/\u001A\n \u001F*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b-\u0010.R\u001C\u00102\u001A\n \u001F*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b0\u00101R\u001F\u00106\u001A\n \u001F*\u0004\u0018\u00010,0,8\u0006\u00A2\u0006\f\n\u0004\b3\u0010.\u001A\u0004\b4\u00105R\u001F\u0010<\u001A\n \u001F*\u0004\u0018\u000107078\u0006\u00A2\u0006\f\n\u0004\b8\u00109\u001A\u0004\b:\u0010;R\u0017\u0010B\u001A\u00020=8\u0006\u00A2\u0006\f\n\u0004\b>\u0010?\u001A\u0004\b@\u0010AR\u0014\u0010F\u001A\u00020C8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bD\u0010ER\u001C\u0010J\u001A\n \u001F*\u0004\u0018\u00010G0G8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001A\u00020K8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001A\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010V\u001A\u00020S8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bT\u0010U\u00A8\u0006W"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdTemplateLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/adfit/d/d0$b;", "state", "Lkotlin/L;", "a", "(Lcom/kakao/adfit/d/d0$b;)V", "position", "(I)V", "b", "()V", "alphaValue", "setBottomPanelLayoutColorBackground", "Landroid/view/ViewGroup;", "Landroid/view/View;", "view", "index", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "Lcom/kakao/adfit/ads/media/MediaAdView;", "Lcom/kakao/adfit/ads/media/MediaAdView;", "getMediaAdView", "()Lcom/kakao/adfit/ads/media/MediaAdView;", "mediaAdView", "kotlin.jvm.PlatformType", "Landroid/view/View;", "panelLayout", "Landroid/widget/LinearLayout;", "c", "Landroid/widget/LinearLayout;", "topPanelLayout", "Landroid/widget/ImageView;", "d", "Landroid/widget/ImageView;", "getAdInfoIconView", "()Landroid/widget/ImageView;", "adInfoIconView", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "dataChargeMessageTextView", "f", "Landroid/view/ViewGroup;", "bottomPanelLayout", "g", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "Landroid/widget/Button;", "h", "Landroid/widget/Button;", "getCallToActionButton", "()Landroid/widget/Button;", "callToActionButton", "Lcom/kakao/adfit/ads/media/NativeAdLayout;", "i", "Lcom/kakao/adfit/ads/media/NativeAdLayout;", "getNativeAdLayout", "()Lcom/kakao/adfit/ads/media/NativeAdLayout;", "nativeAdLayout", "Landroid/widget/ProgressBar;", "j", "Landroid/widget/ProgressBar;", "videoProgressBar", "Landroid/graphics/drawable/Drawable;", "k", "Landroid/graphics/drawable/Drawable;", "bottomPanelBackground", "Landroid/graphics/drawable/ColorDrawable;", "l", "Landroid/graphics/drawable/ColorDrawable;", "bottomPanelColorBackground", "Landroid/animation/Animator;", "m", "Landroid/animation/Animator;", "bottomPanelBackgroundChangeAnimation", "", "n", "Z", "isBottomPanelBackgroundChanged", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class NativeAdTemplateLayout extends FrameLayout {
    public abstract class c {
        public static final int[] a;

        static {
            int[] arr_v = new int[b.values().length];
            try {
                arr_v[b.a.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.b.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.g.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.d.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.e.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.c.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.f.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            c.a = arr_v;
        }
    }

    private final MediaAdView a;
    private final View b;
    private final LinearLayout c;
    private final ImageView d;
    private final TextView e;
    private final ViewGroup f;
    private final TextView g;
    private final Button h;
    private final NativeAdLayout i;
    private final ProgressBar j;
    private final Drawable k;
    private final ColorDrawable l;
    private Animator m;
    private boolean n;

    public NativeAdTemplateLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public NativeAdTemplateLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public NativeAdTemplateLayout(Context context0, AttributeSet attributeSet0, int v) {
        static final class a extends Lambda implements l {
            final NativeAdTemplateLayout a;

            public a(NativeAdTemplateLayout nativeAdTemplateLayout0) {
                this.a = nativeAdTemplateLayout0;
                super(1);
            }

            public final void a(b d0$b0) {
                A.checkNotNullParameter(d0$b0, "state");
                NativeAdTemplateLayout.access$onVideoAdStateChanged(this.a, d0$b0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((b)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.ads.media.NativeAdTemplateLayout.b extends Lambda implements l {
            final NativeAdTemplateLayout a;

            public com.kakao.adfit.ads.media.NativeAdTemplateLayout.b(NativeAdTemplateLayout nativeAdTemplateLayout0) {
                this.a = nativeAdTemplateLayout0;
                super(1);
            }

            public final void a(int v) {
                NativeAdTemplateLayout.access$onVideoAdProgressChanged(this.a, v);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((Number)object0).intValue());
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        MediaAdView mediaAdView0 = new MediaAdView(context0, null, 0, 6, null);
        mediaAdView0.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 17));
        this.addView(mediaAdView0);
        this.a = mediaAdView0;
        View view0 = LayoutInflater.from(context0).inflate(layout.adfit_native_ad_template_layout, mediaAdView0, false);
        mediaAdView0.addView(view0);
        this.b = view0;
        LinearLayout linearLayout0 = (LinearLayout)view0.findViewById(id.topPanelLayout);
        this.c = linearLayout0;
        ImageView imageView0 = (ImageView)linearLayout0.findViewById(id.adInfoIconView);
        this.d = imageView0;
        this.e = (TextView)linearLayout0.findViewById(id.dataChargeMessageTextView);
        ViewGroup viewGroup0 = (ViewGroup)view0.findViewById(id.bottomPanelLayout);
        this.f = viewGroup0;
        TextView textView0 = (TextView)viewGroup0.findViewById(id.titleTextView);
        this.g = textView0;
        Button button0 = (Button)viewGroup0.findViewById(id.ctaButton);
        this.h = button0;
        this.i = new NativeAdLayout(this, false, textView0, false, null, false, button0, imageView0, null, null, false, null, null, false, mediaAdView0, false, null, 0x1BF3A, null);
        this.j = mediaAdView0.getVideoPanelView().getProgressBar();
        this.k = this.getResources().getDrawable(drawable.adfit_video_panel_shadow_bg, null);
        ColorDrawable colorDrawable0 = new ColorDrawable(0xFF000000);
        colorDrawable0.setAlpha(0);
        this.l = colorDrawable0;
        mediaAdView0.setOnVideoAdStateChangedListener$library_kakaoRelease(new a(this));
        mediaAdView0.setOnVideoAdProgressChangedListener$library_kakaoRelease(new com.kakao.adfit.ads.media.NativeAdTemplateLayout.b(this));
        if(!this.isInEditMode()) {
            this.a(mediaAdView0.getVideoViewState$library_kakaoRelease());
        }
    }

    public NativeAdTemplateLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final void a() {
        Animator animator0 = this.m;
        if(animator0 != null) {
            animator0.cancel();
            this.m = null;
        }
        ValueAnimator valueAnimator0 = ValueAnimator.ofInt(new int[]{Math.max(this.k.getAlpha(), 102), 0});
        valueAnimator0.addUpdateListener(new com.kakao.adfit.ads.media.b(this, 1));
        valueAnimator0.setInterpolator(new AccelerateInterpolator());
        valueAnimator0.setDuration(200L);
        valueAnimator0.start();
        this.m = valueAnimator0;
    }

    private final void a(int v) {
        if(((long)v) < 5000L) {
            if(this.n) {
                this.b();
            }
            return;
        }
        if(this.n) {
            return;
        }
        if(this.a.getVideoViewState$library_kakaoRelease() == b.f) {
            this.setBottomPanelLayoutColorBackground(0);
            return;
        }
        ValueAnimator valueAnimator0 = ValueAnimator.ofInt(new int[]{0, 102});
        valueAnimator0.addUpdateListener(new com.kakao.adfit.ads.media.b(this, 0));
        valueAnimator0.setInterpolator(new AccelerateInterpolator());
        valueAnimator0.setDuration(400L);
        valueAnimator0.start();
        this.m = valueAnimator0;
    }

    private final void a(ViewGroup viewGroup0, View view0, int v) {
        ViewParent viewParent0 = view0.getParent();
        ViewGroup viewGroup1 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
        if(A.areEqual(viewGroup1, viewGroup0)) {
            if(v < 0) {
                if(viewGroup1.indexOfChild(view0) == viewGroup1.getChildCount() - 1) {
                    return;
                }
            }
            else if(viewGroup1.indexOfChild(view0) == v) {
                return;
            }
        }
        if(viewGroup1 != null) {
            try {
                viewGroup1.removeView(view0);
            }
            catch(Exception unused_ex) {
            }
        }
        try {
            viewGroup0.addView(view0, v);
        }
        catch(Exception unused_ex) {
        }
    }

    private static final void a(NativeAdTemplateLayout nativeAdTemplateLayout0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(nativeAdTemplateLayout0, "this$0");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        nativeAdTemplateLayout0.setBottomPanelLayoutColorBackground(((int)(((Integer)object0))));
    }

    private final void a(b d0$b0) {
        int[] arr_v = c.a;
        switch(arr_v[d0$b0.ordinal()]) {
            case 1: {
                A.checkNotNullExpressionValue(this.b, "panelLayout");
                this.a(this.a, this.b, -1);
                this.c.setGravity(0x800015);
                this.e.setVisibility(8);
                this.b();
                break;
            }
            case 2: {
                A.checkNotNullExpressionValue(this.b, "panelLayout");
                this.a(this.a.getVideoPanelView(), this.b, 0);
                this.c.setGravity(0x800013);
                this.e.setVisibility(0);
                break;
            }
            case 3: {
                A.checkNotNullExpressionValue(this.b, "panelLayout");
                this.a(this.a, this.b, -1);
                this.e.setVisibility(8);
                break;
            }
            default: {
                this.e.setVisibility(8);
            }
        }
        switch(arr_v[d0$b0.ordinal()]) {
            case 4: 
            case 5: 
            case 6: {
                break;
            }
            case 7: {
                this.a();
                break;
            }
            default: {
                if(this.n) {
                    this.b();
                }
            }
        }
    }

    public static final void access$onVideoAdProgressChanged(NativeAdTemplateLayout nativeAdTemplateLayout0, int v) {
        nativeAdTemplateLayout0.a(v);
    }

    public static final void access$onVideoAdStateChanged(NativeAdTemplateLayout nativeAdTemplateLayout0, b d0$b0) {
        nativeAdTemplateLayout0.a(d0$b0);
    }

    private final void b() {
        if(!this.n) {
            return;
        }
        Animator animator0 = this.m;
        if(animator0 != null) {
            animator0.cancel();
            this.m = null;
        }
        Drawable drawable0 = this.getResources().getDrawable(drawable.adfit_video_progress, null);
        this.j.setProgressDrawable(drawable0);
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "context");
        int v = j.a(context0, 60);
        this.f.setMinimumHeight(v);
        this.f.setBackground(this.k);
        this.n = false;
    }

    private static final void b(NativeAdTemplateLayout nativeAdTemplateLayout0, ValueAnimator valueAnimator0) {
        A.checkNotNullParameter(nativeAdTemplateLayout0, "this$0");
        A.checkNotNullParameter(valueAnimator0, "it");
        Object object0 = valueAnimator0.getAnimatedValue();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        nativeAdTemplateLayout0.setBottomPanelLayoutColorBackground(((int)(((Integer)object0))));
    }

    public final ImageView getAdInfoIconView() {
        return this.d;
    }

    public final Button getCallToActionButton() {
        return this.h;
    }

    public final MediaAdView getMediaAdView() {
        return this.a;
    }

    public final NativeAdLayout getNativeAdLayout() {
        return this.i;
    }

    public final TextView getTitleTextView() {
        return this.g;
    }

    private final void setBottomPanelLayoutColorBackground(int v) {
        if(!this.n) {
            Drawable drawable0 = this.getResources().getDrawable(drawable.adfit_video_progress_background_none, null);
            this.j.setProgressDrawable(drawable0);
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            int v1 = j.a(context0, 45);
            this.f.setMinimumHeight(v1);
        }
        this.l.setAlpha(v);
        this.f.setBackground(this.l);
        this.n = true;
    }
}

