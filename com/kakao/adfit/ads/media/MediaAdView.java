package com.kakao.adfit.ads.media;

import Ab.k;
import U7.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView.SurfaceTextureListener;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.ads.R.styleable;
import com.kakao.adfit.ads.media.widget.ImageMediaView;
import com.kakao.adfit.c.c;
import com.kakao.adfit.d.c0;
import com.kakao.adfit.d.d0.b;
import com.kakao.adfit.d.g0;
import com.kakao.adfit.d.s;
import com.kakao.adfit.d.w;
import com.kakao.adfit.d.x;
import com.kakao.adfit.n.r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

@r
@Metadata(d1 = {"\u0000\u00D7\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001D*\u0001D\b\u0007\u0018\u0000 \u00AD\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u00AD\u0001B\'\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u000B\u0010\fJ\u001D\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\r\u001A\u00020\t2\u0006\u0010\u000E\u001A\u00020\t\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u001D\u0010\u0014\u001A\u00020\u000F2\u0006\u0010\u0012\u001A\u00020\t2\u0006\u0010\u0013\u001A\u00020\t\u00A2\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0017\u001A\u00020\u000F2\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001B\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001AJ\u000F\u0010\u001C\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001AJ\u000F\u0010\u001D\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001AJ\u000F\u0010\u001E\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001AJ\u000F\u0010\u001F\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b\u001F\u0010\u001AJ\u000F\u0010 \u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b \u0010\u001AJ\u000F\u0010!\u001A\u00020\u000FH\u0016\u00A2\u0006\u0004\b!\u0010\u001AJ\u001F\u0010$\u001A\u00020\u000F2\u0006\u0010\"\u001A\u00020\t2\u0006\u0010#\u001A\u00020\tH\u0014\u00A2\u0006\u0004\b$\u0010\u0011J\'\u0010\'\u001A\u00020\u000F2\u0006\u0010&\u001A\u00020%2\u0006\u0010\r\u001A\u00020\t2\u0006\u0010\u000E\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b\'\u0010(J\'\u0010)\u001A\u00020\u000F2\u0006\u0010&\u001A\u00020%2\u0006\u0010\r\u001A\u00020\t2\u0006\u0010\u000E\u001A\u00020\tH\u0016\u00A2\u0006\u0004\b)\u0010(J\u0017\u0010*\u001A\u00020\u000F2\u0006\u0010&\u001A\u00020%H\u0016\u00A2\u0006\u0004\b*\u0010+J\u0017\u0010-\u001A\u00020,2\u0006\u0010&\u001A\u00020%H\u0016\u00A2\u0006\u0004\b-\u0010.J\r\u0010/\u001A\u00020\u000F\u00A2\u0006\u0004\b/\u0010\u001AJ\r\u00100\u001A\u00020\u000F\u00A2\u0006\u0004\b0\u0010\u001AJ\r\u00101\u001A\u00020\u000F\u00A2\u0006\u0004\b1\u0010\u001AJ\r\u00102\u001A\u00020\u000F\u00A2\u0006\u0004\b2\u0010\u001AJ\u000F\u00103\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b3\u0010\u001AJ\u000F\u00104\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b4\u0010\u001AJ\u001B\u00108\u001A\u00020\u000F*\u0002052\u0006\u00107\u001A\u000206H\u0002\u00A2\u0006\u0004\b8\u00109J\u001B\u00104\u001A\u00020\u000F*\u0002052\u0006\u00107\u001A\u000206H\u0002\u00A2\u0006\u0004\b4\u00109J\u0013\u0010;\u001A\u00020\u000F*\u00020:H\u0002\u00A2\u0006\u0004\b;\u0010<J\u0013\u0010=\u001A\u00020\u000F*\u00020:H\u0002\u00A2\u0006\u0004\b=\u0010<J\u0013\u0010>\u001A\u00020\u000F*\u00020:H\u0002\u00A2\u0006\u0004\b>\u0010<J\u0013\u0010?\u001A\u00020\u000F*\u00020:H\u0002\u00A2\u0006\u0004\b?\u0010<J\u0013\u0010@\u001A\u00020\u000F*\u00020:H\u0002\u00A2\u0006\u0004\b@\u0010<J\u001B\u00108\u001A\u00020\u000F*\u00020A2\u0006\u0010B\u001A\u000205H\u0002\u00A2\u0006\u0004\b8\u0010CJ\u000F\u00108\u001A\u00020DH\u0002\u00A2\u0006\u0004\b8\u0010EJ\u0013\u00108\u001A\u00020G*\u00020FH\u0002\u00A2\u0006\u0004\b8\u0010HR$\u0010M\u001A\u00020\t2\u0006\u0010I\u001A\u00020\t8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\b8\u0010J\u001A\u0004\bK\u0010LR\u0017\u0010R\u001A\u00020N8\u0006\u00A2\u0006\f\n\u0004\b4\u0010O\u001A\u0004\bP\u0010QR\u0014\u0010V\u001A\u00020S8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001A\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001A\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b3\u0010[R\u0018\u0010`\u001A\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b^\u0010_R$\u0010e\u001A\u00020F2\u0006\u0010I\u001A\u00020F8\u0000@BX\u0080\u000E\u00A2\u0006\f\n\u0004\ba\u0010b\u001A\u0004\bc\u0010dR\u0018\u0010i\u001A\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bg\u0010hR\u0017\u0010o\u001A\u00020j8\u0006\u00A2\u0006\f\n\u0004\bk\u0010l\u001A\u0004\bm\u0010nR\u0017\u0010u\u001A\u00020p8\u0006\u00A2\u0006\f\n\u0004\bq\u0010r\u001A\u0004\bs\u0010tR\u0017\u0010{\u001A\u00020v8\u0006\u00A2\u0006\f\n\u0004\bw\u0010x\u001A\u0004\by\u0010zR\u0018\u0010~\u001A\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b|\u0010}R\u0019\u0010\u0080\u0001\u001A\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u007F\u0010}R\u0018\u0010\u0084\u0001\u001A\u00030\u0081\u00018\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001A\u00030\u0085\u00018\u0002X\u0082\u0004\u00A2\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R,\u0010\u0090\u0001\u001A\u0005\u0018\u00010\u0089\u00018\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u008A\u0001\u0010\u008B\u0001\u001A\u0006\b\u008C\u0001\u0010\u008D\u0001\"\u0006\b\u008E\u0001\u0010\u008F\u0001R8\u0010\u0098\u0001\u001A\u0011\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u0091\u00018\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001A\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R8\u0010\u009C\u0001\u001A\u0011\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u0091\u00018\u0000@\u0000X\u0080\u000E\u00A2\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u0093\u0001\u001A\u0006\b\u009A\u0001\u0010\u0095\u0001\"\u0006\b\u009B\u0001\u0010\u0097\u0001R2\u0010\u00A4\u0001\u001A\u00020,2\u0007\u0010\u009D\u0001\u001A\u00020,8\u0006@FX\u0086\u000E\u00A2\u0006\u0018\n\u0006\b\u009E\u0001\u0010\u009F\u0001\u001A\u0006\b\u00A0\u0001\u0010\u00A1\u0001\"\u0006\b\u00A2\u0001\u0010\u00A3\u0001R)\u0010\u00A8\u0001\u001A\u00020\t2\u0007\u0010\u009D\u0001\u001A\u00020\t8F@FX\u0086\u000E\u00A2\u0006\u000F\u001A\u0005\b\u00A5\u0001\u0010L\"\u0006\b\u00A6\u0001\u0010\u00A7\u0001R)\u0010\u00AB\u0001\u001A\u00020\t2\u0007\u0010\u009D\u0001\u001A\u00020\t8F@FX\u0086\u000E\u00A2\u0006\u000F\u001A\u0005\b\u00A9\u0001\u0010L\"\u0006\b\u00AA\u0001\u0010\u00A7\u0001R\u0016\u0010\u00AC\u0001\u001A\u00020,8BX\u0082\u0004\u00A2\u0006\u0007\u001A\u0005\bT\u0010\u00A1\u0001\u00A8\u0006\u00AE\u0001"}, d2 = {"Lcom/kakao/adfit/ads/media/MediaAdView;", "Landroid/widget/FrameLayout;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lcom/kakao/adfit/d/s;", "Lcom/kakao/adfit/d/c0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "width", "height", "Lkotlin/L;", "setMediaSize", "(II)V", "widthPixel", "heightPixel", "setMediaMaxSize", "Lcom/kakao/adfit/d/x;", "model", "setViewModel", "(Lcom/kakao/adfit/d/x;)V", "updateImageAdImage", "()V", "updateImageAdSize", "updateVideoAdViewState", "updateVideoAdImage", "updateVideoAdSize", "updateVideoAdProgress", "updateVideoAdVolume", "updateVideoAdSurface", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/SurfaceTexture;", "texture", "onSurfaceTextureAvailable", "(Landroid/graphics/SurfaceTexture;II)V", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onPlayButtonClicked", "onPauseButtonClicked", "onUnmuteButtonClicked", "onMuteButtonClicked", "e", "b", "Landroid/view/View;", "", "durationMillis", "a", "(Landroid/view/View;J)V", "Landroid/widget/ImageView;", "setPlayButton", "(Landroid/widget/ImageView;)V", "setPauseButton", "setReplayButton", "setSoundOnButton", "setSoundOffButton", "Landroid/view/ViewGroup;", "v", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "com/kakao/adfit/ads/media/MediaAdView$b", "()Lcom/kakao/adfit/ads/media/MediaAdView$b;", "Lcom/kakao/adfit/d/d0$b;", "Lcom/kakao/adfit/ads/media/AdFitVideoAdController$State;", "(Lcom/kakao/adfit/d/d0$b;)Lcom/kakao/adfit/ads/media/AdFitVideoAdController$State;", "<set-?>", "I", "getMediaType", "()I", "mediaType", "Lcom/kakao/adfit/ads/media/AdFitVideoAdController;", "Lcom/kakao/adfit/ads/media/AdFitVideoAdController;", "getVideoAdController", "()Lcom/kakao/adfit/ads/media/AdFitVideoAdController;", "videoAdController", "", "c", "Ljava/lang/String;", "name", "d", "Lcom/kakao/adfit/d/x;", "viewModel", "Lcom/kakao/adfit/d/w;", "Lcom/kakao/adfit/d/w;", "imageViewModel", "Lcom/kakao/adfit/d/g0;", "f", "Lcom/kakao/adfit/d/g0;", "videoViewModel", "g", "Lcom/kakao/adfit/d/d0$b;", "getVideoViewState$library_kakaoRelease", "()Lcom/kakao/adfit/d/d0$b;", "videoViewState", "Landroid/view/Surface;", "h", "Landroid/view/Surface;", "surface", "Lcom/kakao/adfit/c/c;", "i", "Lcom/kakao/adfit/c/c;", "getTextureView", "()Lcom/kakao/adfit/c/c;", "textureView", "Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "j", "Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "getMainImageView", "()Lcom/kakao/adfit/ads/media/widget/ImageMediaView;", "mainImageView", "Lcom/kakao/adfit/c/a;", "k", "Lcom/kakao/adfit/c/a;", "getVideoPanelView", "()Lcom/kakao/adfit/c/a;", "videoPanelView", "l", "Landroid/view/View;", "dimLayerView", "m", "errorLayout", "Lcom/kakao/adfit/n/g0;", "n", "Lcom/kakao/adfit/n/g0;", "measureSpecCalculator", "Ljava/lang/Runnable;", "o", "Ljava/lang/Runnable;", "hidePauseButtonAction", "Landroid/view/View$OnClickListener;", "p", "Landroid/view/View$OnClickListener;", "getOnVideoPlayButtonClickListener", "()Landroid/view/View$OnClickListener;", "setOnVideoPlayButtonClickListener", "(Landroid/view/View$OnClickListener;)V", "onVideoPlayButtonClickListener", "Lkotlin/Function1;", "q", "LU7/l;", "getOnVideoAdStateChangedListener$library_kakaoRelease", "()LU7/l;", "setOnVideoAdStateChangedListener$library_kakaoRelease", "(LU7/l;)V", "onVideoAdStateChangedListener", "r", "getOnVideoAdProgressChangedListener$library_kakaoRelease", "setOnVideoAdProgressChangedListener$library_kakaoRelease", "onVideoAdProgressChangedListener", "value", "s", "Z", "getUseCustomVideoControls", "()Z", "setUseCustomVideoControls", "(Z)V", "useCustomVideoControls", "getMediaMaxWidth", "setMediaMaxWidth", "(I)V", "mediaMaxWidth", "getMediaMaxHeight", "setMediaMaxHeight", "mediaMaxHeight", "isTouchExplorationEnabled", "Companion", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class MediaAdView extends FrameLayout implements TextureView.SurfaceTextureListener, c0, s {
    @r
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/adfit/ads/media/MediaAdView$Companion;", "", "()V", "HIDE_DELAY", "", "TYPE_IMAGE", "", "TYPE_NONE", "TYPE_VIDEO", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(kotlin.jvm.internal.s s0) {
            this();
        }
    }

    public abstract class a {
        public static final int[] a;

        static {
            int[] arr_v = new int[b.values().length];
            try {
                arr_v[b.c.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.d.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.e.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.f.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.g.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.b.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[b.a.ordinal()] = 7;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            a.a = arr_v;
        }
    }

    public static final Companion Companion = null;
    public static final int TYPE_IMAGE = 1;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_VIDEO = 2;
    private int a;
    private final AdFitVideoAdController b;
    private final String c;
    private x d;
    private w e;
    private g0 f;
    private b g;
    private Surface h;
    private final c i;
    private final ImageMediaView j;
    private final com.kakao.adfit.c.a k;
    private View l;
    private View m;
    private final com.kakao.adfit.n.g0 n;
    private final Runnable o;
    private View.OnClickListener p;
    private l q;
    private l r;
    private boolean s;

    static {
        MediaAdView.Companion = new Companion(null);
    }

    public MediaAdView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public MediaAdView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public MediaAdView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = this.a();
        this.c = "MediaAdView@" + this.hashCode();
        this.g = b.a;
        c c0 = new c(context0, null, 0, 6, null);
        c0.setSurfaceTextureListener(this);
        c0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.i = c0;
        ImageMediaView imageMediaView0 = new ImageMediaView(context0, null, 0, 6, null);
        imageMediaView0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageMediaView0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.j = imageMediaView0;
        com.kakao.adfit.c.a a0 = new com.kakao.adfit.c.a(context0, null, 0, 6, null);
        a0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.k = a0;
        this.n = new com.kakao.adfit.n.g0(this, 1.777778f, 0, 0, 12, null);
        this.o = new k(this, 23);
        this.addView(c0);
        this.addView(imageMediaView0);
        this.addView(a0);
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.MediaAdView, v, 0);
            A.checkNotNullExpressionValue(typedArray0, "context.obtainStyledAttr…aAdView, defStyleAttr, 0)");
            try {
                this.setMediaMaxWidth(typedArray0.getDimensionPixelOffset(styleable.MediaAdView_adfit_mediaMaxWidth, 0));
                this.setMediaMaxHeight(typedArray0.getDimensionPixelOffset(styleable.MediaAdView_adfit_mediaMaxHeight, 0));
            }
            catch(Throwable throwable0) {
                typedArray0.recycle();
                throw throwable0;
            }
            typedArray0.recycle();
        }
        c0.setVisibility(8);
        imageMediaView0.setVisibility(0);
        a0.setVisibility(8);
    }

    public MediaAdView(Context context0, AttributeSet attributeSet0, int v, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final State a(b d0$b0) {
        switch(a.a[d0$b0.ordinal()]) {
            case 1: {
                return State.LOADING;
            }
            case 2: {
                return State.PLAYING;
            }
            case 3: {
                return State.PAUSED;
            }
            case 4: {
                return State.COMPLETED;
            }
            case 5: {
                return State.ERROR;
            }
            case 6: {
                return State.INITIALIZED;
            }
            case 7: {
                return State.IDLE;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final com.kakao.adfit.ads.media.MediaAdView.b a() {
        public static final class com.kakao.adfit.ads.media.MediaAdView.b implements AdFitVideoAdController {
            private l a;
            private l b;
            private l c;
            final MediaAdView d;

            public com.kakao.adfit.ads.media.MediaAdView.b(MediaAdView mediaAdView0) {
                this.d = mediaAdView0;
                super();
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public int getCurrentPosition() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                return g00 == null ? 0 : g00.B();
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public int getDuration() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                return g00 == null ? 0 : g00.e();
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public l getOnProgressChangedListener() {
                return this.b;
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public l getOnStateChangedListener() {
                return this.a;
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public l getOnVolumeChangedListener() {
                return this.c;
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public State getState() {
                b d0$b0 = this.d.getVideoViewState$library_kakaoRelease();
                return MediaAdView.access$toVideoAdControllerState(this.d, d0$b0);
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public float getVolume() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                return g00 == null ? 0.0f : g00.y();
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public boolean isPlaying() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                return g00 != null && g00.u();
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public boolean isPrepared() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                return g00 != null && g00.c();
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void mute() {
                com.kakao.adfit.ads.media.AdFitVideoAdController.a.a(this);
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void pause() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                if(g00 != null) {
                    g00.pause();
                }
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void play() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                if(g00 != null) {
                    g00.play();
                }
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void prepare() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                if(g00 != null) {
                    g00.prepare();
                }
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void resetPosition() {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                if(g00 != null) {
                    g00.resetPosition();
                }
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void setOnProgressChangedListener(l l0) {
                this.b = l0;
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void setOnStateChangedListener(l l0) {
                this.a = l0;
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void setOnVolumeChangedListener(l l0) {
                this.c = l0;
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void setVolume(float f) {
                g0 g00 = MediaAdView.access$getVideoViewModel$p(this.d);
                if(g00 != null) {
                    g00.a(f);
                }
            }

            @Override  // com.kakao.adfit.ads.media.AdFitVideoAdController
            public void unmute() {
                com.kakao.adfit.ads.media.AdFitVideoAdController.a.b(this);
            }
        }

        return new com.kakao.adfit.ads.media.MediaAdView.b(this);
    }

    private final void a(View view0, long v) {
        AlphaAnimation alphaAnimation0 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation0.setDuration(v);
        alphaAnimation0.setInterpolator(new AccelerateInterpolator());
        view0.startAnimation(alphaAnimation0);
    }

    private final void a(ViewGroup viewGroup0, View view0) {
        try {
            viewGroup0.removeView(view0);
        }
        catch(Exception unused_ex) {
        }
    }

    private static final void a(MediaAdView mediaAdView0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.b();
    }

    private static final void a(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.onPauseButtonClicked();
    }

    public static final g0 access$getVideoViewModel$p(MediaAdView mediaAdView0) {
        return mediaAdView0.f;
    }

    public static final State access$toVideoAdControllerState(MediaAdView mediaAdView0, b d0$b0) {
        return mediaAdView0.a(d0$b0);
    }

    private final void b() {
        if(this.g != b.d) {
            return;
        }
        ImageView imageView0 = this.k.getPlayButton();
        if(this.c()) {
            this.k.setOnClickListener(null);
            this.k.setClickable(false);
            this.k.setFocusable(false);
            imageView0.setVisibility(0);
            return;
        }
        if(imageView0.getVisibility() == 0) {
            this.b(imageView0, 300L);
        }
    }

    private final void b(View view0, long v) {
        public static final class com.kakao.adfit.ads.media.MediaAdView.c implements Animation.AnimationListener {
            final View a;

            public com.kakao.adfit.ads.media.MediaAdView.c(View view0) {
                this.a = view0;
                super();
            }

            @Override  // android.view.animation.Animation$AnimationListener
            public void onAnimationEnd(Animation animation0) {
                A.checkNotNullParameter(animation0, "animation");
                this.a.setVisibility(8);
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

        AlphaAnimation alphaAnimation0 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation0.setDuration(v);
        alphaAnimation0.setInterpolator(new AccelerateInterpolator());
        alphaAnimation0.setAnimationListener(new com.kakao.adfit.ads.media.MediaAdView.c(view0));
        view0.startAnimation(alphaAnimation0);
    }

    private static final void b(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.onPlayButtonClicked();
    }

    private static final void c(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.onPlayButtonClicked();
    }

    private final boolean c() {
        Object object0 = this.getContext().getSystemService("accessibility");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return ((AccessibilityManager)object0).isEnabled() && ((AccessibilityManager)object0).isTouchExplorationEnabled();
    }

    private static final void d(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.onMuteButtonClicked();
    }

    private final void e() {
        if(this.g != b.d) {
            return;
        }
        ImageView imageView0 = this.k.getPlayButton();
        if(imageView0.getVisibility() != 0) {
            imageView0.setVisibility(0);
            this.a(imageView0, 300L);
        }
        Handler handler0 = this.getHandler();
        if(handler0 != null) {
            handler0.removeCallbacks(this.o);
            handler0.postDelayed(this.o, 3000L);
        }
    }

    private static final void e(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.onUnmuteButtonClicked();
    }

    private static final void f(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        mediaAdView0.e();
    }

    private static final void g(MediaAdView mediaAdView0, View view0) {
        A.checkNotNullParameter(mediaAdView0, "this$0");
        g0 g00 = mediaAdView0.f;
        if(g00 != null) {
            g00.s();
        }
    }

    public final ImageMediaView getMainImageView() {
        return this.j;
    }

    public final int getMediaMaxHeight() {
        return this.n.c();
    }

    public final int getMediaMaxWidth() {
        return this.n.d();
    }

    public final int getMediaType() {
        return this.a;
    }

    public final l getOnVideoAdProgressChangedListener$library_kakaoRelease() {
        return this.r;
    }

    public final l getOnVideoAdStateChangedListener$library_kakaoRelease() {
        return this.q;
    }

    public final View.OnClickListener getOnVideoPlayButtonClickListener() {
        return this.p;
    }

    public final c getTextureView() {
        return this.i;
    }

    public final boolean getUseCustomVideoControls() {
        return this.s;
    }

    public final AdFitVideoAdController getVideoAdController() {
        return this.b;
    }

    public final com.kakao.adfit.c.a getVideoPanelView() {
        return this.k;
    }

    public final b getVideoViewState$library_kakaoRelease() {
        return this.g;
    }

    @Override  // android.widget.FrameLayout
    public void onMeasure(int v, int v1) {
        this.n.a(v, v1);
        super.onMeasure(this.n.e(), this.n.b());
    }

    public final void onMuteButtonClicked() {
        g0 g00 = this.f;
        if(g00 != null) {
            g00.t();
        }
    }

    public final void onPauseButtonClicked() {
        g0 g00 = this.f;
        if(g00 != null) {
            g00.g();
        }
    }

    public final void onPlayButtonClicked() {
        g0 g00 = this.f;
        if(g00 == null) {
            return;
        }
        g00.m();
        View.OnClickListener view$OnClickListener0 = this.p;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(this);
            return;
        }
        g00.play();
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
        Surface surface0 = new Surface(surfaceTexture0);
        this.h = surface0;
        g0 g00 = this.f;
        if(g00 != null) {
            g00.a(surface0);
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
        g0 g00 = this.f;
        if(g00 != null) {
            g00.l();
        }
        Surface surface0 = this.h;
        if(surface0 != null) {
            surface0.release();
        }
        this.h = null;
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "texture");
        if(this.j.getVisibility() == 0 && this.g == b.d) {
            this.j.setVisibility(8);
        }
    }

    public final void onUnmuteButtonClicked() {
        g0 g00 = this.f;
        if(g00 != null) {
            g00.h();
        }
    }

    public final void setMediaMaxHeight(int v) {
        this.n.a(v);
    }

    public final void setMediaMaxSize(int v, int v1) {
        this.n.c(v, v1);
    }

    public final void setMediaMaxWidth(int v) {
        this.n.b(v);
    }

    public final void setMediaSize(int v, int v1) {
        float f = v <= 0 || v1 <= 0 ? 0.0f : ((float)v) / ((float)v1);
        if(this.n.a() != f) {
            this.i.setAspectRatio(f);
            this.j.setAspectRatio(f);
            this.n.a(f);
        }
    }

    public final void setOnVideoAdProgressChangedListener$library_kakaoRelease(l l0) {
        this.r = l0;
    }

    public final void setOnVideoAdStateChangedListener$library_kakaoRelease(l l0) {
        this.q = l0;
    }

    public final void setOnVideoPlayButtonClickListener(View.OnClickListener view$OnClickListener0) {
        this.p = view$OnClickListener0;
    }

    private final void setPauseButton(ImageView imageView0) {
        imageView0.setImageResource(drawable.adfit_video_pause_btn);
        imageView0.setContentDescription(imageView0.getResources().getText(string.adfit_pause_btn_description));
        imageView0.setOnClickListener(new com.kakao.adfit.ads.media.a(this, 1));
    }

    private final void setPlayButton(ImageView imageView0) {
        imageView0.setImageResource(drawable.adfit_video_play_btn);
        imageView0.setContentDescription(imageView0.getResources().getText(string.adfit_play_btn_description));
        imageView0.setOnClickListener(new com.kakao.adfit.ads.media.a(this, 2));
    }

    private final void setReplayButton(ImageView imageView0) {
        imageView0.setImageResource(drawable.adfit_video_replay_btn);
        imageView0.setContentDescription(imageView0.getResources().getText(string.adfit_replay_btn_description));
        imageView0.setOnClickListener(new com.kakao.adfit.ads.media.a(this, 4));
    }

    private final void setSoundOffButton(ImageView imageView0) {
        imageView0.setImageResource(drawable.adfit_video_sound_on_btn);
        imageView0.setContentDescription(imageView0.getResources().getText(string.adfit_sound_off_description));
        imageView0.setOnClickListener(new com.kakao.adfit.ads.media.a(this, 3));
    }

    private final void setSoundOnButton(ImageView imageView0) {
        imageView0.setImageResource(drawable.adfit_video_sound_off_btn);
        imageView0.setContentDescription(imageView0.getResources().getText(string.adfit_sound_on_description));
        imageView0.setOnClickListener(new com.kakao.adfit.ads.media.a(this, 0));
    }

    public final void setUseCustomVideoControls(boolean z) {
        if(this.s != z) {
            this.s = z;
            if(z) {
                if(this.k.getParent() != null) {
                    try {
                        this.removeView(this.k);
                    }
                    catch(Exception unused_ex) {
                    }
                }
            }
            else if(this.k.getParent() == null) {
                try {
                    this.addView(this.k, 2);
                }
                catch(Exception unused_ex) {
                }
            }
        }
    }

    public final void setViewModel(x x0) {
        if(A.areEqual(this.d, x0)) {
            return;
        }
        this.a = x0 == null ? 0 : x0.i();
        this.d = x0;
        if(x0 instanceof g0) {
            if(this.e != null) {
                this.e = null;
                this.updateImageAdViewModel();
            }
            this.f = (g0)x0;
            this.updateVideoAdViewModel();
            this.setBackgroundColor(0xFF000000);
            this.j.setBackgroundColor(0xFF000000);
            return;
        }
        if(x0 instanceof w) {
            if(this.f != null) {
                this.f = null;
                this.updateVideoAdViewModel();
            }
            this.e = (w)x0;
            this.updateImageAdViewModel();
            this.setBackgroundColor(0);
            this.j.setBackground(null);
        }
    }

    @Override  // com.kakao.adfit.d.s
    public void updateImageAdImage() {
        Drawable drawable0 = this.e == null ? null : this.e.l();
        this.j.setImageDrawable(drawable0);
    }

    @Override  // com.kakao.adfit.d.s
    public void updateImageAdSize() {
        w w0 = this.e;
        if(w0 == null) {
            return;
        }
        this.setMediaSize(w0.e(), w0.c());
    }

    public void updateImageAdViewModel() {
        com.kakao.adfit.d.s.a.a(this);
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdImage() {
        Drawable drawable0 = this.f == null ? null : this.f.A();
        this.j.setImageDrawable(drawable0);
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdProgress() {
        g0 g00 = this.f;
        if(g00 == null) {
            return;
        }
        ProgressBar progressBar0 = this.k.getProgressBar();
        progressBar0.setMax(g00.e());
        progressBar0.setProgress(g00.B());
        l l0 = this.r;
        if(l0 != null) {
            l0.invoke(g00.B());
        }
        l l1 = this.b.getOnProgressChangedListener();
        if(l1 != null) {
            l1.invoke(g00.B());
        }
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdSize() {
        g0 g00 = this.f;
        if(g00 == null) {
            return;
        }
        this.setMediaSize(g00.getVideoWidth(), g00.getVideoHeight());
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdSurface() {
        Surface surface0 = this.h;
        if(surface0 != null) {
            if(!surface0.isValid()) {
                surface0 = null;
            }
            if(surface0 != null) {
                g0 g00 = this.f;
                if(g00 != null) {
                    g00.a(surface0);
                }
            }
        }
    }

    public void updateVideoAdViewModel() {
        com.kakao.adfit.d.c0.a.a(this);
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdViewState() {
        int v2;
        b d0$b1;
        b d0$b0 = this.g;
        g0 g00 = this.f;
        if(g00 == null) {
            d0$b1 = b.a;
        }
        else {
            d0$b1 = g00.a();
            if(d0$b1 == null) {
                d0$b1 = b.a;
            }
        }
        if(d0$b0 == d0$b1) {
            return;
        }
        this.g = d0$b1;
        int[] arr_v = a.a;
        int v = arr_v[d0$b0.ordinal()];
        int v1 = 0;
        switch(v) {
            case 1: {
                if(!this.s) {
                    this.k.getLoadingProgressBar().setVisibility(8);
                }
                break;
            }
            case 2: {
                this.setKeepScreenOn(false);
                if(!this.s) {
                    this.k.setOnClickListener(null);
                    this.k.setClickable(false);
                    this.k.setFocusable(false);
                    this.k.getPlayButton().clearAnimation();
                    Handler handler0 = this.getHandler();
                    if(handler0 != null) {
                        handler0.removeCallbacks(this.o);
                    }
                }
                break;
            }
            case 3: {
                if(!this.s) {
                    this.k.getPlayButton().clearAnimation();
                }
                break;
            }
            case 4: {
                if(!this.s) {
                    this.k.getPlayButton().clearAnimation();
                    this.k.getSoundButton().clearAnimation();
                    View view1 = this.l;
                    if(view1 != null) {
                        this.a(this, view1);
                        this.l = null;
                    }
                }
                break;
            }
            default: {
                if(v == 5) {
                    if(!this.s) {
                        View view0 = this.m;
                        if(view0 != null) {
                            this.a(this, view0);
                            this.m = null;
                        }
                    }
                    this.updateVideoAdImage();
                }
            }
        }
        switch(arr_v[d0$b1.ordinal()]) {
            case 1: {
                this.i.setVisibility(0);
                ImageMediaView imageMediaView0 = this.j;
                switch(arr_v[d0$b0.ordinal()]) {
                    case 2: 
                    case 3: 
                    case 4: {
                        v2 = 8;
                        break;
                    }
                    default: {
                        v2 = 0;
                    }
                }
                imageMediaView0.setVisibility(v2);
                if(!this.s) {
                    com.kakao.adfit.c.a a0 = this.k;
                    a0.setVisibility(0);
                    a0.getLoadingProgressBar().setVisibility(0);
                    if(this.c()) {
                        a0.getPlayButton().setVisibility(0);
                        this.setPlayButton(a0.getPlayButton());
                    }
                    else {
                        a0.getPlayButton().setVisibility(8);
                    }
                    ImageView imageView0 = a0.getSoundButton();
                    if(arr_v[d0$b0.ordinal()] == 6) {
                        v1 = 8;
                    }
                    imageView0.setVisibility(v1);
                }
                break;
            }
            case 2: {
                this.setKeepScreenOn(true);
                this.i.setVisibility(0);
                if(!this.s) {
                    if(this.c()) {
                        this.k.setOnClickListener(null);
                        this.k.setClickable(false);
                        this.k.setFocusable(false);
                        this.k.getPlayButton().setVisibility(0);
                    }
                    else {
                        this.k.setVisibility(0);
                        this.k.setClickable(true);
                        com.kakao.adfit.ads.media.a a1 = new com.kakao.adfit.ads.media.a(this, 6);
                        this.k.setOnClickListener(a1);
                        this.k.getPlayButton().setVisibility(8);
                    }
                    this.setPauseButton(this.k.getPlayButton());
                    this.k.getSoundButton().setVisibility(0);
                }
                break;
            }
            case 3: {
                this.i.setVisibility(0);
                this.j.setVisibility(8);
                if(!this.s) {
                    com.kakao.adfit.c.a a2 = this.k;
                    a2.setVisibility(0);
                    if(a2.getPlayButton().getVisibility() != 0) {
                        a2.getPlayButton().setVisibility(0);
                        if(!this.c()) {
                            this.a(a2.getPlayButton(), 300L);
                        }
                    }
                    this.setPlayButton(a2.getPlayButton());
                    a2.getSoundButton().setVisibility(0);
                }
                break;
            }
            case 4: {
                this.i.setVisibility(0);
                this.j.setVisibility(0);
                if(!this.s) {
                    com.kakao.adfit.c.a a3 = this.k;
                    a3.setVisibility(0);
                    if(a3.getPlayButton().getVisibility() != 0) {
                        a3.getPlayButton().setVisibility(0);
                        this.a(a3.getPlayButton(), 200L);
                    }
                    this.setReplayButton(a3.getPlayButton());
                    if(a3.getSoundButton().getVisibility() == 0) {
                        this.b(a3.getSoundButton(), 200L);
                    }
                    View view2 = this.l;
                    if(view2 == null) {
                        view2 = new View(this.getContext());
                        view2.setBackgroundColor(Color.argb(0x80, 0, 0, 0));
                        this.addView(view2, 2);
                        this.l = view2;
                    }
                    this.a(view2, 200L);
                }
                break;
            }
            case 5: {
                this.i.setVisibility(0);
                this.j.setVisibility(0);
                this.j.setImageResource(drawable.adfit_error_bg);
                if(!this.s) {
                    this.k.setVisibility(8);
                    if(this.m == null) {
                        View view3 = LayoutInflater.from(this.getContext()).inflate(layout.adfit_error_layout, this, false);
                        view3.setOnClickListener(new com.kakao.adfit.ads.media.a(this, 5));
                        this.addView(view3);
                        this.m = view3;
                    }
                }
                break;
            }
            case 6: {
                this.i.setVisibility(0);
                this.j.setVisibility(0);
                if(!this.s) {
                    this.k.setVisibility(0);
                    this.k.getPlayButton().setVisibility(0);
                    this.setPlayButton(this.k.getPlayButton());
                    this.k.getSoundButton().setVisibility(8);
                }
                break;
            }
            case 7: {
                this.i.setVisibility(8);
                this.j.setVisibility(0);
                this.k.setVisibility(8);
            }
        }
        if(this.f == null || !this.f.z()) {
            ImageView imageView1 = this.k.getSoundButton();
            if(imageView1.getVisibility() == 0) {
                imageView1.setVisibility(8);
            }
        }
        l l0 = this.q;
        if(l0 != null) {
            l0.invoke(d0$b1);
        }
        l l1 = this.b.getOnStateChangedListener();
        if(l1 != null) {
            l1.invoke(this.a(d0$b1));
        }
    }

    @Override  // com.kakao.adfit.d.c0
    public void updateVideoAdVolume() {
        float f = this.f == null ? 0.0f : this.f.y();
        if(f > 0.0f) {
            this.setSoundOffButton(this.k.getSoundButton());
        }
        else {
            this.setSoundOnButton(this.k.getSoundButton());
        }
        l l0 = this.b.getOnVolumeChangedListener();
        if(l0 != null) {
            l0.invoke(f);
        }
    }
}

