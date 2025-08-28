package com.kakao.tv.player.view.controller;

import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.lifecycle.Y;
import com.kakao.tv.player.R.drawable;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.models.metadata.LiveMetaData;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.button.KTVButtonMediator.ButtonData;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController.OnKakaoTVPlayerControllerListener;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController;
import com.kakao.tv.player.view.viewmodels.KTVControllerViewModel;
import com.kakao.tv.player.widget.PlayPauseView;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001D\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001jB\u001D\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\'\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\nB/\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\fJ\u0017\u0010\u000F\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000E0\rH\u0014\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0012\u001A\u00020\u0011H\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u000F\u0010\u0018\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0017J\u000F\u0010\u0019\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001C\u001A\u00020\u00132\u0006\u0010\u001B\u001A\u00020\u001AH\u0014\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0017\u0010 \u001A\u00020\u00132\u0006\u0010\u001F\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b \u0010!J\u000F\u0010\"\u001A\u00020\u0013H\u0016\u00A2\u0006\u0004\b\"\u0010\u0017J\u0017\u0010%\u001A\u00020\u00132\u0006\u0010$\u001A\u00020#H\u0014\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010(\u001A\u00020\u00132\u0006\u0010\'\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b(\u0010!J\u0017\u0010*\u001A\u00020\u00132\u0006\u0010)\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b*\u0010!J\u0017\u0010-\u001A\u00020\u00132\u0006\u0010,\u001A\u00020+H\u0014\u00A2\u0006\u0004\b-\u0010.J\u0015\u00101\u001A\u00020\u00132\u0006\u00100\u001A\u00020/\u00A2\u0006\u0004\b1\u00102J\u0017\u00104\u001A\u00020\u00132\u0006\u00103\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b4\u0010!J\u0017\u00105\u001A\u00020\u00132\u0006\u0010\u001F\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b5\u0010!J\u0017\u00107\u001A\u00020\u00132\u0006\u00106\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b7\u0010!J\u0017\u00109\u001A\u00020\u00132\u0006\u00108\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b9\u0010!J\u0017\u0010;\u001A\u00020\u00132\u0006\u0010:\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b;\u0010!J\u0017\u0010=\u001A\u00020\u00132\u0006\u0010<\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b=\u0010!J\u0017\u0010?\u001A\u00020\u00132\u0006\u0010>\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b?\u0010!J\u0019\u0010A\u001A\u00020\u00132\b\u0010@\u001A\u0004\u0018\u00010#H\u0014\u00A2\u0006\u0004\bA\u0010&J\u0017\u0010B\u001A\u00020\u00132\u0006\u0010\u001F\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\bB\u0010!J#\u0010D\u001A\u00020\u00132\u0006\u0010\u0003\u001A\u00020\u00022\n\b\u0001\u0010C\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\bD\u0010\u0007J\u0017\u0010F\u001A\u00020\u00132\u0006\u0010E\u001A\u00020\u001EH\u0002\u00A2\u0006\u0004\bF\u0010!J\u0017\u0010H\u001A\u00020\u00132\u0006\u0010G\u001A\u00020#H\u0002\u00A2\u0006\u0004\bH\u0010&J\u000F\u0010I\u001A\u00020\u0013H\u0002\u00A2\u0006\u0004\bI\u0010\u0017J\u0017\u0010K\u001A\u00020\u00132\u0006\u0010J\u001A\u00020\u0004H\u0002\u00A2\u0006\u0004\bK\u0010LR\u0018\u0010N\u001A\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010P\u001A\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bP\u0010OR\u0018\u0010Q\u001A\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bQ\u0010OR\u0018\u0010R\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bT\u0010SR\u0018\u0010V\u001A\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010X\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bX\u0010SR\u0018\u0010Y\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bY\u0010SR\u0018\u0010Z\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bZ\u0010SR\u0018\u0010[\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b[\u0010SR\u0018\u0010]\u001A\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b_\u0010SR\u0018\u0010`\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b`\u0010SR\u0018\u0010a\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\ba\u0010SR\u0018\u0010b\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bb\u0010SR\u0018\u0010c\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bc\u0010SR\u0018\u0010d\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bd\u0010SR\u0018\u0010f\u001A\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bf\u0010gR\u0018\u00100\u001A\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b0\u0010hR\u0016\u0010\u0005\u001A\u00020\u00048\u0002@\u0002X\u0083\u000E\u00A2\u0006\u0006\n\u0004\b\u0005\u0010i\u00A8\u0006k"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVLiveController;", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "Lkotlin/L;", "setPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "minimalize", "()V", "normalize", "fullScreen", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "visible", "onStart", "(Z)V", "onPause", "", "title", "onChangedTitle", "(Ljava/lang/String;)V", "isMute", "onChangedMute", "isVisibleMuteButton", "onChangedVisibleMuteButton", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "buttonData", "onChangedFullScreenButtonData", "(Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;)V", "Lcom/kakao/tv/player/view/controller/KakaoTVLiveController$OnLiveControllerListener;", "liveListener", "setOnLiveControllerListener", "(Lcom/kakao/tv/player/view/controller/KakaoTVLiveController$OnLiveControllerListener;)V", "withHide", "showControllerView", "setVisibleFullScreenButton", "isPlusFriend", "onChangedPlusFriend", "isVisiblePlusFriendButton", "onChangedVisiblePlusFriendButton", "isVisiblePopupButton", "onChangedVisiblePopupButton", "isVisibleCloseButton", "onChangedVisibleCloseButton", "isFitMode", "onChangedFitModeState", "text", "onChangedActionButtonText", "onChangedActionButtonVisible", "resourceId", "init", "isTough", "onChangedAge19", "ccuCount", "onChangedCount", "onPlayPauseButtonDescription", "orientation", "updateAspectRatioImage", "(I)V", "Landroid/view/ViewGroup;", "layoutControllerContainer", "Landroid/view/ViewGroup;", "topControllerView", "bottomControllerView", "viewDim", "Landroid/view/View;", "buttonPlayPause", "Landroid/widget/ImageView;", "imageFull", "Landroid/widget/ImageView;", "imageClose", "imageMore", "imagePlusFriend", "imageMute", "Landroid/widget/Space;", "spaceMute", "Landroid/widget/Space;", "imagePopup", "imageAspectRatio", "imageHD", "textTough", "textTitle", "textViewCount", "Landroid/widget/TextView;", "textActionButton", "Landroid/widget/TextView;", "Lcom/kakao/tv/player/view/controller/KakaoTVLiveController$OnLiveControllerListener;", "I", "OnLiveControllerListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class KakaoTVLiveController extends BaseKakaoTVController {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVLiveController$OnLiveControllerListener;", "", "Lkotlin/L;", "onClickHDButton", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnLiveControllerListener {
        void onClickHDButton();
    }

    private HashMap _$_findViewCache;
    private ViewGroup bottomControllerView;
    private View buttonPlayPause;
    private View imageAspectRatio;
    private View imageClose;
    private ImageView imageFull;
    private View imageHD;
    private View imageMore;
    private View imageMute;
    private View imagePlusFriend;
    private View imagePopup;
    private ViewGroup layoutControllerContainer;
    private int layoutResourceId;
    private OnLiveControllerListener liveListener;
    private Space spaceMute;
    private TextView textActionButton;
    private View textTitle;
    private View textTough;
    private View textViewCount;
    private ViewGroup topControllerView;
    private View viewDim;

    public KakaoTVLiveController(Context context0) {
        this(context0, null, 2, null);
    }

    public KakaoTVLiveController(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, null, 4, null);
    }

    public KakaoTVLiveController(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVLiveController(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVLiveController(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVLiveController(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVLiveController(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVLiveController(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVLiveController(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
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

    public static final void access$setButtonPlayPause$p(KakaoTVLiveController kakaoTVLiveController0, View view0) {
        kakaoTVLiveController0.buttonPlayPause = view0;
    }

    public static final void access$setImageFull$p(KakaoTVLiveController kakaoTVLiveController0, ImageView imageView0) {
        kakaoTVLiveController0.imageFull = imageView0;
    }

    public static final void access$setImageMute$p(KakaoTVLiveController kakaoTVLiveController0, View view0) {
        kakaoTVLiveController0.imageMute = view0;
    }

    public static final void access$setListener$p(KakaoTVLiveController kakaoTVLiveController0, OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        kakaoTVLiveController0.setListener(baseKakaoTVController$OnKakaoTVPlayerControllerListener0);
    }

    public static final void access$setLiveListener$p(KakaoTVLiveController kakaoTVLiveController0, OnLiveControllerListener kakaoTVLiveController$OnLiveControllerListener0) {
        kakaoTVLiveController0.liveListener = kakaoTVLiveController$OnLiveControllerListener0;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        ViewGroup viewGroup0 = this.layoutControllerContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(0);
        }
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setVisibility(0);
        }
        Resources resources0 = this.getResources();
        A.checkNotNullExpressionValue(resources0, "resources");
        this.updateAspectRatioImage(resources0.getConfiguration().orientation);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public List getFadeInOutViewList() {
        return h0.listOf(new View[]{this.topControllerView, this.bottomControllerView, this.buttonPlayPause, this.viewDim});
    }

    private final void init(Context context0, Integer integer0) {
        int v = integer0 == null ? layout.ktv_player_controller_live_layout : ((int)integer0);
        this.layoutResourceId = v;
        View.inflate(context0, v, this);
        this.layoutControllerContainer = (ViewGroup)this.findViewById(id.ktv_layout_controller_container);
        this.viewDim = this.findViewById(id.ktv_view_dim);
        View view0 = this.findViewById(id.ktv_button_play_pause);
        this.buttonPlayPause = view0;
        if(view0 != null) {
            KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    View view1 = KakaoTVLiveController.this.buttonPlayPause instanceof PlayPauseView ? KakaoTVLiveController.this.buttonPlayPause : null;
                    if(((PlayPauseView)view1) != null) {
                        ((PlayPauseView)view1).showNextAnimation();
                    }
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null && baseKakaoTVController$OnKakaoTVPlayerControllerListener0.isPlaying()) {
                        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = KakaoTVLiveController.this.getListener();
                        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
                            baseKakaoTVController$OnKakaoTVPlayerControllerListener1.pause();
                        }
                        KakaoTVLiveController.this.removeHideComponentsMessage();
                        return;
                    }
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener2 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener2 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener2.start();
                    }
                    KakaoTVLiveController.this.sendHideComponentsMessage();
                }
            }, 1, null);
        }
        View view1 = this.findViewById(id.ktv_image_full);
        this.imageFull = (ImageView)view1;
        if(((ImageView)view1) != null) {
            KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    ImageView imageView0 = KakaoTVLiveController.this.imageFull;
                    boolean z = false;
                    if(imageView0 != null) {
                        ImageView imageView1 = KakaoTVLiveController.this.imageFull;
                        imageView0.setSelected(imageView1 == null || !imageView1.isSelected());
                    }
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        ImageView imageView2 = KakaoTVLiveController.this.imageFull;
                        if(imageView2 != null && imageView2.isSelected()) {
                            z = true;
                        }
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickFullscreen(z);
                    }
                    KakaoTVLiveController.this.showControllerView();
                }
            }, 1, null);
        }
        this.topControllerView = (ViewGroup)this.findViewById(id.ktv_layout_top_controller);
        this.bottomControllerView = (ViewGroup)this.findViewById(id.ktv_layout_bottom_controller);
        View view2 = this.findViewById(id.ktv_image_close);
        this.imageClose = view2;
        if(view2 != null) {
            KotlinUtils.clickWithDebounce$default(view2, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickClose();
                    }
                }
            }, 1, null);
        }
        View view3 = this.findViewById(id.ktv_image_more);
        this.imageMore = view3;
        if(view3 != null) {
            KotlinUtils.clickWithDebounce$default(view3, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    KakaoTVLiveController.this.hideControllerView();
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMore();
                    }
                }
            }, 1, null);
        }
        View view4 = this.findViewById(id.ktv_image_plus_friend);
        this.imagePlusFriend = view4;
        if(view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.imagePlusFriend;
        if(view5 != null) {
            KotlinUtils.clickWithDebounce$default(view5, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPlusFriend();
                    }
                }
            }, 1, null);
        }
        View view6 = this.findViewById(id.ktv_image_mute);
        this.imageMute = view6;
        if(view6 != null) {
            KotlinUtils.clickWithDebounce$default(view6, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        View view1 = KakaoTVLiveController.this.imageMute;
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickMute(view1 == null || !view1.isSelected());
                    }
                }
            }, 1, null);
        }
        this.spaceMute = (Space)this.findViewById(id.ktv_space_mute);
        View view7 = this.findViewById(id.ktv_view_player_popup);
        this.imagePopup = view7;
        if(view7 != null) {
            KotlinUtils.clickWithDebounce$default(view7, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPopupPlayer();
                    }
                }
            }, 1, null);
        }
        View view8 = this.findViewById(id.ktv_image_aspect_ratio);
        this.imageAspectRatio = view8;
        if(view8 != null) {
            KotlinUtils.clickWithDebounce$default(view8, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickZoomModeButton(!view0.isSelected());
                    }
                    KakaoTVLiveController.this.showControllerView();
                }
            }, 1, null);
        }
        View view9 = this.findViewById(id.ktv_image_hd);
        this.imageHD = view9;
        if(view9 != null) {
            KotlinUtils.clickWithDebounce$default(view9, 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnLiveControllerListener kakaoTVLiveController$OnLiveControllerListener0 = KakaoTVLiveController.this.liveListener;
                    if(kakaoTVLiveController$OnLiveControllerListener0 != null) {
                        kakaoTVLiveController$OnLiveControllerListener0.onClickHDButton();
                    }
                }
            }, 1, null);
        }
        this.textTough = this.findViewById(id.ktv_text_tough);
        this.textTitle = this.findViewById(id.ktv_text_title);
        this.textViewCount = this.findViewById(id.ktv_text_view_count);
        View view10 = this.findViewById(id.ktv_text_action_button);
        this.textActionButton = (TextView)view10;
        if(((TextView)view10) != null) {
            KotlinUtils.clickWithDebounce$default(((TextView)view10), 0L, new l() {
                {
                    KakaoTVLiveController.this = kakaoTVLiveController0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVLiveController.this.getListener();
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickActionButton();
                    }
                }
            }, 1, null);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        ImageView imageView0 = this.imageFull;
        if(imageView0 != null) {
            imageView0.setSelected(false);
        }
        ViewGroup viewGroup0 = this.layoutControllerContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(8);
        }
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setVisibility(8);
        }
        this.hideControllerViewImmidiately();
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        ViewGroup viewGroup0 = this.layoutControllerContainer;
        if(viewGroup0 != null) {
            viewGroup0.setVisibility(0);
        }
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setVisibility(8);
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

    private final void onChangedAge19(boolean z) {
        View view0 = this.textTough;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, z);
        }
    }

    private final void onChangedCount(String s) {
        View view0 = this.textViewCount instanceof TextView ? this.textViewCount : null;
        if(((TextView)view0) != null) {
            KotlinUtils.setVisible(((TextView)view0), s.length() > 0);
            if(KotlinUtils.isNumeric(s)) {
                ((TextView)view0).setText(NumberFormat.getNumberInstance().format(Long.parseLong(s)));
                return;
            }
            ((TextView)view0).setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedFitModeState(boolean z) {
        View view0 = this.imageAspectRatio;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedFullScreenButtonData(ButtonData kTVButtonMediator$ButtonData0) {
        A.checkNotNullParameter(kTVButtonMediator$ButtonData0, "buttonData");
        ImageView imageView0 = this.imageFull;
        if(imageView0 != null) {
            imageView0.setSelected(kTVButtonMediator$ButtonData0.isSelected());
        }
        ImageView imageView1 = this.imageFull;
        if(imageView1 != null) {
            imageView1.setContentDescription(this.getContext().getString((this.isSelected() ? string.content_description_normal_screen : string.content_description_full_screen)));
        }
        ImageView imageView2 = this.imageFull;
        if(imageView2 != null) {
            imageView2.setImageResource(kTVButtonMediator$ButtonData0.getImageResourceId());
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedMute(boolean z) {
        View view0 = this.imageMute;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedPlusFriend(boolean z) {
        View view0 = this.imagePlusFriend;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedTitle(String s) {
        A.checkNotNullParameter(s, "title");
        View view0 = this.textTitle instanceof TextView ? this.textTitle : null;
        if(((TextView)view0) != null) {
            KotlinUtils.setVisible(((TextView)view0), s.length() > 0);
            ((TextView)view0).setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleCloseButton(boolean z) {
        View view0 = this.imageClose;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleMuteButton(boolean z) {
        int v = 0;
        if(z) {
            this.setVisibility(0);
            this.hideControllerViewImmidiately();
        }
        View view0 = this.imageMute;
        if(view0 != null) {
            view0.setVisibility((z ? 0 : 8));
        }
        Space space0 = this.spaceMute;
        if(space0 != null) {
            if(!z) {
                v = 8;
            }
            space0.setVisibility(v);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisiblePlusFriendButton(boolean z) {
        View view0 = this.imagePlusFriend;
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

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.updateAspectRatioImage(configuration0.orientation);
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onPause() {
        View view0 = this.buttonPlayPause;
        if(view0 != null) {
            view0.setSelected(false);
        }
        this.onPlayPauseButtonDescription();
        this.removeHideComponentsMessage();
    }

    private final void onPlayPauseButtonDescription() {
        View view0 = this.buttonPlayPause;
        if(view0 != null) {
            view0.setContentDescription((view0.isSelected() ? this.getContext().getString(string.content_description_pause) : this.getContext().getString(string.content_description_start)));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onStart(boolean z) {
        View view0 = this.buttonPlayPause;
        if(view0 != null) {
            view0.setSelected(true);
        }
        this.onPlayPauseButtonDescription();
    }

    public final void setOnLiveControllerListener(OnLiveControllerListener kakaoTVLiveController$OnLiveControllerListener0) {
        A.checkNotNullParameter(kakaoTVLiveController$OnLiveControllerListener0, "liveListener");
        this.liveListener = kakaoTVLiveController$OnLiveControllerListener0;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void setPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        super.setPresenter(kakaoTVPlayerPresenter0);
        KTVControllerViewModel kTVControllerViewModel0 = kakaoTVPlayerPresenter0.getControllerViewModel();
        kTVControllerViewModel0.getLiveMetadata().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVLiveController.this = kakaoTVLiveController0;
                super();
            }

            public final void onChanged(LiveMetaData liveMetaData0) {
                if(liveMetaData0 != null) {
                    KakaoTVLiveController kakaoTVLiveController0 = KakaoTVLiveController.this;
                    String s = liveMetaData0.getCcuCount();
                    String s1 = "";
                    if(s == null) {
                        s = "";
                    }
                    kakaoTVLiveController0.onChangedCount(s);
                    KakaoTVLiveController kakaoTVLiveController1 = KakaoTVLiveController.this;
                    String s2 = liveMetaData0.getTitle();
                    if(s2 != null) {
                        s1 = s2;
                    }
                    kakaoTVLiveController1.onChangedTitle(s1);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((LiveMetaData)object0));
            }
        });
        kTVControllerViewModel0.isTough().observe(this.getLifecycleOwner(), new Y() {
            {
                KakaoTVLiveController.this = kakaoTVLiveController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    KakaoTVLiveController.this.onChangedAge19(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void setVisibleFullScreenButton(boolean z) {
        ImageView imageView0 = this.imageFull;
        if(imageView0 != null) {
            imageView0.setVisibility((z ? 0 : 8));
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerView(boolean z) {
        super.showControllerView(z);
        this.onPlayPauseButtonDescription();
    }

    private final void updateAspectRatioImage(int v) {
        View view0 = this.imageAspectRatio instanceof ImageView ? this.imageAspectRatio : null;
        if(((ImageView)view0) != null) {
            if(v == 2) {
                ((ImageView)view0).setImageResource(drawable.ktv_selector_image_expand_land);
                return;
            }
            ((ImageView)view0).setImageResource(drawable.ktv_selector_image_expand_port);
        }
    }
}

