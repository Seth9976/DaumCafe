package com.kakao.adfit.ads.talk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet.Builder;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View.MeasureSpec;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import com.kakao.adfit.ads.R.raw;
import com.kakao.adfit.ads.R.styleable;
import com.kakao.adfit.ads.media.widget.ImageMediaView;
import com.kakao.adfit.d.u0;
import com.kakao.adfit.e.b;
import com.kakao.adfit.e.c;
import com.kakao.adfit.n.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@r
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u001D\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001D\u0010\u000F\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\u0004\b\u000F\u0010\u000EJ\u001D\u0010\u0010\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0010\u0010\u000EJ\u0017\u0010\u0013\u001A\u00020\f2\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u001B\u0010\u0018\u001A\u00020\f2\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00160\u0015\u00A2\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001A\u001A\u00020\f\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001C\u001A\u00020\fH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001BJ\u001F\u0010\u001F\u001A\u00020\f2\u0006\u0010\u001D\u001A\u00020\u00062\u0006\u0010\u001E\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b\u001F\u0010\u000EJ\u0017\u0010\"\u001A\u00020\f2\u0006\u0010!\u001A\u00020 H\u0016\u00A2\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001A\u00020\f2\b\u0010%\u001A\u0004\u0018\u00010$H\u0016\u00A2\u0006\u0004\b&\u0010\'J-\u0010+\u001A\u00020\f2\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010(\u001A\u00020\u00062\u0006\u0010*\u001A\u00020)H\u0002\u00A2\u0006\u0004\b+\u0010,J%\u0010+\u001A\u00020\f2\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010(\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b+\u0010-J\u0017\u0010+\u001A\u00020\f2\u0006\u0010*\u001A\u00020)H\u0002\u00A2\u0006\u0004\b+\u0010.J\u0013\u0010+\u001A\u00020\u0006*\u00020/H\u0002\u00A2\u0006\u0004\b+\u00100J\u0013\u00101\u001A\u00020\u0006*\u00020/H\u0002\u00A2\u0006\u0004\b1\u00100R*\u00108\u001A\u00020\u00062\u0006\u00102\u001A\u00020\u00068\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b+\u00103\u001A\u0004\b4\u00105\"\u0004\b6\u00107R*\u0010;\u001A\u00020\u00062\u0006\u00102\u001A\u00020\u00068\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b1\u00103\u001A\u0004\b9\u00105\"\u0004\b:\u00107R\u0017\u0010A\u001A\u00020<8\u0006\u00A2\u0006\f\n\u0004\b=\u0010>\u001A\u0004\b?\u0010@R$\u0010H\u001A\u00020B2\u0006\u0010C\u001A\u00020B8\u0006@BX\u0087\u000E\u00A2\u0006\f\n\u0004\bD\u0010E\u001A\u0004\bF\u0010GR$\u0010K\u001A\u00020B2\u0006\u0010C\u001A\u00020B8\u0006@BX\u0087\u000E\u00A2\u0006\f\n\u0004\bI\u0010E\u001A\u0004\bJ\u0010GR\u0017\u0010Q\u001A\u00020L8\u0006\u00A2\u0006\f\n\u0004\bM\u0010N\u001A\u0004\bO\u0010PR\u0017\u0010W\u001A\u00020R8\u0006\u00A2\u0006\f\n\u0004\bS\u0010T\u001A\u0004\bU\u0010VR\u001A\u0010\\\u001A\u00020X8\u0006X\u0087\u0004\u00A2\u0006\f\n\u0004\b\u000B\u0010Y\u001A\u0004\bZ\u0010[R\u0016\u0010^\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b]\u00103R\u0016\u0010`\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b_\u00103R\u0016\u0010b\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\ba\u00103R\u0016\u0010c\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b%\u00103R\u0016\u0010e\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bd\u00103R\u0016\u0010g\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bf\u00103R\u0018\u0010j\u001A\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001A\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bl\u0010m\u00A8\u0006o"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkMediaAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "Lkotlin/L;", "setMediaSize", "(II)V", "setMediaMaxSize", "setObjectImageSize", "Landroid/graphics/Rect;", "position", "setAdInfoPosition", "(Landroid/graphics/Rect;)V", "", "Lcom/kakao/adfit/d/u0;", "objectImages", "startMotionBizBoardAnimation", "(Ljava/util/List;)V", "startHintAnimationLoop", "()V", "clearAnimation", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "longClickable", "setLongClickable", "(Z)V", "Landroid/view/View$OnLongClickListener;", "l", "setOnLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "index", "", "delay", "a", "(Ljava/util/List;IJ)V", "(Ljava/util/List;I)V", "(J)V", "", "(F)I", "b", "value", "I", "getMediaMaxWidth", "()I", "setMediaMaxWidth", "(I)V", "mediaMaxWidth", "getMediaMaxHeight", "setMediaMaxHeight", "mediaMaxHeight", "Lcom/kakao/adfit/e/b;", "c", "Lcom/kakao/adfit/e/b;", "getFakeBackgroundView", "()Lcom/kakao/adfit/e/b;", "fakeBackgroundView", "Landroid/widget/ImageView;", "<set-?>", "d", "Landroid/widget/ImageView;", "getObjectImageView", "()Landroid/widget/ImageView;", "objectImageView", "e", "getNextObjectImageView", "nextObjectImageView", "Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "f", "Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "getMainImageView", "()Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "mainImageView", "Landroid/view/View;", "g", "Landroid/view/View;", "getAdInfoPositionView", "()Landroid/view/View;", "adInfoPositionView", "Lcom/kakao/adfit/e/c;", "Lcom/kakao/adfit/e/c;", "getHintView", "()Lcom/kakao/adfit/e/c;", "hintView", "i", "mediaWidth", "j", "mediaHeight", "k", "objectImageWidth", "objectImageHeight", "m", "nextObjectImageWidth", "n", "nextObjectImageHeight", "o", "Landroid/graphics/Rect;", "adInfoPosition", "Landroid/animation/Animator;", "p", "Landroid/animation/Animator;", "currentAnimation", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class TalkMediaAdView extends FrameLayout {
    private int a;
    private int b;
    private final b c;
    private ImageView d;
    private ImageView e;
    private final ImageMediaView f;
    private final View g;
    private final c h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private Rect o;
    private Animator p;

    public TalkMediaAdView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public TalkMediaAdView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public TalkMediaAdView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.a = -1;
        this.b = -1;
        b b0 = new b(context0, attributeSet0, v);
        b0.setVisibility(8);
        b0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.addView(b0, new FrameLayout.LayoutParams(-1, -1));
        this.c = b0;
        ImageView imageView0 = new ImageView(context0, attributeSet0, v);
        imageView0.setVisibility(8);
        ImageView.ScaleType imageView$ScaleType0 = ImageView.ScaleType.FIT_CENTER;
        imageView0.setScaleType(imageView$ScaleType0);
        imageView0.setLayoutParams(new FrameLayout.LayoutParams(0, 0, 21));
        this.addView(imageView0);
        this.d = imageView0;
        ImageView imageView1 = new ImageView(context0, attributeSet0, v);
        imageView1.setVisibility(8);
        imageView1.setScaleType(imageView$ScaleType0);
        imageView1.setLayoutParams(new FrameLayout.LayoutParams(0, 0, 21));
        this.addView(imageView1);
        this.e = imageView1;
        ImageMediaView imageMediaView0 = new ImageMediaView(context0, attributeSet0, v);
        imageMediaView0.setScaleType(imageView$ScaleType0);
        imageMediaView0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.addView(imageMediaView0);
        this.f = imageMediaView0;
        View view0 = new View(context0, attributeSet0, v);
        view0.setVisibility(8);
        view0.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        this.addView(view0);
        this.g = view0;
        c c0 = new c(context0, attributeSet0, v);
        c0.setVisibility(8);
        c0.setLayoutParams(new FrameLayout.LayoutParams(0, 0, 85));
        this.addView(c0);
        this.h = c0;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.TalkMediaAdView);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…tyleable.TalkMediaAdView)");
            this.setMediaMaxWidth(typedArray0.getDimensionPixelOffset(styleable.TalkMediaAdView_adfit_mediaMaxWidth, this.a));
            this.setMediaMaxHeight(typedArray0.getDimensionPixelOffset(styleable.TalkMediaAdView_adfit_mediaMaxHeight, this.b));
            typedArray0.recycle();
        }
    }

    public TalkMediaAdView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final int a(float f) {
        return (int)(((float)Math.ceil(f)));
    }

    private final void a(long v) {
        public static final class a extends AnimatorListenerAdapter {
            final TalkMediaAdView a;

            public a(TalkMediaAdView talkMediaAdView0) {
                this.a = talkMediaAdView0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(TalkMediaAdView.access$getCurrentAnimation$p(this.a), animator0)) {
                    return;
                }
                TalkMediaAdView.access$setCurrentAnimation$p(this.a, null);
                if(this.a.getHintView().getVisibility() == 0) {
                    this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_3 : raw.adfit_motion_bizboard_hint_image_animated_icon_3));
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(TalkMediaAdView.access$getCurrentAnimation$p(this.a), animator0)) {
                    return;
                }
                this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_3 : raw.adfit_motion_bizboard_hint_image_animated_icon_3));
                c.a(this.a.getHintView(), 0, 1, null);
                TalkMediaAdView.access$startHintAnimationLoop(this.a, 2770L);
            }
        }

        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(v);
        valueAnimator0.addListener(new a(this));
        valueAnimator0.start();
        this.p = valueAnimator0;
    }

    private final void a(List list0, int v) {
        public static final class d extends AnimatorListenerAdapter {
            final TalkMediaAdView a;
            final boolean b;
            final List c;
            final int d;

            public d(TalkMediaAdView talkMediaAdView0, boolean z, List list0, int v) {
                this.a = talkMediaAdView0;
                this.b = z;
                this.c = list0;
                this.d = v;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(TalkMediaAdView.access$getCurrentAnimation$p(this.a), animator0)) {
                    return;
                }
                TalkMediaAdView.access$setCurrentAnimation$p(this.a, null);
                u0 u00 = (u0)s0.first(this.c);
                TalkMediaAdView.access$setObjectImageWidth$p(this.a, u00.c());
                TalkMediaAdView.access$setObjectImageHeight$p(this.a, u00.a());
                this.a.getObjectImageView().setTranslationX(0.0f);
                this.a.getObjectImageView().setAlpha(1.0f);
                this.a.getObjectImageView().setImageDrawable(u00.b());
                TalkMediaAdView.access$setNextObjectImageWidth$p(this.a, -1);
                TalkMediaAdView.access$setNextObjectImageHeight$p(this.a, -1);
                this.a.getNextObjectImageView().setVisibility(8);
                this.a.getNextObjectImageView().setTranslationX(0.0f);
                this.a.getNextObjectImageView().setImageDrawable(null);
                if(this.a.getHintView().getVisibility() == 0) {
                    this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_3 : raw.adfit_motion_bizboard_hint_image_animated_icon_3));
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(TalkMediaAdView.access$getCurrentAnimation$p(this.a), animator0)) {
                    return;
                }
                ImageView imageView0 = this.a.getObjectImageView();
                this.a.removeView(imageView0);
                TalkMediaAdView.access$setObjectImageWidth$p(this.a, TalkMediaAdView.access$getNextObjectImageWidth$p(this.a));
                TalkMediaAdView.access$setObjectImageHeight$p(this.a, TalkMediaAdView.access$getNextObjectImageHeight$p(this.a));
                TalkMediaAdView.access$setObjectImageView$p(this.a, this.a.getNextObjectImageView());
                if(!this.b) {
                    int v = this.d + 1;
                    u0 u00 = (u0)s0.getOrNull(this.c, v);
                    if(u00 == null) {
                        u00 = (u0)s0.first(this.c);
                    }
                    TalkMediaAdView.access$setNextObjectImageWidth$p(this.a, u00.c());
                    TalkMediaAdView.access$setNextObjectImageHeight$p(this.a, u00.a());
                    imageView0.setVisibility(4);
                    imageView0.setImageDrawable(u00.b());
                    TalkMediaAdView.access$setNextObjectImageView$p(this.a, imageView0);
                    int v1 = this.a.indexOfChild(this.a.getObjectImageView());
                    this.a.addView(imageView0, v1 + 1);
                    TalkMediaAdView.access$startMotionBizBoardAnimation(this.a, this.c, v, 1660L);
                    return;
                }
                TalkMediaAdView.access$setNextObjectImageWidth$p(this.a, -1);
                TalkMediaAdView.access$setNextObjectImageHeight$p(this.a, -1);
                imageView0.setVisibility(4);
                imageView0.setImageDrawable(null);
                TalkMediaAdView.access$setNextObjectImageView$p(this.a, imageView0);
                int v2 = this.a.indexOfChild(this.a.getObjectImageView());
                this.a.addView(imageView0, v2 + 1);
                if(this.a.getHintView().getVisibility() == 0) {
                    this.a.startHintAnimationLoop();
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                this.a.getNextObjectImageView().setAlpha(0.0f);
                this.a.getNextObjectImageView().setVisibility(0);
                if(this.a.getHintView().getVisibility() == 0) {
                    if(!this.b) {
                        c.a(this.a.getHintView(), 0, 1, null);
                        return;
                    }
                    this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_2 : raw.adfit_motion_bizboard_hint_image_animated_icon_2));
                    c.a(this.a.getHintView(), 0, 1, null);
                }
            }
        }

        boolean z = list0.size() <= v;
        Property property0 = View.ALPHA;
        PropertyValuesHolder propertyValuesHolder0 = PropertyValuesHolder.ofFloat(property0, new float[]{1.0f, 0.0f});
        PropertyValuesHolder propertyValuesHolder1 = PropertyValuesHolder.ofFloat(property0, new float[]{0.0f, 1.0f});
        float f = ((float)this.d.getMeasuredWidth()) / 6.0f;
        Property property1 = View.TRANSLATION_X;
        PropertyValuesHolder propertyValuesHolder2 = PropertyValuesHolder.ofFloat(property1, new float[]{0.0f, -f});
        float f1 = ((float)this.e.getMeasuredWidth()) / 4.0f;
        Float float0 = f1 > 0.0f ? f1 : null;
        if(float0 != null) {
            f = (float)float0;
        }
        PropertyValuesHolder propertyValuesHolder3 = PropertyValuesHolder.ofFloat(property1, new float[]{f, 0.0f});
        AnimatorSet animatorSet0 = new AnimatorSet();
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofPropertyValuesHolder(this.d, new PropertyValuesHolder[]{propertyValuesHolder0, propertyValuesHolder2}).setDuration((z ? 700L : 500L));
        objectAnimator0.setInterpolator(new AccelerateInterpolator());
        AnimatorSet.Builder animatorSet$Builder0 = animatorSet0.play(objectAnimator0);
        ObjectAnimator objectAnimator1 = ObjectAnimator.ofPropertyValuesHolder(this.e, new PropertyValuesHolder[]{propertyValuesHolder1, propertyValuesHolder3}).setDuration(660L);
        objectAnimator1.setInterpolator(new DecelerateInterpolator());
        animatorSet$Builder0.before(objectAnimator1);
        animatorSet0.addListener(new d(this, z, list0, v));
        animatorSet0.start();
        this.p = animatorSet0;
    }

    private final void a(List list0, int v, long v1) {
        public static final class com.kakao.adfit.ads.talk.TalkMediaAdView.c extends AnimatorListenerAdapter {
            final TalkMediaAdView a;
            final List b;
            final int c;

            public com.kakao.adfit.ads.talk.TalkMediaAdView.c(TalkMediaAdView talkMediaAdView0, List list0, int v) {
                this.a = talkMediaAdView0;
                this.b = list0;
                this.c = v;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(TalkMediaAdView.access$getCurrentAnimation$p(this.a), animator0)) {
                    return;
                }
                TalkMediaAdView.access$setCurrentAnimation$p(this.a, null);
                u0 u00 = (u0)s0.first(this.b);
                TalkMediaAdView.access$setObjectImageWidth$p(this.a, u00.c());
                TalkMediaAdView.access$setObjectImageHeight$p(this.a, u00.a());
                this.a.getObjectImageView().setImageDrawable(u00.b());
                TalkMediaAdView.access$setNextObjectImageWidth$p(this.a, -1);
                TalkMediaAdView.access$setNextObjectImageHeight$p(this.a, -1);
                this.a.getNextObjectImageView().setVisibility(8);
                this.a.getNextObjectImageView().setImageDrawable(null);
                if(this.a.getHintView().getVisibility() == 0) {
                    this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_3 : raw.adfit_motion_bizboard_hint_image_animated_icon_3));
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(TalkMediaAdView.access$getCurrentAnimation$p(this.a), animator0)) {
                    return;
                }
                TalkMediaAdView.access$startMotionBizBoardAnimation(this.a, this.b, this.c);
            }
        }

        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(v1);
        valueAnimator0.addListener(new com.kakao.adfit.ads.talk.TalkMediaAdView.c(this, list0, v));
        valueAnimator0.start();
        this.p = valueAnimator0;
    }

    public static final int access$getNextObjectImageHeight$p(TalkMediaAdView talkMediaAdView0) {
        return talkMediaAdView0.n;
    }

    public static final int access$getNextObjectImageWidth$p(TalkMediaAdView talkMediaAdView0) {
        return talkMediaAdView0.m;
    }

    public static final void access$setNextObjectImageView$p(TalkMediaAdView talkMediaAdView0, ImageView imageView0) {
        talkMediaAdView0.e = imageView0;
    }

    public static final void access$setObjectImageHeight$p(TalkMediaAdView talkMediaAdView0, int v) {
        talkMediaAdView0.l = v;
    }

    public static final void access$setObjectImageView$p(TalkMediaAdView talkMediaAdView0, ImageView imageView0) {
        talkMediaAdView0.d = imageView0;
    }

    public static final void access$setObjectImageWidth$p(TalkMediaAdView talkMediaAdView0, int v) {
        talkMediaAdView0.k = v;
    }

    public static final void access$startHintAnimationLoop(TalkMediaAdView talkMediaAdView0, long v) {
        talkMediaAdView0.a(v);
    }

    public static final void access$startMotionBizBoardAnimation(TalkMediaAdView talkMediaAdView0, List list0, int v) {
        talkMediaAdView0.a(list0, v);
    }

    private final int b(float f) {
        return (int)(((float)Math.floor(f)));
    }

    @Override  // android.view.View
    public void clearAnimation() {
        Animator animator0 = this.p;
        if(animator0 != null) {
            animator0.cancel();
        }
        this.p = null;
        this.h.b();
        super.clearAnimation();
    }

    public final View getAdInfoPositionView() {
        return this.g;
    }

    public final b getFakeBackgroundView() {
        return this.c;
    }

    public final c getHintView() {
        return this.h;
    }

    public final ImageMediaView getMainImageView() {
        return this.f;
    }

    public final int getMediaMaxHeight() {
        return this.b;
    }

    public final int getMediaMaxWidth() {
        return this.a;
    }

    public final ImageView getNextObjectImageView() {
        return this.e;
    }

    public final ImageView getObjectImageView() {
        return this.d;
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        int v21;
        int v18;
        int v3;
        int v2;
        if(this.a >= 0) {
            switch(View.MeasureSpec.getMode(v)) {
                case 0x80000000: {
                    v2 = View.MeasureSpec.makeMeasureSpec(Math.min(this.a, View.MeasureSpec.getSize(v)), 0x80000000);
                    break;
                }
                case 0: {
                    v2 = View.MeasureSpec.makeMeasureSpec(this.a, 0x80000000);
                    break;
                }
                default: {
                    v2 = v;
                }
            }
        }
        else {
            v2 = v;
        }
        if(this.b >= 0) {
            switch(View.MeasureSpec.getMode(v1)) {
                case 0x80000000: {
                    v3 = View.MeasureSpec.makeMeasureSpec(Math.min(this.b, View.MeasureSpec.getSize(v1)), 0x80000000);
                    break;
                }
                case 0: {
                    v3 = View.MeasureSpec.makeMeasureSpec(this.b, 0x80000000);
                    break;
                }
                default: {
                    v3 = v1;
                }
            }
        }
        else {
            v3 = v1;
        }
        super.onMeasure(v2, v3);
        int v4 = this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight();
        int v5 = this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom();
        if(v4 > 0 && v5 > 0) {
            int v6 = this.f.getMeasuredWidth();
            int v7 = this.f.getMeasuredHeight();
            if(this.f.getVisibility() != 8 && v6 > 0 && v7 > 0) {
                int v8 = this.i;
                int v9 = this.j;
                int v10 = v6 - this.f.getPaddingLeft() - this.f.getPaddingRight();
                int v11 = v7 - this.f.getPaddingTop() - this.f.getPaddingBottom();
                if(v8 <= 0 || v9 <= 0 || v10 <= 0 || v11 <= 0) {
                    v21 = v6;
                    v18 = v7;
                }
                else {
                    float f = ((float)v10) / ((float)v8);
                    float f1 = ((float)v11) / ((float)v9);
                    if(this.d.getVisibility() == 8 || this.k <= 0 || this.l <= 0) {
                        v21 = v6;
                        v18 = v7;
                    }
                    else {
                        int v12 = (v4 - v6) / 2;
                        int v13 = Math.max(v12, 0) + this.b(48.0f * f);
                        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.d.getLayoutParams();
                        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).setMargins(0, 0, v13, 0);
                        int v14 = Math.min(this.a(((float)this.k) * f), v4);
                        int v15 = Math.min(this.a(((float)this.l) * f1), v5);
                        int v16 = View.MeasureSpec.makeMeasureSpec(v14, 0x40000000);
                        int v17 = View.MeasureSpec.makeMeasureSpec(v15, 0x40000000);
                        this.d.measure(v16, v17);
                        v18 = v7;
                        if(this.e.getVisibility() == 8) {
                            v21 = v6;
                        }
                        else {
                            int v19 = this.m;
                            if(v19 > 0) {
                                int v20 = this.n;
                                if(v20 > 0) {
                                    v21 = v6;
                                    if(v19 != this.k || v20 != this.l) {
                                        ViewGroup.LayoutParams viewGroup$LayoutParams2 = this.e.getLayoutParams();
                                        A.checkNotNull(viewGroup$LayoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                        ((FrameLayout.LayoutParams)viewGroup$LayoutParams2).setMargins(0, 0, Math.max(v12, 0) + this.b(48.0f * f), 0);
                                        int v22 = View.MeasureSpec.makeMeasureSpec(Math.min(this.a(((float)v14) * f), v4), 0x40000000);
                                        int v23 = View.MeasureSpec.makeMeasureSpec(Math.min(this.a(((float)v15) * f1), v5), 0x40000000);
                                        this.e.measure(v22, v23);
                                    }
                                    else {
                                        ViewGroup.LayoutParams viewGroup$LayoutParams1 = this.e.getLayoutParams();
                                        A.checkNotNull(viewGroup$LayoutParams1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                        ((FrameLayout.LayoutParams)viewGroup$LayoutParams1).setMargins(0, 0, v13, 0);
                                        this.e.measure(v16, v17);
                                    }
                                }
                                else {
                                    v21 = v6;
                                }
                            }
                            else {
                                v21 = v6;
                            }
                        }
                    }
                    Rect rect0 = this.o;
                    View view0 = this.g;
                    if(rect0 != null && view0.getVisibility() != 8) {
                        int v24 = this.b(((float)rect0.left) * f);
                        int v25 = this.b(((float)rect0.top) * f1);
                        int v26 = Math.min(this.a(((float)rect0.right) * f), v4);
                        int v27 = Math.min(this.a(((float)rect0.bottom) * f1), v5);
                        ViewGroup.LayoutParams viewGroup$LayoutParams3 = view0.getLayoutParams();
                        A.checkNotNull(viewGroup$LayoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        ((FrameLayout.LayoutParams)viewGroup$LayoutParams3).setMargins(Math.max((v4 - v21) / 2, 0) + v24, Math.max((v5 - v18) / 2, 0) + v25, 0, 0);
                        view0.measure(View.MeasureSpec.makeMeasureSpec(v26 - v24, 0x40000000), View.MeasureSpec.makeMeasureSpec(v27 - v25, 0x40000000));
                    }
                }
                if(this.h.getVisibility() != 8) {
                    ViewGroup.LayoutParams viewGroup$LayoutParams4 = this.h.getLayoutParams();
                    A.checkNotNull(viewGroup$LayoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    ((FrameLayout.LayoutParams)viewGroup$LayoutParams4).setMargins(0, 0, Math.max((v4 - v21) / 2, 0), Math.max((v5 - v18) / 2, 0));
                    int v28 = View.MeasureSpec.makeMeasureSpec(W7.d.roundToInt(((float)v5) * 116.0f / 71.0f), 0x40000000);
                    int v29 = View.MeasureSpec.makeMeasureSpec(v18, 0x40000000);
                    this.h.measure(v28, v29);
                }
            }
        }
    }

    public final void setAdInfoPosition(Rect rect0) {
        if(A.areEqual(this.o, rect0)) {
            return;
        }
        this.o = rect0;
        if(rect0 == null) {
            this.g.setVisibility(8);
            return;
        }
        this.g.setVisibility(0);
        this.requestLayout();
    }

    @Override  // android.view.View
    public void setLongClickable(boolean z) {
        super.setLongClickable(z);
        this.h.setLongClickable(z);
    }

    public final void setMediaMaxHeight(int v) {
        if(this.b != v) {
            this.b = v;
            this.requestLayout();
        }
    }

    public final void setMediaMaxSize(int v, int v1) {
        this.setMediaMaxWidth(v);
        this.setMediaMaxHeight(v1);
    }

    public final void setMediaMaxWidth(int v) {
        if(this.a != v) {
            this.a = v;
            this.requestLayout();
        }
    }

    public final void setMediaSize(int v, int v1) {
        this.i = v;
        this.j = v1;
        this.f.a(v, v1);
    }

    public final void setObjectImageSize(int v, int v1) {
        this.k = v;
        this.l = v1;
    }

    @Override  // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        super.setOnLongClickListener(view$OnLongClickListener0);
        this.h.setOnLongClickListener(view$OnLongClickListener0);
    }

    public final void startHintAnimationLoop() {
        if(this.h.getVisibility() == 0) {
            this.a(1660L);
        }
    }

    public final void startMotionBizBoardAnimation(List list0) {
        public static final class com.kakao.adfit.ads.talk.TalkMediaAdView.b extends AnimatorListenerAdapter {
            final TalkMediaAdView a;
            final List b;

            public com.kakao.adfit.ads.talk.TalkMediaAdView.b(TalkMediaAdView talkMediaAdView0, List list0) {
                this.a = talkMediaAdView0;
                this.b = list0;
                super();
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(this.a.p, animator0)) {
                    return;
                }
                this.a.p = null;
                this.a.getMainImageView().setAlpha(1.0f);
                this.a.getObjectImageView().setAlpha(1.0f);
                this.a.getObjectImageView().setTranslationX(0.0f);
                if(this.a.getHintView().getVisibility() == 0) {
                    this.a.getHintView().setAlpha(1.0f);
                    this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_3 : raw.adfit_motion_bizboard_hint_image_animated_icon_3));
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(!A.areEqual(this.a.p, animator0)) {
                    return;
                }
                u0 u00 = (u0)s0.getOrNull(this.b, 1);
                if(u00 != null) {
                    this.a.m = u00.c();
                    this.a.n = u00.a();
                    this.a.getNextObjectImageView().setVisibility(4);
                    this.a.getNextObjectImageView().setImageDrawable(u00.b());
                    this.a.a(this.b, 1, 1660L);
                }
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
                A.checkNotNullParameter(animator0, "animation");
                if(this.a.getHintView().getVisibility() == 0) {
                    this.a.getHintView().setHintImageResId((this.a.getHintView().getHintImageType() == 0 ? raw.adfit_motion_bizboard_hint_video_animated_icon_1 : raw.adfit_motion_bizboard_hint_image_animated_icon_1));
                }
            }
        }

        A.checkNotNullParameter(list0, "objectImages");
        PropertyValuesHolder propertyValuesHolder0 = PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f});
        float[] arr_f = {((float)this.d.getMeasuredWidth()) / 4.0f, 0.0f};
        PropertyValuesHolder propertyValuesHolder1 = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, arr_f);
        AnimatorSet animatorSet0 = new AnimatorSet();
        AnimatorSet.Builder animatorSet$Builder0 = animatorSet0.play(ObjectAnimator.ofPropertyValuesHolder(this.f, new PropertyValuesHolder[]{propertyValuesHolder0}).setDuration(1000L)).with(ObjectAnimator.ofPropertyValuesHolder(this.d, new PropertyValuesHolder[]{propertyValuesHolder0, propertyValuesHolder1}).setDuration(1000L));
        if(this.h.getVisibility() != 0) {
            animatorSet$Builder0 = null;
        }
        if(animatorSet$Builder0 != null) {
            animatorSet$Builder0.with(ObjectAnimator.ofPropertyValuesHolder(this.h, new PropertyValuesHolder[]{propertyValuesHolder0}).setDuration(1000L));
        }
        animatorSet0.setInterpolator(new DecelerateInterpolator());
        animatorSet0.addListener(new com.kakao.adfit.ads.talk.TalkMediaAdView.b(this, list0));
        animatorSet0.start();
        this.p = animatorSet0;
    }
}

