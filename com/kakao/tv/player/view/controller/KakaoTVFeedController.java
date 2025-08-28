package com.kakao.tv.player.view.controller;

import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Y;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.controller.base.BaseAdBannerController;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController.OnKakaoTVPlayerControllerListener;
import com.kakao.tv.player.view.viewmodels.KTVVideoRatingViewModel.ViewState;
import com.kakao.tv.player.widget.image.KTVImageView;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u001D\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\'\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\nB/\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\fJ\u0017\u0010\u000F\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000E0\rH\u0014\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0012\u001A\u00020\u0011H\u0014\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001A\u00020\u00132\u0006\u0010\u0016\u001A\u00020\u0011H\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0015J\u0011\u0010\u0018\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001A\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u001A\u0010\u0019J\u0011\u0010\u001B\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u001B\u0010\u0019J\u0011\u0010\u001C\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u001C\u0010\u0019J\u0011\u0010\u001D\u001A\u0004\u0018\u00010\u000EH\u0014\u00A2\u0006\u0004\b\u001D\u0010\u0019J\u0017\u0010 \u001A\u00020\u00132\u0006\u0010\u001F\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b \u0010!J\u000F\u0010\"\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b\"\u0010#J\u000F\u0010$\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b$\u0010#J\u000F\u0010%\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b%\u0010#J\u0017\u0010(\u001A\u00020\u00132\u0006\u0010\'\u001A\u00020&H\u0016\u00A2\u0006\u0004\b(\u0010)J\u000F\u0010*\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b*\u0010#J\u0017\u0010,\u001A\u00020\u00132\u0006\u0010+\u001A\u00020&H\u0014\u00A2\u0006\u0004\b,\u0010)J\u0017\u0010.\u001A\u00020\u00132\u0006\u0010-\u001A\u00020&H\u0014\u00A2\u0006\u0004\b.\u0010)J\u0017\u00100\u001A\u00020\u00132\u0006\u0010/\u001A\u00020&H\u0014\u00A2\u0006\u0004\b0\u0010)J\u0017\u00102\u001A\u00020\u00132\u0006\u00101\u001A\u00020&H\u0016\u00A2\u0006\u0004\b2\u0010)J\u0019\u00103\u001A\u00020\u00132\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0014\u00A2\u0006\u0004\b3\u0010\u0015J\u0017\u00104\u001A\u00020\u00132\u0006\u0010\'\u001A\u00020&H\u0014\u00A2\u0006\u0004\b4\u0010)J#\u00106\u001A\u00020\u00132\u0006\u0010\u0003\u001A\u00020\u00022\n\b\u0001\u00105\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b6\u0010\u0007R\u0018\u00107\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010:\u001A\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001A\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b<\u0010;R\u0018\u0010=\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b=\u00108R\u0018\u0010>\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b>\u00108R\u0018\u0010?\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b?\u00108R\u0018\u0010@\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b@\u00108R\u0018\u0010A\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bA\u00108R\u0018\u0010B\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bB\u00108R\u0018\u0010C\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bC\u00108R\u0018\u0010D\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bD\u00108R\u0018\u0010E\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bE\u00108R\u0018\u0010F\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bF\u00108R\u0018\u0010G\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bG\u00108R\u0018\u0010H\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bH\u00108R\u0018\u0010J\u001A\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0005\u001A\u00020\u00048\u0002@\u0002X\u0083\u000E\u00A2\u0006\u0006\n\u0004\b\u0005\u0010LR\u0016\u0010M\u001A\u00020&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001A\u00020&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bO\u0010N\u00A8\u0006P"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVFeedController;", "Lcom/kakao/tv/player/view/controller/base/BaseAdBannerController;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "", "text", "Lkotlin/L;", "onMidTextBanner", "(Ljava/lang/String;)V", "imageUrl", "onRemindBanner", "getRemindBannerView", "()Landroid/view/View;", "getRemindBannerContentView", "getMidTextBannerView", "getMidTextBannerContentView", "getMidTextBannerInfoView", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "minimalize", "()V", "normalize", "fullScreen", "", "visible", "onStart", "(Z)V", "onPause", "isMute", "onChangedMute", "isVisibleMuteButton", "onChangedVisibleMuteButton", "isVisiblePopupButton", "onChangedVisiblePopupButton", "withHide", "showControllerView", "onChangedActionButtonText", "onChangedActionButtonVisible", "resourceId", "init", "viewDim", "Landroid/view/View;", "Landroid/view/ViewGroup;", "layoutContainer", "Landroid/view/ViewGroup;", "containerTopButtons", "imageMute", "imagePlay", "imagePopup", "imageMidTextBannerClose", "imageRemindBannerClose", "imageRemindBanner", "layoutRemindBanner", "layoutRemindBannerContent", "textMidTextBanner", "layoutMidTextBanner", "layoutMidTextBannerContent", "layoutMidTextBannerInfo", "Landroid/widget/TextView;", "textActionButton", "Landroid/widget/TextView;", "I", "isVisiblePauseDim", "Z", "isVisibleRatingView", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class KakaoTVFeedController extends BaseAdBannerController {
    private HashMap _$_findViewCache;
    private ViewGroup containerTopButtons;
    private View imageMidTextBannerClose;
    private View imageMute;
    private View imagePlay;
    private View imagePopup;
    private View imageRemindBanner;
    private View imageRemindBannerClose;
    private boolean isVisiblePauseDim;
    private boolean isVisibleRatingView;
    private ViewGroup layoutContainer;
    private View layoutMidTextBanner;
    private View layoutMidTextBannerContent;
    private View layoutMidTextBannerInfo;
    private View layoutRemindBanner;
    private View layoutRemindBannerContent;
    private int layoutResourceId;
    private TextView textActionButton;
    private View textMidTextBanner;
    private View viewDim;

    public KakaoTVFeedController(Context context0) {
        this(context0, null, 2, null);
    }

    public KakaoTVFeedController(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, null, 4, null);
    }

    public KakaoTVFeedController(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVFeedController(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVFeedController(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVFeedController(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVFeedController(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVFeedController(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVFeedController(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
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

    public static final void access$setContainerTopButtons$p(KakaoTVFeedController kakaoTVFeedController0, ViewGroup viewGroup0) {
        kakaoTVFeedController0.containerTopButtons = viewGroup0;
    }

    public static final void access$setImageMute$p(KakaoTVFeedController kakaoTVFeedController0, View view0) {
        kakaoTVFeedController0.imageMute = view0;
    }

    public static final void access$setListener$p(KakaoTVFeedController kakaoTVFeedController0, OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        kakaoTVFeedController0.setListener(baseKakaoTVController$OnKakaoTVPlayerControllerListener0);
    }

    public static final void access$setVisiblePauseDim$p(KakaoTVFeedController kakaoTVFeedController0, boolean z) {
        kakaoTVFeedController0.isVisiblePauseDim = z;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public List getFadeInOutViewList() {
        return h0.emptyList();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getMidTextBannerContentView() {
        return this.layoutMidTextBannerContent;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getMidTextBannerInfoView() {
        return this.layoutMidTextBannerInfo;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getMidTextBannerView() {
        return this.layoutMidTextBanner;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getRemindBannerContentView() {
        return this.layoutRemindBannerContent;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public View getRemindBannerView() {
        return this.layoutRemindBanner;
    }

    private final void init(Context context0, Integer integer0) {
        int v = integer0 == null ? layout.ktv_player_controller_feed_layout : ((int)integer0);
        this.layoutResourceId = v;
        View.inflate(context0, v, this);
        this.viewDim = this.findViewById(id.ktv_view_dim);
        this.containerTopButtons = (ViewGroup)this.findViewById(id.ktv_container_top_buttons);
        View view0 = this.findViewById(id.ktv_player_cover_play_btn);
        this.imagePlay = view0;
        if(view0 != null) {
            KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickFeedPlay();
                    }
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener1.start();
                    }
                }
            }, 1, null);
        }
        View view1 = this.findViewById(id.ktv_image_mute);
        this.imageMute = view1;
        if(view1 != null) {
            KotlinUtils.clickWithDebounce$default(view1, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        View view1 = KakaoTVFeedController.this.imageMute;
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMute(view1 == null || !view1.isSelected());
                    }
                }
            }, 1, null);
        }
        this.layoutContainer = (ViewGroup)this.findViewById(id.ktv_layout_controller_container);
        View view2 = this.findViewById(id.ktv_view_player_popup);
        this.imagePopup = view2;
        if(view2 != null) {
            KotlinUtils.clickWithDebounce$default(view2, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPopupPlayer();
                    }
                }
            }, 1, null);
        }
        View view3 = this.findViewById(id.ktv_image_remind_banner);
        this.imageRemindBanner = view3;
        if(!(view3 instanceof KTVImageView)) {
            view3 = null;
        }
        if(((KTVImageView)view3) != null) {
            KotlinUtils.clickWithDebounce$default(((KTVImageView)view3), 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickRemindBanner();
                    }
                }
            }, 1, null);
            ((KTVImageView)view3).setResizeable(false);
        }
        this.layoutRemindBanner = this.findViewById(id.ktv_layout_remind_banner);
        this.layoutRemindBannerContent = this.findViewById(id.ktv_layout_remind_banner_content);
        View view4 = this.findViewById(id.ktv_image_remind_banner_close);
        this.imageRemindBannerClose = view4;
        if(view4 != null) {
            KotlinUtils.clickWithDebounce$default(view4, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVFeedController.this.onClickCloseRemindBanner();
                }
            }, 1, null);
        }
        this.layoutMidTextBanner = this.findViewById(id.ktv_layout_mid_text_banner);
        this.layoutMidTextBannerContent = this.findViewById(id.ktv_layout_mid_text_banner_content);
        View view5 = this.findViewById(id.ktv_text_banner);
        this.textMidTextBanner = view5;
        if(view5 != null) {
            KotlinUtils.clickWithDebounce$default(view5, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMidTextBanner();
                    }
                }
            }, 1, null);
        }
        View view6 = this.findViewById(id.ktv_image_mid_text_banner_close);
        this.imageMidTextBannerClose = view6;
        if(view6 != null) {
            KotlinUtils.clickWithDebounce$default(view6, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVFeedController.this.onClickCloseMidTextBanner();
                }
            }, 1, null);
        }
        View view7 = this.findViewById(id.ktv_layout_mid_text_banner_info);
        this.layoutMidTextBannerInfo = view7;
        if(view7 != null) {
            KotlinUtils.clickWithDebounce$default(view7, 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVFeedController.this.onClickOpenMidTextBanner();
                }
            }, 1, null);
        }
        View view8 = this.findViewById(id.ktv_text_action_button);
        this.textActionButton = (TextView)view8;
        if(((TextView)view8) != null) {
            KotlinUtils.clickWithDebounce$default(((TextView)view8), 0L, new l() {
                {
                    KakaoTVFeedController.this = kakaoTVFeedController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVFeedController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickActionButton();
                    }
                }
            }, 1, null);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        ViewGroup viewGroup0 = this.layoutContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(8);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        ViewGroup viewGroup0 = this.layoutContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(0);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedActionButtonText(String s) {
        TextView textView0 = this.textActionButton;
        if(textView0 != null) {
            textView0.setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedActionButtonVisible(boolean z) {
        KotlinUtils.setVisible(this.textActionButton, z);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedMute(boolean z) {
        View view0 = this.imageMute;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleMuteButton(boolean z) {
        View view0 = this.imageMute;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisiblePopupButton(boolean z) {
        View view0 = this.imagePopup;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void onMidTextBanner(String s) {
        A.checkNotNullParameter(s, "text");
        View view0 = this.textMidTextBanner instanceof TextView ? this.textMidTextBanner : null;
        if(((TextView)view0) != null) {
            ((TextView)view0).setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onPause() {
        this.isVisiblePauseDim = true;
        View view0 = this.viewDim;
        boolean z = false;
        if(view0 != null) {
            view0.setVisibility(0);
        }
        View view1 = this.imagePlay;
        if(view1 != null) {
            view1.setVisibility(0);
        }
        ViewGroup viewGroup0 = this.containerTopButtons;
        if(viewGroup0 != null) {
            if(!this.isVisiblePauseDim && !this.isVisibleRatingView) {
                z = true;
            }
            KotlinUtils.setVisible(viewGroup0, z);
        }
        this.hideControllerViewImmidiately();
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onControllerVisibleChange(true);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void onRemindBanner(String s) {
        A.checkNotNullParameter(s, "imageUrl");
        View view0 = this.imageRemindBanner instanceof KTVImageView ? this.imageRemindBanner : null;
        if(((KTVImageView)view0) != null) {
            KTVImageView.loadImage$default(((KTVImageView)view0), s, false, null, 6, null);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onStart(boolean z) {
        this.isVisiblePauseDim = false;
        View view0 = this.viewDim;
        if(view0 != null) {
            view0.setVisibility(8);
        }
        View view1 = this.imagePlay;
        if(view1 != null) {
            view1.setVisibility(8);
        }
        ViewGroup viewGroup0 = this.containerTopButtons;
        if(viewGroup0 != null) {
            KotlinUtils.setVisible(viewGroup0, !this.isVisiblePauseDim && !this.isVisibleRatingView);
        }
        this.hideControllerViewImmidiately();
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onControllerVisibleChange(false);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseAdBannerController
    public void setPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        super.setPresenter(kakaoTVPlayerPresenter0);
        kakaoTVPlayerPresenter0.getRatingViewModel$kakaotv_player_release().getViewState().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVFeedController.this = kakaoTVFeedController0;
                super();
            }

            public final void onChanged(ViewState kTVVideoRatingViewModel$ViewState0) {
                boolean z = false;
                KakaoTVFeedController.this.isVisibleRatingView = kTVVideoRatingViewModel$ViewState0 == ViewState.SHOW;
                ViewGroup viewGroup0 = KakaoTVFeedController.this.containerTopButtons;
                if(viewGroup0 != null) {
                    if(!KakaoTVFeedController.this.isVisiblePauseDim && !KakaoTVFeedController.this.isVisibleRatingView) {
                        z = true;
                    }
                    KotlinUtils.setVisible(viewGroup0, z);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ViewState)object0));
            }
        });
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerView(boolean z) {
        View view0 = this.imagePlay;
        if(view0 != null) {
            view0.setContentDescription(this.getContext().getString(string.content_description_start));
        }
    }
}

