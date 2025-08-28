package com.kakao.tv.player.view.controller;

import U7.l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.compose.animation.j0;
import androidx.constraintlayout.widget.e;
import androidx.lifecycle.Y;
import com.kakao.tv.ad.model.KTVAdControllerViewData;
import com.kakao.tv.player.R.color;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.listener.AdLayoutListener;
import com.kakao.tv.player.utils.AccessibilityUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.TimeUtil;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.button.KTVButtonMediator.ButtonData;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController.OnKakaoTVPlayerControllerListener;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController;
import com.kakao.tv.player.widget.PlayPauseView;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 l2\u00020\u0001:\u0001lB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\u000BJ\u0015\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0015\u0010\u0013\u001A\u00020\u000E2\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001A\u00020\u000E2\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u001A0\u0019H\u0014\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001E\u001A\u00020\u000E2\u0006\u0010\u001D\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b\u001E\u0010\u0014J\u000F\u0010\u001F\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u000F\u0010!\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b!\u0010 J\u000F\u0010\"\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\"\u0010 J\u000F\u0010#\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b#\u0010 J\'\u0010(\u001A\u00020\u000E2\u0006\u0010%\u001A\u00020$2\u0006\u0010&\u001A\u00020$2\u0006\u0010\'\u001A\u00020$H\u0014\u00A2\u0006\u0004\b(\u0010)J\u0017\u0010+\u001A\u00020\u000E2\u0006\u0010*\u001A\u00020\u0011H\u0014\u00A2\u0006\u0004\b+\u0010\u0014J\u0017\u0010-\u001A\u00020\u000E2\u0006\u0010,\u001A\u00020\u0011H\u0014\u00A2\u0006\u0004\b-\u0010\u0014J\u0017\u0010/\u001A\u00020\u000E2\u0006\u0010.\u001A\u00020\u0011H\u0014\u00A2\u0006\u0004\b/\u0010\u0014J\u0017\u00101\u001A\u00020\u000E2\u0006\u00100\u001A\u00020\u0011H\u0014\u00A2\u0006\u0004\b1\u0010\u0014J\u0017\u00104\u001A\u00020\u000E2\u0006\u00103\u001A\u000202H\u0014\u00A2\u0006\u0004\b4\u00105J\u0017\u00107\u001A\u00020\u000E2\u0006\u00106\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b7\u0010\u0014J\u000F\u00108\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b8\u0010 J\u000F\u00109\u001A\u00020\u000EH\u0014\u00A2\u0006\u0004\b9\u0010 J\u000F\u0010:\u001A\u00020\u000EH\u0014\u00A2\u0006\u0004\b:\u0010 J\u000F\u0010;\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b;\u0010 J\u0017\u0010=\u001A\u00020\u000E2\u0006\u0010<\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b=\u0010\u0014J\u0017\u0010>\u001A\u00020\u000E2\u0006\u0010<\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b>\u0010\u0014J\u0019\u0010A\u001A\u00020\u000E2\b\u0010@\u001A\u0004\u0018\u00010?H\u0002\u00A2\u0006\u0004\bA\u0010BJ\u001F\u0010E\u001A\u00020\u000E2\u0006\u0010C\u001A\u00020$2\u0006\u0010D\u001A\u00020$H\u0002\u00A2\u0006\u0004\bE\u0010FR\u0014\u0010G\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bI\u0010HR\u0014\u0010K\u001A\u00020J8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010N\u001A\u00020M8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010S\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bS\u0010RR\u0014\u0010U\u001A\u00020T8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010W\u001A\u00020T8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bW\u0010VR\u0014\u0010X\u001A\u00020T8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bX\u0010VR\u0014\u0010Y\u001A\u00020T8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bY\u0010VR\u0014\u0010[\u001A\u00020Z8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010]\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b]\u0010HR\u0014\u0010^\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b^\u0010RR\u0014\u0010_\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b_\u0010HR\u0014\u0010`\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b`\u0010RR\u0014\u0010a\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\ba\u0010HR\u0014\u0010b\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bb\u0010RR\u0014\u0010c\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bc\u0010RR\u0014\u0010d\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bd\u0010RR\u0018\u0010\r\u001A\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\r\u0010eR\u0018\u0010f\u001A\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0012\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0012\u0010hR\u0016\u00100\u001A\u00020\u00118\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b0\u0010hR\u0014\u0010k\u001A\u00020\u00118BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bi\u0010j\u00A8\u0006m"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVAdController;", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/tv/player/listener/AdLayoutListener;", "adLayoutListener", "Lkotlin/L;", "setAdLayoutListener", "(Lcom/kakao/tv/player/listener/AdLayoutListener;)V", "", "isFeedType", "setFeedType", "(Z)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "visible", "onStart", "onPause", "()V", "minimalize", "normalize", "fullScreen", "", "currentPosition", "bufferedPosition", "duration", "onChangedVideoProgress", "(JJJ)V", "isVisiblePopupButton", "onChangedVisiblePopupButton", "isVisibleCloseButton", "onChangedVisibleCloseButton", "isMute", "onChangedMute", "isVisibleMuteButton", "onChangedVisibleMuteButton", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "buttonData", "onChangedFullScreenButtonData", "(Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;)V", "withHide", "showControllerView", "showControllerViewImmidiately", "showControllerViewAnimation", "hideControllerViewAnimation", "hideControllerViewImmidiately", "withAnimation", "showBottomController", "hideBottomController", "Lcom/kakao/tv/ad/model/KTVAdControllerViewData;", "viewData", "setAdControllerViewData", "(Lcom/kakao/tv/ad/model/KTVAdControllerViewData;)V", "currentPositionMs", "durationMs", "updateSkipButton", "(JJ)V", "viewDim", "Landroid/view/View;", "containerTopButtons", "Lcom/kakao/tv/player/widget/PlayPauseView;", "buttonPlayPause", "Lcom/kakao/tv/player/widget/PlayPauseView;", "Landroid/widget/SeekBar;", "seekBar", "Landroid/widget/SeekBar;", "Landroid/widget/TextView;", "textCurrentTime", "Landroid/widget/TextView;", "textDuration", "Landroid/widget/ImageView;", "imageFull", "Landroid/widget/ImageView;", "imageClose", "imagePopup", "imageMute", "Landroid/widget/Space;", "spaceMute", "Landroid/widget/Space;", "buttonAdMore", "textAdMore", "buttonAdSkip", "textAdSkip", "containerAd", "textAdBanner", "textAdSequence", "textAdDescription", "Lcom/kakao/tv/player/listener/AdLayoutListener;", "currentViewData", "Lcom/kakao/tv/ad/model/KTVAdControllerViewData;", "Z", "getUseOnlySeekBarBottomController", "()Z", "useOnlySeekBarBottomController", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVAdController extends BaseKakaoTVController {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001A\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVAdController$Companion;", "", "()V", "NUMBER_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion;
    private static final Pattern NUMBER_PATTERN;
    private HashMap _$_findViewCache;
    private AdLayoutListener adLayoutListener;
    private final View buttonAdMore;
    private final View buttonAdSkip;
    private final PlayPauseView buttonPlayPause;
    private final View containerAd;
    private final View containerTopButtons;
    private KTVAdControllerViewData currentViewData;
    private final ImageView imageClose;
    private final ImageView imageFull;
    private final ImageView imageMute;
    private final ImageView imagePopup;
    private boolean isFeedType;
    private boolean isVisibleMuteButton;
    private final SeekBar seekBar;
    private final Space spaceMute;
    private final TextView textAdBanner;
    private final TextView textAdDescription;
    private final TextView textAdMore;
    private final TextView textAdSequence;
    private final TextView textAdSkip;
    private final TextView textCurrentTime;
    private final TextView textDuration;
    private final View viewDim;

    static {
        KakaoTVAdController.Companion = new Companion(null);
        KakaoTVAdController.NUMBER_PATTERN = Pattern.compile("[\\d]+");
    }

    public KakaoTVAdController(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public KakaoTVAdController(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0);
    }

    public KakaoTVAdController(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        View.inflate(context0, layout.ktv_player_ad_controller_layout, this);
        View view0 = this.findViewById(id.ktv_view_dim);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_view_dim)");
        this.viewDim = view0;
        View view1 = this.findViewById(id.ktv_container_top_buttons);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_container_top_buttons)");
        this.containerTopButtons = view1;
        View view2 = this.findViewById(id.ktv_button_play_pause);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.ktv_button_play_pause)");
        this.buttonPlayPause = (PlayPauseView)view2;
        KotlinUtils.clickWithDebounce$default(((PlayPauseView)view2), 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                KakaoTVAdController.access$getButtonPlayPause$p(KakaoTVAdController.this).showNextAnimation();
                if(KakaoTVAdController.access$getButtonPlayPause$p(KakaoTVAdController.this).isSelected()) {
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdController.access$getListener$p(KakaoTVAdController.this);
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.pause();
                    }
                    KakaoTVAdController.access$removeHideComponentsMessage(KakaoTVAdController.this);
                    return;
                }
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = KakaoTVAdController.access$getListener$p(KakaoTVAdController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener1.start();
                }
                KakaoTVAdController.access$sendHideComponentsMessage(KakaoTVAdController.this);
            }
        }, 1, null);
        View view3 = this.findViewById(id.text_monet_ad_desc);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.text_monet_ad_desc)");
        this.textAdDescription = (TextView)view3;
        View view4 = this.findViewById(id.seekbar_monet_ad_controller);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.seekbar_monet_ad_controller)");
        this.seekBar = (SeekBar)view4;
        View view5 = this.findViewById(id.ktv_text_current_time);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.ktv_text_current_time)");
        this.textCurrentTime = (TextView)view5;
        View view6 = this.findViewById(id.ktv_text_play_duration);
        A.checkNotNullExpressionValue(view6, "findViewById(R.id.ktv_text_play_duration)");
        this.textDuration = (TextView)view6;
        View view7 = this.findViewById(id.ktv_image_full);
        A.checkNotNullExpressionValue(view7, "findViewById(R.id.ktv_image_full)");
        this.imageFull = (ImageView)view7;
        KotlinUtils.clickWithDebounce$default(((ImageView)view7), 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdController.access$getListener$p(KakaoTVAdController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickFullscreen(!KakaoTVAdController.access$getImageFull$p(KakaoTVAdController.this).isSelected());
                }
            }
        }, 1, null);
        View view8 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view8, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view8;
        KotlinUtils.clickWithDebounce$default(((ImageView)view8), 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdController.access$getListener$p(KakaoTVAdController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickClose();
                }
            }
        }, 1, null);
        View view9 = this.findViewById(id.ktv_view_player_popup);
        A.checkNotNullExpressionValue(view9, "findViewById(R.id.ktv_view_player_popup)");
        this.imagePopup = (ImageView)view9;
        KotlinUtils.clickWithDebounce$default(((ImageView)view9), 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdController.access$getListener$p(KakaoTVAdController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPopupPlayer();
                }
            }
        }, 1, null);
        View view10 = this.findViewById(id.ktv_image_mute);
        A.checkNotNullExpressionValue(view10, "findViewById(R.id.ktv_image_mute)");
        this.imageMute = (ImageView)view10;
        KotlinUtils.clickWithDebounce$default(((ImageView)view10), 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdController.access$getListener$p(KakaoTVAdController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMute(!KakaoTVAdController.access$getImageMute$p(KakaoTVAdController.this).isSelected());
                }
            }
        }, 1, null);
        View view11 = this.findViewById(id.ktv_space_mute);
        A.checkNotNullExpressionValue(view11, "findViewById(R.id.ktv_space_mute)");
        this.spaceMute = (Space)view11;
        View view12 = this.findViewById(id.button_monet_ad_more);
        A.checkNotNullExpressionValue(view12, "findViewById(R.id.button_monet_ad_more)");
        this.buttonAdMore = view12;
        KotlinUtils.clickWithDebounce$default(view12, 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                AdLayoutListener adLayoutListener0 = KakaoTVAdController.access$getAdLayoutListener$p(KakaoTVAdController.this);
                if(adLayoutListener0 != null) {
                    KTVAdControllerViewData kTVAdControllerViewData0 = KakaoTVAdController.access$getCurrentViewData$p(KakaoTVAdController.this);
                    adLayoutListener0.onClickAdMore((kTVAdControllerViewData0 == null ? null : kTVAdControllerViewData0.getAdClickThroughUrl()));
                }
            }
        }, 1, null);
        View view13 = this.findViewById(id.text_ad_more);
        A.checkNotNullExpressionValue(view13, "findViewById(R.id.text_ad_more)");
        this.textAdMore = (TextView)view13;
        View view14 = this.findViewById(id.layout_monet_ad_skip);
        A.checkNotNullExpressionValue(view14, "findViewById(R.id.layout_monet_ad_skip)");
        this.buttonAdSkip = view14;
        KotlinUtils.clickWithDebounce$default(view14, 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                AdLayoutListener adLayoutListener0 = KakaoTVAdController.access$getAdLayoutListener$p(KakaoTVAdController.this);
                if(adLayoutListener0 != null) {
                    adLayoutListener0.onClickAdSkip();
                }
            }
        }, 1, null);
        View view15 = this.findViewById(id.text_monet_skip_timer);
        A.checkNotNullExpressionValue(view15, "findViewById(R.id.text_monet_skip_timer)");
        this.textAdSkip = (TextView)view15;
        View view16 = this.findViewById(id.layout_monet_ad_info);
        A.checkNotNullExpressionValue(view16, "findViewById(R.id.layout_monet_ad_info)");
        this.containerAd = view16;
        View view17 = this.findViewById(id.text_monet_banner);
        A.checkNotNullExpressionValue(view17, "findViewById(R.id.text_monet_banner)");
        this.textAdBanner = (TextView)view17;
        KotlinUtils.clickWithDebounce$default(((TextView)view17), 0L, new l() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                AdLayoutListener adLayoutListener0 = KakaoTVAdController.access$getAdLayoutListener$p(KakaoTVAdController.this);
                if(adLayoutListener0 != null) {
                    KTVAdControllerViewData kTVAdControllerViewData0 = KakaoTVAdController.access$getCurrentViewData$p(KakaoTVAdController.this);
                    adLayoutListener0.onClickAdTextBanner((kTVAdControllerViewData0 == null ? null : kTVAdControllerViewData0.getAdTextBannerClickThroughUrl()));
                }
            }
        }, 1, null);
        View view18 = this.findViewById(id.text_monet_ad_sequence);
        A.checkNotNullExpressionValue(view18, "findViewById(R.id.text_monet_ad_sequence)");
        this.textAdSequence = (TextView)view18;
        ((SeekBar)view4).setEnabled(false);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public View _$_findCachedViewById(int v) {
        if(this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view0 = (View)this._$_findViewCache.get(v);
        if(view0 == null) {
            view0 = this.findViewById(v);
            this._$_findViewCache.put(v, view0);
        }
        return view0;
    }

    public static final AdLayoutListener access$getAdLayoutListener$p(KakaoTVAdController kakaoTVAdController0) {
        return kakaoTVAdController0.adLayoutListener;
    }

    public static final PlayPauseView access$getButtonPlayPause$p(KakaoTVAdController kakaoTVAdController0) {
        return kakaoTVAdController0.buttonPlayPause;
    }

    public static final KTVAdControllerViewData access$getCurrentViewData$p(KakaoTVAdController kakaoTVAdController0) {
        return kakaoTVAdController0.currentViewData;
    }

    public static final ImageView access$getImageFull$p(KakaoTVAdController kakaoTVAdController0) {
        return kakaoTVAdController0.imageFull;
    }

    public static final ImageView access$getImageMute$p(KakaoTVAdController kakaoTVAdController0) {
        return kakaoTVAdController0.imageMute;
    }

    public static final OnKakaoTVPlayerControllerListener access$getListener$p(KakaoTVAdController kakaoTVAdController0) {
        return kakaoTVAdController0.getListener();
    }

    public static final void access$removeHideComponentsMessage(KakaoTVAdController kakaoTVAdController0) {
        kakaoTVAdController0.removeHideComponentsMessage();
    }

    public static final void access$sendHideComponentsMessage(KakaoTVAdController kakaoTVAdController0) {
        kakaoTVAdController0.sendHideComponentsMessage();
    }

    public static final void access$setAdLayoutListener$p(KakaoTVAdController kakaoTVAdController0, AdLayoutListener adLayoutListener0) {
        kakaoTVAdController0.adLayoutListener = adLayoutListener0;
    }

    public static final void access$setCurrentViewData$p(KakaoTVAdController kakaoTVAdController0, KTVAdControllerViewData kTVAdControllerViewData0) {
        kakaoTVAdController0.currentViewData = kTVAdControllerViewData0;
    }

    public static final void access$setListener$p(KakaoTVAdController kakaoTVAdController0, OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        kakaoTVAdController0.setListener(baseKakaoTVController$OnKakaoTVPlayerControllerListener0);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        KotlinUtils.visible(this);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public List getFadeInOutViewList() {
        return f0.listOf(this.containerTopButtons);
    }

    // 去混淆评级： 低(20)
    private final boolean getUseOnlySeekBarBottomController() {
        return this.currentViewData != null && this.currentViewData.getHasTextBanner();
    }

    private final void hideBottomController(boolean z) {
        if(!z || this.getUseOnlySeekBarBottomController()) {
            KotlinUtils.gone(this.textCurrentTime);
            KotlinUtils.gone(this.textDuration);
            KotlinUtils.gone(this.imageFull);
        }
        else {
            AnimationUtil.fadeOutView$default(this.textCurrentTime, 0L, null, 3, null);
            AnimationUtil.fadeOutView$default(this.textDuration, 0L, null, 3, null);
            if(this.isVisibleFullscreenButton()) {
                AnimationUtil.fadeOutView$default(this.imageFull, 0L, null, 3, null);
            }
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.seekBar.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ((e)viewGroup$LayoutParams0).height = this.getResources().getDimensionPixelOffset(dimen.kakaotv_ad_progress_height_hide);
        ((e)viewGroup$LayoutParams0).startToStart = 0;
        ((e)viewGroup$LayoutParams0).startToEnd = -1;
        ((e)viewGroup$LayoutParams0).endToEnd = 0;
        ((e)viewGroup$LayoutParams0).endToStart = -1;
        ((e)viewGroup$LayoutParams0).topToTop = -1;
        ((e)viewGroup$LayoutParams0).setMargins(0, 0, 0, 0);
        this.seekBar.setLayoutParams(((e)viewGroup$LayoutParams0));
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void hideControllerViewAnimation() {
        if(!this.isFeedType && !this.isMiniMode()) {
            super.hideControllerViewAnimation();
            if(this.isVisibleDimView()) {
                AnimationUtil.fadeOutView$default(this.viewDim, 0L, null, 3, null);
            }
            if(this.isVisiblePlayPauseButton()) {
                AnimationUtil.fadeOutView$default(this.buttonPlayPause, 0L, null, 3, null);
            }
            this.hideBottomController(true);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void hideControllerViewImmidiately() {
        if(!this.isFeedType && !this.isMiniMode()) {
            super.hideControllerViewImmidiately();
            KotlinUtils.gone(this.viewDim);
            KotlinUtils.gone(this.buttonPlayPause);
            this.hideBottomController(false);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        KotlinUtils.gone(this);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        KotlinUtils.visible(this);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedFullScreenButtonData(ButtonData kTVButtonMediator$ButtonData0) {
        A.checkNotNullParameter(kTVButtonMediator$ButtonData0, "buttonData");
        this.imageFull.setSelected(kTVButtonMediator$ButtonData0.isSelected());
        Context context0 = this.getContext();
        int v = this.imageFull.isSelected() ? string.content_description_normal_screen : string.content_description_full_screen;
        this.imageFull.setContentDescription(context0.getString(v));
        this.imageFull.setImageResource(kTVButtonMediator$ButtonData0.getImageResourceId());
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedMute(boolean z) {
        this.imageMute.setSelected(z);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVideoProgress(long v, long v1, long v2) {
        this.seekBar.setMax(((int)v2));
        this.seekBar.setSecondaryProgress(((int)v1));
        this.seekBar.setProgress(((int)v));
        String s = TimeUtil.timeToString(v, v2);
        this.textCurrentTime.setText(s);
        String s1 = TimeUtil.timeToString(v2);
        this.textDuration.setText(s1);
        this.updateSkipButton(v, v2);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleCloseButton(boolean z) {
        KotlinUtils.setVisible(this.imageClose, z);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleMuteButton(boolean z) {
        KotlinUtils.setVisible(this.imageMute, z);
        KotlinUtils.setVisible(this.spaceMute, z);
        this.isVisibleMuteButton = z;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisiblePopupButton(boolean z) {
        KotlinUtils.setVisible(this.imagePopup, z);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onPause() {
        if(this.isFeedType) {
            KotlinUtils.setVisible(this.buttonPlayPause, this.isVisiblePlayPauseButton());
            KotlinUtils.setVisible(this.viewDim, this.isVisibleDimView());
            KotlinUtils.gone(this.containerTopButtons);
            KotlinUtils.gone(this.imageMute);
            KotlinUtils.gone(this.spaceMute);
        }
        this.buttonPlayPause.setSelected(false);
        this.removeHideComponentsMessage();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onStart(boolean z) {
        if(this.isFeedType) {
            KotlinUtils.gone(this.buttonPlayPause);
            KotlinUtils.gone(this.viewDim);
            KotlinUtils.visible(this.containerTopButtons);
            KotlinUtils.setVisible(this.imageMute, this.isVisibleMuteButton);
            KotlinUtils.setVisible(this.spaceMute, this.isVisibleMuteButton);
        }
        this.buttonPlayPause.setSelected(true);
    }

    private final void setAdControllerViewData(KTVAdControllerViewData kTVAdControllerViewData0) {
        if(kTVAdControllerViewData0 != null) {
            this.currentViewData = kTVAdControllerViewData0;
            KotlinUtils.setVisible(this.buttonAdMore, kTVAdControllerViewData0.isVisibleAdMoreButton());
            KotlinUtils.setVisible(this.containerAd, kTVAdControllerViewData0.getAdStep() != 2);
            KotlinUtils.setVisible(this.textAdBanner, kTVAdControllerViewData0.getHasTextBanner());
            if(kTVAdControllerViewData0.getHasTextBanner()) {
                this.textAdBanner.setText(kTVAdControllerViewData0.getAdBannerText());
                KotlinUtils.gone(this.textAdDescription);
                KotlinUtils.gone(this.textAdSequence);
                return;
            }
            if(kTVAdControllerViewData0.getAdPodSize() > 1) {
                KotlinUtils.visible(this.textAdSequence);
                String s = this.getContext().getString(string.monet_ad_sequence_info, new Object[]{kTVAdControllerViewData0.getAdSequence(), kTVAdControllerViewData0.getAdPodSize()});
                this.textAdSequence.setText(s);
            }
            else {
                KotlinUtils.gone(this.textAdSequence);
            }
            TextView textView0 = this.textAdDescription;
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = textView0.getLayoutParams();
            if(!(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
                viewGroup$LayoutParams0 = null;
            }
            if(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0) != null) {
                ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin = kTVAdControllerViewData0.getAdPodSize() > 1 ? textView0.getResources().getDimensionPixelOffset(dimen.ad_with_pod_description_margin_start) : textView0.getResources().getDimensionPixelOffset(dimen.ad_description_margin_start);
                textView0.setLayoutParams(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
            }
            String s1 = kTVAdControllerViewData0.getAdSourceText();
            if(s1 != null && s1.length() != 0) {
                KotlinUtils.visible(this.textAdDescription);
                this.textAdDescription.setText(kTVAdControllerViewData0.getAdSourceText());
                return;
            }
            String s2 = kTVAdControllerViewData0.getAdvertiserInfo();
            if(s2 != null && s2.length() != 0) {
                KotlinUtils.visible(this.textAdDescription);
                this.textAdDescription.setText(kTVAdControllerViewData0.getAdvertiserInfo());
                return;
            }
            KotlinUtils.gone(this.textAdDescription);
        }
    }

    public final void setAdLayoutListener(AdLayoutListener adLayoutListener0) {
        A.checkNotNullParameter(adLayoutListener0, "adLayoutListener");
        this.adLayoutListener = adLayoutListener0;
    }

    public final void setFeedType(boolean z) {
        this.isFeedType = z;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void setPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        kakaoTVPlayerPresenter0.getAdControllerViewData$kakaotv_player_release().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVAdController.this = kakaoTVAdController0;
                super();
            }

            public final void onChanged(KTVAdControllerViewData kTVAdControllerViewData0) {
                if(kTVAdControllerViewData0 != null) {
                    KakaoTVAdController.this.setAdControllerViewData(kTVAdControllerViewData0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((KTVAdControllerViewData)object0));
            }
        });
        super.setPresenter(kakaoTVPlayerPresenter0);
    }

    private final void showBottomController(boolean z) {
        if(this.getUseOnlySeekBarBottomController()) {
            this.hideBottomController(false);
            return;
        }
        if(z) {
            AnimationUtil.fadeInView$default(this.textCurrentTime, 0L, null, 3, null);
            AnimationUtil.fadeInView$default(this.textDuration, 0L, null, 3, null);
            if(this.isVisibleFullscreenButton()) {
                AnimationUtil.fadeInView$default(this.imageFull, 0L, null, 3, null);
            }
        }
        else {
            KotlinUtils.visible(this.textCurrentTime);
            KotlinUtils.visible(this.textDuration);
            KotlinUtils.setVisible(this.imageFull, this.isVisibleFullscreenButton());
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.seekBar.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ((e)viewGroup$LayoutParams0).height = this.getResources().getDimensionPixelOffset(dimen.kakaotv_ad_progress_height_show);
        ((e)viewGroup$LayoutParams0).startToStart = -1;
        ((e)viewGroup$LayoutParams0).startToEnd = id.ktv_text_current_time;
        ((e)viewGroup$LayoutParams0).endToEnd = -1;
        ((e)viewGroup$LayoutParams0).endToStart = id.ktv_text_play_duration;
        ((e)viewGroup$LayoutParams0).topToTop = id.space_bottom_controller;
        int v = this.getResources().getDimensionPixelSize(dimen.kakaotv_ad_upper_seek_bar_horizontal_margin);
        ((e)viewGroup$LayoutParams0).setMargins(v, 0, v, 0);
        this.seekBar.setLayoutParams(((e)viewGroup$LayoutParams0));
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerView(boolean z) {
        if(!this.isFeedType && !this.isMiniMode()) {
            super.showControllerView(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerViewAnimation() {
        if(!this.isFeedType && !this.isMiniMode()) {
            super.showControllerViewAnimation();
            if(this.isVisibleDimView()) {
                AnimationUtil.fadeInView$default(this.viewDim, 0L, null, 3, null);
            }
            if(this.isVisiblePlayPauseButton()) {
                AnimationUtil.fadeInView$default(this.buttonPlayPause, 0L, null, 3, null);
            }
            this.showBottomController(true);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerViewImmidiately() {
        if(!this.isFeedType && !this.isMiniMode()) {
            super.showControllerViewImmidiately();
            KotlinUtils.setVisible(this.viewDim, this.isVisibleDimView());
            KotlinUtils.setVisible(this.buttonPlayPause, this.isVisiblePlayPauseButton());
            this.showBottomController(false);
        }
    }

    private final void updateSkipButton(long v, long v1) {
        int v7;
        int v6;
        String s1;
        KTVAdControllerViewData kTVAdControllerViewData0 = this.currentViewData;
        if(kTVAdControllerViewData0 != null) {
            int v2 = kTVAdControllerViewData0.getSkipOfDuration() > v1 ? ((int)(v1 / 1000L)) : ((int)(kTVAdControllerViewData0.getSkipOfDuration() / 1000L));
            boolean z = kTVAdControllerViewData0.getSkipOffsetSec() == 0 || v2 <= kTVAdControllerViewData0.getSkipOffsetSec();
            boolean z1 = !z && ((int)(v / 1000L)) >= kTVAdControllerViewData0.getSkipOffsetSec();
            Drawable drawable0 = z1 ? h.getDrawable(this.getContext(), drawable.ktv_img_ad_skip) : null;
            int v3 = z1 ? this.getResources().getDimensionPixelOffset(dimen.kakaotv_ad_skip_drawable_padding) : 0;
            int v4 = this.getResources().getDimensionPixelOffset((z1 ? dimen.kakaotv_ad_skip_text_size : dimen.kakaotv_ad_count_text_size));
            if(z) {
                String s = this.getResources().getString(string.monet_ad_remain_timer_suffix);
                A.checkNotNullExpressionValue(s, "resources.getString(R.st…t_ad_remain_timer_suffix)");
                s1 = j0.n(1, s, "java.lang.String.format(format, *args)", new Object[]{String.valueOf(Math.max(1, v2 - ((int)(v / 1000L))))});
            }
            else if(((int)(v / 1000L)) >= kTVAdControllerViewData0.getSkipOffsetSec()) {
                s1 = this.getResources().getString(string.kakaotv_skip);
                A.checkNotNullExpressionValue(s1, "resources.getString(R.string.kakaotv_skip)");
            }
            else {
                String s2 = this.getResources().getString(string.monet_ad_remain_timer_skip_suffix);
                A.checkNotNullExpressionValue(s2, "resources.getString(R.st…remain_timer_skip_suffix)");
                s1 = j0.n(1, s2, "java.lang.String.format(format, *args)", new Object[]{String.valueOf(Math.max(1, kTVAdControllerViewData0.getSkipOffsetSec() - ((int)(v / 1000L))))});
            }
            SpannableString spannableString0 = new SpannableString(s1);
            int v5 = s1.length();
            Matcher matcher0 = KakaoTVAdController.NUMBER_PATTERN.matcher(s1);
            if(matcher0.find()) {
                v6 = matcher0.start();
                v7 = matcher0.end();
            }
            else {
                v7 = v5;
                v6 = 0;
            }
            spannableString0.setSpan(new AbsoluteSizeSpan(this.getResources().getDimensionPixelSize(dimen.kakaotv_ad_count_text_size)), v6, v7, 33);
            spannableString0.setSpan(new StyleSpan(1), v6, v7, 33);
            spannableString0.setSpan(new ForegroundColorSpan(h.getColor(this.getContext(), color.monet_ad_FF4DBEFA)), v6, v7, 33);
            String s3 = z1 ? this.getContext().getString(string.kakaotv_skip) : this.textAdSkip.getText().toString();
            A.checkNotNullExpressionValue(s3, "if (canSkip) context.get…extAdSkip.text.toString()");
            int v8 = this.getResources().getDimensionPixelOffset((z1 ? dimen.kakaotv_ad_skip_width : dimen.kakaotv_ad_skip_timer_width));
            this.textAdSkip.setCompoundDrawablesWithIntrinsicBounds(null, null, drawable0, null);
            this.textAdSkip.setCompoundDrawablePadding(v3);
            this.textAdSkip.setTextSize(0, ((float)v4));
            this.textAdSkip.setText(spannableString0);
            this.buttonAdSkip.setEnabled(z1);
            String s4 = AccessibilityUtils.getAccessibilityButtonDescription(this.getContext(), s3);
            this.buttonAdSkip.setContentDescription(s4);
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.buttonAdSkip.getLayoutParams();
            if(viewGroup$LayoutParams0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            viewGroup$LayoutParams0.width = v8;
            this.buttonAdSkip.setLayoutParams(viewGroup$LayoutParams0);
        }
    }
}

