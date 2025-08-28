package com.kakao.adfit.ads.bizboard;

import U7.a;
import U7.l;
import U7.p;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import androidx.lifecycle.y;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.ads.R.styleable;
import com.kakao.adfit.ads.talk.TalkMediaAdView;
import com.kakao.adfit.ads.talk.TalkNativeAdBinder;
import com.kakao.adfit.ads.talk.TalkNativeAdLayout.Builder;
import com.kakao.adfit.ads.talk.TalkNativeAdLayout;
import com.kakao.adfit.d.h.b;
import com.kakao.adfit.d.h;
import com.kakao.adfit.n.g0;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.r;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@r
@Metadata(d1 = {"\u0000\u009C\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001:\u0003opqB\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u001D\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001D\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u000F2\u0006\u0010\u000B\u001A\u00020\u000F\u00A2\u0006\u0004\b\r\u0010\u0010J\u001F\u0010\u0013\u001A\u00020\f2\u0006\u0010\u0011\u001A\u00020\u00062\u0006\u0010\u0012\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u000EJ\u0015\u0010\u0016\u001A\u00020\f2\u0006\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001A\u00020\f\u00A2\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001A\u001A\u00020\f\u00A2\u0006\u0004\b\u001A\u0010\u0019J\u0017\u0010\u001D\u001A\u00020\f2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u001D\u0010\u001EJ!\u0010\u001D\u001A\u00020\f2\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u001F\u00A2\u0006\u0004\b\u001D\u0010!J\u0017\u0010#\u001A\u00020\f2\b\u0010\u001C\u001A\u0004\u0018\u00010\"\u00A2\u0006\u0004\b#\u0010$J!\u0010#\u001A\u00020\f2\u0012\u0010 \u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u001F\u00A2\u0006\u0004\b#\u0010!J\u0017\u0010&\u001A\u00020\f2\b\u0010\u001C\u001A\u0004\u0018\u00010%\u00A2\u0006\u0004\b&\u0010\'J)\u0010&\u001A\u00020\f2\u001A\u0010 \u001A\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\f0(\u00A2\u0006\u0004\b&\u0010)J\r\u0010*\u001A\u00020\f\u00A2\u0006\u0004\b*\u0010\u0019J\r\u0010+\u001A\u00020\f\u00A2\u0006\u0004\b+\u0010\u0019J\r\u0010,\u001A\u00020\f\u00A2\u0006\u0004\b,\u0010\u0019J!\u00100\u001A\u00020\f2\u0006\u0010-\u001A\u00020\u00062\b\u0010/\u001A\u0004\u0018\u00010.H\u0016\u00A2\u0006\u0004\b0\u00101J!\u00104\u001A\u00020\f2\b\u00102\u001A\u0004\u0018\u00010\u00142\b\u00103\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b4\u00105J\u000F\u00107\u001A\u0004\u0018\u000106\u00A2\u0006\u0004\b7\u00108J\u000F\u00109\u001A\u00020\fH\u0014\u00A2\u0006\u0004\b9\u0010\u0019J\u000F\u0010:\u001A\u00020\fH\u0014\u00A2\u0006\u0004\b:\u0010\u0019J\u001F\u0010>\u001A\u00020\f2\u0006\u0010<\u001A\u00020;2\u0006\u0010=\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b>\u0010?J\u0017\u0010@\u001A\u00020\f2\u0006\u0010=\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001A\u00020\f2\u0006\u0010C\u001A\u00020BH\u0016\u00A2\u0006\u0004\bD\u0010EJ7\u0010K\u001A\u00020\f2\u0006\u0010F\u001A\u00020B2\u0006\u0010G\u001A\u00020\u00062\u0006\u0010H\u001A\u00020\u00062\u0006\u0010I\u001A\u00020\u00062\u0006\u0010J\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\bK\u0010LR\u0014\u00102\u001A\u00020\u00148\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001A\u00020O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001A\u00020S8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Z\u001A\u00020W8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001A\u00020[8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010a\u001A\u00020;8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010d\u001A\u0004\u0018\u00010\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001A\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u000B\u0010eR$\u0010j\u001A\u00020\u000F2\u0006\u00103\u001A\u00020\u000F8F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\bg\u0010h\"\u0004\b\r\u0010iR$\u0010n\u001A\u00020\u00062\u0006\u00103\u001A\u00020\u00068F@FX\u0086\u000E\u00A2\u0006\f\u001A\u0004\bk\u0010l\"\u0004\bm\u0010A\u00A8\u0006r"}, d2 = {"Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "Lkotlin/L;", "setContentAspectRatio", "(II)V", "", "(FF)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "adUnitId", "setAdUnitId", "(Ljava/lang/String;)V", "loadAd", "()V", "blockAd", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdLoadListener;", "listener", "setOnAdLoadListener", "(Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdLoadListener;)V", "Lkotlin/Function1;", "block", "(LU7/l;)V", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdClickListener;", "setOnAdClickListener", "(Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdClickListener;)V", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdHideButtonClickListener;", "setOnAdHideButtonClickListener", "(Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdHideButtonClickListener;)V", "Lkotlin/Function2;", "(LU7/p;)V", "resume", "pause", "destroy", "key", "", "tag", "setTag", "(ILjava/lang/Object;)V", "name", "value", "putExtra", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "onWindowVisibilityChanged", "(I)V", "", "hasWindowFocus", "onWindowFocusChanged", "(Z)V", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "a", "Ljava/lang/String;", "Lcom/kakao/adfit/n/g0;", "b", "Lcom/kakao/adfit/n/g0;", "measureSpecCalculator", "Lcom/kakao/adfit/d/h$b;", "c", "Lcom/kakao/adfit/d/h$b;", "view", "Lcom/kakao/adfit/d/h;", "d", "Lcom/kakao/adfit/d/h;", "viewModel", "Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;", "e", "Lcom/kakao/adfit/ads/talk/TalkNativeAdLayout;", "nativeAdLayout", "f", "Landroid/view/View;", "hideButton", "g", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdLoadListener;", "onAdLoadListener", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdHideButtonClickListener;", "onAdHideButtonClickListener", "getContentAspectRatio", "()F", "(F)V", "contentAspectRatio", "getContentMaxHeight", "()I", "setContentMaxHeight", "contentMaxHeight", "OnAdClickListener", "OnAdHideButtonClickListener", "OnAdLoadListener", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class BizBoardAdView extends FrameLayout {
    @r
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdClickListener;", "", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;", "v", "Lkotlin/L;", "onAdClicked", "(Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface OnAdClickListener {
        void onAdClicked(BizBoardAdView arg1);
    }

    @r
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J!\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdHideButtonClickListener;", "", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;", "v", "", "feedbackUrl", "Lkotlin/L;", "onAdHideButtonClicked", "(Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;Ljava/lang/String;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface OnAdHideButtonClickListener {
        void onAdHideButtonClicked(BizBoardAdView arg1, String arg2);
    }

    @r
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/adfit/ads/bizboard/BizBoardAdView$OnAdLoadListener;", "", "Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;", "v", "Lkotlin/L;", "onAdLoaded", "(Lcom/kakao/adfit/ads/bizboard/BizBoardAdView;)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface OnAdLoadListener {
        void onAdLoaded(BizBoardAdView arg1);
    }

    private final String a;
    private final g0 b;
    private final b c;
    private h d;
    private final TalkNativeAdLayout e;
    private final View f;
    private OnAdLoadListener g;
    private OnAdHideButtonClickListener h;

    public BizBoardAdView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public BizBoardAdView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public BizBoardAdView(Context context0, AttributeSet attributeSet0, int v) {
        public static final class e implements b {
            final BizBoardAdView a;

            public e(BizBoardAdView bizBoardAdView0) {
                this.a = bizBoardAdView0;
                super();
            }

            @Override  // com.kakao.adfit.d.h$b
            public Context a() {
                return this.a.getContext();
            }

            @Override  // com.kakao.adfit.d.h$b
            public void a(TalkNativeAdBinder talkNativeAdBinder0, y y0) {
                A.checkNotNullParameter(talkNativeAdBinder0, "binder");
                A.checkNotNullParameter(y0, "lifecycle");
                talkNativeAdBinder0.bind(y0, BizBoardAdView.access$getNativeAdLayout$p(this.a));
                AlphaAnimation alphaAnimation0 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation0.setDuration(300L);
                alphaAnimation0.setInterpolator(new AccelerateInterpolator());
                BizBoardAdView.access$getNativeAdLayout$p(this.a).getMediaAdView().startAnimation(alphaAnimation0);
                if(BizBoardAdView.access$getOnAdHideButtonClickListener$p(this.a) != null) {
                    BizBoardAdView.access$getHideButton$p(this.a).setVisibility(0);
                    BizBoardAdView.access$getHideButton$p(this.a).startAnimation(alphaAnimation0);
                }
                OnAdLoadListener bizBoardAdView$OnAdLoadListener0 = BizBoardAdView.access$getOnAdLoadListener$p(this.a);
                if(bizBoardAdView$OnAdLoadListener0 != null) {
                    bizBoardAdView$OnAdLoadListener0.onAdLoaded(this.a);
                }
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        String s = "BizBoardAdView@" + this.hashCode();
        this.a = s;
        g0 g00 = new g0(this, 3.988372f, 0, j.a(context0, 82), 4, null);
        this.b = g00;
        e bizBoardAdView$e0 = new e(this);
        this.c = bizBoardAdView$e0;
        this.d = new h(s, bizBoardAdView$e0);
        int v1 = Color.rgb(0xF3, 0xF3, 0xF3);
        float f = j.a(context0, 2.0f);
        Drawable drawable0 = this.getBackground();
        if(drawable0 == null) {
            drawable0 = new GradientDrawable();
            ((GradientDrawable)drawable0).setColor(v1);
            ((GradientDrawable)drawable0).setCornerRadius(f);
        }
        TalkMediaAdView talkMediaAdView0 = new TalkMediaAdView(context0, attributeSet0, v);
        this.addView(talkMediaAdView0, new FrameLayout.LayoutParams(-1, -2, 17));
        this.e = new Builder(this).setMediaAdView(talkMediaAdView0).build();
        ImageView imageView0 = new ImageView(context0, attributeSet0, v);
        imageView0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView0.setBackgroundColor(0);
        imageView0.setImageResource(drawable.adfit_bizboard_hide_icon);
        imageView0.setContentDescription(this.getContext().getString(string.adfit_talk_bizboard_ad_hide_description));
        this.f = imageView0;
        int v2 = j.a(context0, 3);
        int v3 = v2 * 2 + j.a(context0, 14);
        imageView0.setPadding(v2, v2, v2, v2);
        this.addView(imageView0, new FrameLayout.LayoutParams(v3, v3, 53));
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.BizBoardAdView, v, 0);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…BoardAdView, defStyle, 0)");
            if(drawable0 instanceof GradientDrawable) {
                if(typedArray0.hasValue(styleable.BizBoardAdView_background_color)) {
                    ((GradientDrawable)drawable0).setColor(typedArray0.getColor(styleable.BizBoardAdView_background_color, v1));
                }
                if(typedArray0.hasValue(styleable.BizBoardAdView_background_cornerRadius)) {
                    ((GradientDrawable)drawable0).setCornerRadius(typedArray0.getDimension(styleable.BizBoardAdView_background_cornerRadius, f));
                }
            }
            if(typedArray0.hasValue(styleable.BizBoardAdView_layout_contentAspectRatio)) {
                String s1 = typedArray0.getString(styleable.BizBoardAdView_layout_contentAspectRatio);
                if(s1 != null) {
                    List list0 = T.split$default(s1, new char[]{':'}, false, 0, 6, null);
                    if(list0.size() == 2) {
                        try {
                            g00.a(Float.parseFloat(((String)list0.get(0))), Float.parseFloat(((String)list0.get(1))));
                        }
                        catch(NumberFormatException unused_ex) {
                        }
                    }
                }
            }
            if(typedArray0.hasValue(styleable.BizBoardAdView_layout_contentMaxHeight)) {
                int v4 = typedArray0.getDimensionPixelOffset(styleable.BizBoardAdView_layout_contentMaxHeight, this.b.c());
                this.b.a(v4);
            }
            typedArray0.recycle();
        }
        this.setBackground(drawable0);
        if(this.isInEditMode()) {
            talkMediaAdView0.setMediaSize(0x405, 0x102);
            talkMediaAdView0.getMainImageView().setImageResource(drawable.adfit_talk_bizboard_default_image);
            return;
        }
        ((ImageView)this.f).setVisibility(8);
    }

    public BizBoardAdView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private static final void a(OnAdHideButtonClickListener bizBoardAdView$OnAdHideButtonClickListener0, BizBoardAdView bizBoardAdView0, View view0) {
        A.checkNotNullParameter(bizBoardAdView0, "this$0");
        bizBoardAdView$OnAdHideButtonClickListener0.onAdHideButtonClicked(bizBoardAdView0, bizBoardAdView0.d.g());
    }

    public static final View access$getHideButton$p(BizBoardAdView bizBoardAdView0) {
        return bizBoardAdView0.f;
    }

    public static final TalkNativeAdLayout access$getNativeAdLayout$p(BizBoardAdView bizBoardAdView0) {
        return bizBoardAdView0.e;
    }

    public static final OnAdHideButtonClickListener access$getOnAdHideButtonClickListener$p(BizBoardAdView bizBoardAdView0) {
        return bizBoardAdView0.h;
    }

    public static final OnAdLoadListener access$getOnAdLoadListener$p(BizBoardAdView bizBoardAdView0) {
        return bizBoardAdView0.g;
    }

    public final void blockAd() {
        this.d.a();
    }

    public final void destroy() {
        this.d.b();
    }

    public final float getContentAspectRatio() {
        return this.b.a();
    }

    public final int getContentMaxHeight() {
        return this.b.c();
    }

    public final Bundle getExtras() {
        return this.d.f();
    }

    public final void loadAd() {
        this.d.o();
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = true;
        this.d.a(true);
        this.d.b(this.getVisibility() == 0);
        h h0 = this.d;
        if(this.getWindowVisibility() != 0) {
            z = false;
        }
        h0.d(z);
        this.d.c(this.hasWindowFocus());
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.a(false);
    }

    @Override  // android.widget.FrameLayout
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        this.d.a(this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        this.b.a(v, v1);
        super.onMeasure(this.b.e(), this.b.b());
    }

    @Override  // android.view.View
    public void onVisibilityChanged(View view0, int v) {
        A.checkNotNullParameter(view0, "changedView");
        super.onVisibilityChanged(view0, v);
        h h0 = this.d;
        if(h0 != null) {
            h0.b(v == 0);
        }
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.d.c(z);
    }

    @Override  // android.view.View
    public void onWindowVisibilityChanged(int v) {
        super.onWindowVisibilityChanged(v);
        this.d.d(v == 0);
    }

    public final void pause() {
        this.d.t();
    }

    public final void putExtra(String s, String s1) {
        this.d.a(s, s1);
    }

    public final void resume() {
        this.d.v();
    }

    public final void setAdUnitId(String s) {
        A.checkNotNullParameter(s, "adUnitId");
        this.d.a(s);
    }

    public final void setContentAspectRatio(float f) {
        this.b.a(f);
    }

    public final void setContentAspectRatio(float f, float f1) {
        this.b.a(f, f1);
    }

    public final void setContentAspectRatio(int v, int v1) {
        this.b.b(v, v1);
    }

    public final void setContentMaxHeight(int v) {
        this.b.a(v);
    }

    public final void setOnAdClickListener(l l0) {
        static final class com.kakao.adfit.ads.bizboard.BizBoardAdView.b extends Lambda implements a {
            final l a;
            final BizBoardAdView b;

            public com.kakao.adfit.ads.bizboard.BizBoardAdView.b(l l0, BizBoardAdView bizBoardAdView0) {
                this.a = l0;
                this.b = bizBoardAdView0;
                super(0);
            }

            public final void a() {
                this.a.invoke(this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(l0, "block");
        this.d.a(new com.kakao.adfit.ads.bizboard.BizBoardAdView.b(l0, this));
    }

    public final void setOnAdClickListener(OnAdClickListener bizBoardAdView$OnAdClickListener0) {
        static final class com.kakao.adfit.ads.bizboard.BizBoardAdView.a extends Lambda implements a {
            final OnAdClickListener a;
            final BizBoardAdView b;

            public com.kakao.adfit.ads.bizboard.BizBoardAdView.a(OnAdClickListener bizBoardAdView$OnAdClickListener0, BizBoardAdView bizBoardAdView0) {
                this.a = bizBoardAdView$OnAdClickListener0;
                this.b = bizBoardAdView0;
                super(0);
            }

            public final void a() {
                this.a.onAdClicked(this.b);
            }

            @Override  // U7.a
            public Object invoke() {
                this.a();
                return L.INSTANCE;
            }
        }

        if(bizBoardAdView$OnAdClickListener0 == null) {
            this.d.a(null);
            return;
        }
        this.d.a(new com.kakao.adfit.ads.bizboard.BizBoardAdView.a(bizBoardAdView$OnAdClickListener0, this));
    }

    public final void setOnAdHideButtonClickListener(p p0) {
        public static final class c implements OnAdHideButtonClickListener {
            final p a;

            public c(p p0) {
                this.a = p0;
                super();
            }

            @Override  // com.kakao.adfit.ads.bizboard.BizBoardAdView$OnAdHideButtonClickListener
            public void onAdHideButtonClicked(BizBoardAdView bizBoardAdView0, String s) {
                A.checkNotNullParameter(bizBoardAdView0, "v");
                this.a.invoke(bizBoardAdView0, s);
            }
        }

        A.checkNotNullParameter(p0, "block");
        this.setOnAdHideButtonClickListener(new c(p0));
    }

    public final void setOnAdHideButtonClickListener(OnAdHideButtonClickListener bizBoardAdView$OnAdHideButtonClickListener0) {
        this.h = bizBoardAdView$OnAdHideButtonClickListener0;
        if(bizBoardAdView$OnAdHideButtonClickListener0 != null) {
            A9.a a0 = new A9.a(15, bizBoardAdView$OnAdHideButtonClickListener0, this);
            this.f.setOnClickListener(a0);
            if(this.d.k()) {
                this.f.setVisibility(0);
            }
            return;
        }
        this.f.setOnClickListener(null);
        this.f.setVisibility(8);
    }

    public final void setOnAdLoadListener(l l0) {
        public static final class d implements OnAdLoadListener {
            final l a;

            public d(l l0) {
                this.a = l0;
                super();
            }

            @Override  // com.kakao.adfit.ads.bizboard.BizBoardAdView$OnAdLoadListener
            public void onAdLoaded(BizBoardAdView bizBoardAdView0) {
                A.checkNotNullParameter(bizBoardAdView0, "v");
                this.a.invoke(bizBoardAdView0);
            }
        }

        A.checkNotNullParameter(l0, "block");
        this.setOnAdLoadListener(new d(l0));
    }

    public final void setOnAdLoadListener(OnAdLoadListener bizBoardAdView$OnAdLoadListener0) {
        this.g = bizBoardAdView$OnAdLoadListener0;
    }

    @Override  // android.view.View
    public void setTag(int v, Object object0) {
        super.setTag(v, object0);
        this.d.a(v, object0);
    }
}

