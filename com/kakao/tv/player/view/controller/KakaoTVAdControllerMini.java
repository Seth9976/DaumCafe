package com.kakao.tv.player.view.controller;

import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.listener.AdLayoutListener;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController.OnKakaoTVPlayerControllerListener;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController;
import com.kakao.tv.player.widget.PlayPauseView;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\u000BJ\u0015\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001A\u00020\u000E2\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u000F\u0010\u0019\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001B\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001AJ\u000F\u0010\u001C\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001AJ\u000F\u0010\u001D\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001AJ\'\u0010\"\u001A\u00020\u000E2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u001E2\u0006\u0010!\u001A\u00020\u001EH\u0014\u00A2\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001A\u00020\u000E2\u0006\u0010$\u001A\u00020\u0015H\u0014\u00A2\u0006\u0004\b%\u0010\u0018J\u0017\u0010\'\u001A\u00020\u000E2\u0006\u0010&\u001A\u00020\u0015H\u0014\u00A2\u0006\u0004\b\'\u0010\u0018J\u0017\u0010)\u001A\u00020\u000E2\u0006\u0010(\u001A\u00020\u0015H\u0014\u00A2\u0006\u0004\b)\u0010\u0018J\u0017\u0010+\u001A\u00020\u000E2\u0006\u0010*\u001A\u00020\u0015H\u0014\u00A2\u0006\u0004\b+\u0010\u0018J\u000F\u0010,\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b,\u0010\u001AJ\u000F\u0010-\u001A\u00020\u000EH\u0014\u00A2\u0006\u0004\b-\u0010\u001AJ\u000F\u0010.\u001A\u00020\u000EH\u0014\u00A2\u0006\u0004\b.\u0010\u001AJ\u000F\u0010/\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b/\u0010\u001AR\u0018\u00100\u001A\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001A\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b3\u00104R\u0018\u00106\u001A\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001A\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b8\u00107R\u0018\u0010\r\u001A\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\r\u00109\u00A8\u0006:"}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTVAdControllerMini;", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/tv/player/listener/AdLayoutListener;", "adLayoutListener", "Lkotlin/L;", "setAdLayoutListener", "(Lcom/kakao/tv/player/listener/AdLayoutListener;)V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "", "visible", "onStart", "(Z)V", "onPause", "()V", "minimalize", "normalize", "fullScreen", "", "currentPosition", "bufferedPosition", "duration", "onChangedVideoProgress", "(JJJ)V", "isVisiblePopupButton", "onChangedVisiblePopupButton", "isVisibleCloseButton", "onChangedVisibleCloseButton", "isMute", "onChangedMute", "isVisibleMuteButton", "onChangedVisibleMuteButton", "showControllerViewImmidiately", "showControllerViewAnimation", "hideControllerViewAnimation", "hideControllerViewImmidiately", "viewDim", "Landroid/view/View;", "Lcom/kakao/tv/player/widget/PlayPauseView;", "buttonPlayPause", "Lcom/kakao/tv/player/widget/PlayPauseView;", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "imageRestore", "Lcom/kakao/tv/player/listener/AdLayoutListener;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVAdControllerMini extends BaseKakaoTVController {
    private HashMap _$_findViewCache;
    private AdLayoutListener adLayoutListener;
    private PlayPauseView buttonPlayPause;
    private ImageView imageClose;
    private ImageView imageRestore;
    private View viewDim;

    public KakaoTVAdControllerMini(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public KakaoTVAdControllerMini(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0);
    }

    public KakaoTVAdControllerMini(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        View.inflate(context0, layout.ktv_player_mini_ad_controller_layout, this);
        this.viewDim = this.findViewById(id.ktv_view_dim);
        View view0 = this.findViewById(id.ktv_button_play_pause);
        this.buttonPlayPause = (PlayPauseView)view0;
        KotlinUtils.clickWithDebounce$default(((PlayPauseView)view0), 0L, new l() {
            {
                KakaoTVAdControllerMini.this = kakaoTVAdControllerMini0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                PlayPauseView playPauseView0 = KakaoTVAdControllerMini.access$getButtonPlayPause$p(KakaoTVAdControllerMini.this);
                if(playPauseView0 != null) {
                    playPauseView0.showNextAnimation();
                }
                PlayPauseView playPauseView1 = KakaoTVAdControllerMini.access$getButtonPlayPause$p(KakaoTVAdControllerMini.this);
                if(playPauseView1 != null && playPauseView1.isSelected()) {
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdControllerMini.access$getListener$p(KakaoTVAdControllerMini.this);
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener0.pause();
                    }
                    KakaoTVAdControllerMini.access$removeHideComponentsMessage(KakaoTVAdControllerMini.this);
                    return;
                }
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = KakaoTVAdControllerMini.access$getListener$p(KakaoTVAdControllerMini.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener1.start();
                }
                KakaoTVAdControllerMini.access$sendHideComponentsMessage(KakaoTVAdControllerMini.this);
            }
        }, 1, null);
        View view1 = this.findViewById(id.ktv_image_close);
        this.imageClose = (ImageView)view1;
        KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
            {
                KakaoTVAdControllerMini.this = kakaoTVAdControllerMini0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdControllerMini.access$getListener$p(KakaoTVAdControllerMini.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickClose();
                }
            }
        }, 1, null);
        View view2 = this.findViewById(id.ktv_image_restore);
        this.imageRestore = (ImageView)view2;
        KotlinUtils.clickWithDebounce$default(((ImageView)view2), 0L, new l() {
            {
                KakaoTVAdControllerMini.this = kakaoTVAdControllerMini0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTVAdControllerMini.access$getListener$p(KakaoTVAdControllerMini.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickRestore();
                }
            }
        }, 1, null);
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

    public static final PlayPauseView access$getButtonPlayPause$p(KakaoTVAdControllerMini kakaoTVAdControllerMini0) {
        return kakaoTVAdControllerMini0.buttonPlayPause;
    }

    public static final OnKakaoTVPlayerControllerListener access$getListener$p(KakaoTVAdControllerMini kakaoTVAdControllerMini0) {
        return kakaoTVAdControllerMini0.getListener();
    }

    public static final void access$removeHideComponentsMessage(KakaoTVAdControllerMini kakaoTVAdControllerMini0) {
        kakaoTVAdControllerMini0.removeHideComponentsMessage();
    }

    public static final void access$sendHideComponentsMessage(KakaoTVAdControllerMini kakaoTVAdControllerMini0) {
        kakaoTVAdControllerMini0.sendHideComponentsMessage();
    }

    public static final void access$setButtonPlayPause$p(KakaoTVAdControllerMini kakaoTVAdControllerMini0, PlayPauseView playPauseView0) {
        kakaoTVAdControllerMini0.buttonPlayPause = playPauseView0;
    }

    public static final void access$setListener$p(KakaoTVAdControllerMini kakaoTVAdControllerMini0, OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        kakaoTVAdControllerMini0.setListener(baseKakaoTVController$OnKakaoTVPlayerControllerListener0);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public List getFadeInOutViewList() {
        return h0.emptyList();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void hideControllerViewAnimation() {
        super.hideControllerViewAnimation();
        if(this.isVisibleDimView()) {
            AnimationUtil.fadeOutView$default(this.viewDim, 0L, null, 3, null);
        }
        AnimationUtil.fadeOutView$default(this.imageClose, 0L, null, 3, null);
        AnimationUtil.fadeOutView$default(this.imageRestore, 0L, null, 3, null);
        if(this.isVisiblePlayPauseButton()) {
            AnimationUtil.fadeOutView$default(this.buttonPlayPause, 0L, null, 3, null);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void hideControllerViewImmidiately() {
        super.hideControllerViewImmidiately();
        View view0 = this.viewDim;
        if(view0 != null) {
            KotlinUtils.gone(view0);
        }
        ImageView imageView0 = this.imageClose;
        if(imageView0 != null) {
            KotlinUtils.gone(imageView0);
        }
        ImageView imageView1 = this.imageRestore;
        if(imageView1 != null) {
            KotlinUtils.gone(imageView1);
        }
        PlayPauseView playPauseView0 = this.buttonPlayPause;
        if(playPauseView0 != null) {
            KotlinUtils.gone(playPauseView0);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedMute(boolean z) {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVideoProgress(long v, long v1, long v2) {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleCloseButton(boolean z) {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisibleMuteButton(boolean z) {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedVisiblePopupButton(boolean z) {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onPause() {
        PlayPauseView playPauseView0 = this.buttonPlayPause;
        if(playPauseView0 != null) {
            playPauseView0.setSelected(false);
        }
        this.removeHideComponentsMessage();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onStart(boolean z) {
        PlayPauseView playPauseView0 = this.buttonPlayPause;
        if(playPauseView0 != null) {
            playPauseView0.setSelected(true);
        }
    }

    public final void setAdLayoutListener(AdLayoutListener adLayoutListener0) {
        A.checkNotNullParameter(adLayoutListener0, "adLayoutListener");
        this.adLayoutListener = adLayoutListener0;
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerViewAnimation() {
        super.showControllerViewAnimation();
        if(this.isVisibleDimView()) {
            AnimationUtil.fadeInView$default(this.viewDim, 0L, null, 3, null);
        }
        AnimationUtil.fadeInView$default(this.imageClose, 0L, null, 3, null);
        AnimationUtil.fadeInView$default(this.imageRestore, 0L, null, 3, null);
        if(this.isVisiblePlayPauseButton()) {
            AnimationUtil.fadeInView$default(this.buttonPlayPause, 0L, null, 3, null);
        }
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerViewImmidiately() {
        super.showControllerViewImmidiately();
        View view0 = this.viewDim;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.isVisibleDimView());
        }
        ImageView imageView0 = this.imageClose;
        if(imageView0 != null) {
            KotlinUtils.visible(imageView0);
        }
        ImageView imageView1 = this.imageRestore;
        if(imageView1 != null) {
            KotlinUtils.visible(imageView1);
        }
        PlayPauseView playPauseView0 = this.buttonPlayPause;
        if(playPauseView0 != null) {
            KotlinUtils.setVisible(playPauseView0, this.isVisiblePlayPauseButton());
        }
    }
}

