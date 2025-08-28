package com.kakao.tv.player.view.controller;

import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.button.KTVButtonMediator.ButtonData;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController.OnKakaoTVPlayerControllerListener;
import com.kakao.tv.player.view.controller.base.BaseKakaoTVController;
import com.kakao.tv.player.widget.PlayPauseView;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000E0\rH\u0014¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0013\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\fJ\u000F\u0010\u0016\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u000F\u0010\u0017\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\fJ\u000F\u0010\u0018\u001A\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001A\u001A\u00020\n2\u0006\u0010\u0019\u001A\u00020\u0011H\u0016¢\u0006\u0004\b\u001A\u0010\u0014J\u0017\u0010\u001D\u001A\u00020\n2\u0006\u0010\u001C\u001A\u00020\u001BH\u0014¢\u0006\u0004\b\u001D\u0010\u001ER\u0014\u0010\u001F\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001F\u0010 R\u0014\u0010\"\u001A\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001A\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001A\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u0014\u0010\'\u001A\u00020\u000E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\'\u0010 ¨\u0006("}, d2 = {"Lcom/kakao/tv/player/view/controller/KakaoTvIntroController;", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "updatePlayPauseButtonDescription", "()V", "", "Landroid/view/View;", "getFadeInOutViewList", "()Ljava/util/List;", "", "visible", "onStart", "(Z)V", "onPause", "minimalize", "normalize", "fullScreen", "withHide", "showControllerView", "Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;", "buttonData", "onChangedFullScreenButtonData", "(Lcom/kakao/tv/player/view/button/KTVButtonMediator$ButtonData;)V", "buttonPlayPause", "Landroid/view/View;", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "imageFull", "imagePopup", "viewDim", "containerTop", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTvIntroController extends BaseKakaoTVController {
    private HashMap _$_findViewCache;
    private final View buttonPlayPause;
    private final View containerTop;
    private final ImageView imageClose;
    private final ImageView imageFull;
    private final ImageView imagePopup;
    private final View viewDim;

    public KakaoTvIntroController(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KakaoTvIntroController(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KakaoTvIntroController(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        View.inflate(context0, layout.ktv_player_controller_intro_layout, this);
        View view0 = this.findViewById(id.ktv_button_play_pause);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_button_play_pause)");
        this.buttonPlayPause = view0;
        View view1 = this.findViewById(id.ktv_image_full);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_image_full)");
        this.imageFull = (ImageView)view1;
        View view2 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view2;
        View view3 = this.findViewById(id.ktv_view_player_popup);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.ktv_view_player_popup)");
        this.imagePopup = (ImageView)view3;
        View view4 = this.findViewById(id.ktv_view_dim);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.ktv_view_dim)");
        this.viewDim = view4;
        View view5 = this.findViewById(id.ktv_container_top_buttons);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.ktv_container_top_buttons)");
        this.containerTop = view5;
        KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
            {
                KakaoTvIntroController.this = kakaoTvIntroController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                View view1 = KakaoTvIntroController.access$getButtonPlayPause$p(KakaoTvIntroController.this) instanceof PlayPauseView ? KakaoTvIntroController.access$getButtonPlayPause$p(KakaoTvIntroController.this) : null;
                if(((PlayPauseView)view1) != null) {
                    ((PlayPauseView)view1).showNextAnimation();
                }
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTvIntroController.access$getListener$p(KakaoTvIntroController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null && baseKakaoTVController$OnKakaoTVPlayerControllerListener0.isPlaying()) {
                    OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener1 = KakaoTvIntroController.access$getListener$p(KakaoTvIntroController.this);
                    if(baseKakaoTVController$OnKakaoTVPlayerControllerListener1 != null) {
                        baseKakaoTVController$OnKakaoTVPlayerControllerListener1.pause();
                    }
                    KakaoTvIntroController.access$removeHideComponentsMessage(KakaoTvIntroController.this);
                    return;
                }
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener2 = KakaoTvIntroController.access$getListener$p(KakaoTvIntroController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener2 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener2.start();
                }
                KakaoTvIntroController.access$sendHideComponentsMessage(KakaoTvIntroController.this);
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(((ImageView)view2), 0L, new l() {
            {
                KakaoTvIntroController.this = kakaoTvIntroController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTvIntroController.access$getListener$p(KakaoTvIntroController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickClose();
                }
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(((ImageView)view3), 0L, new l() {
            {
                KakaoTvIntroController.this = kakaoTvIntroController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTvIntroController.access$getListener$p(KakaoTvIntroController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickPopupPlayer();
                }
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
            {
                KakaoTvIntroController.this = kakaoTvIntroController0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = KakaoTvIntroController.access$getListener$p(KakaoTvIntroController.this);
                if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
                    baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickFullscreen(!KakaoTvIntroController.access$getImageFull$p(KakaoTvIntroController.this).isSelected());
                }
            }
        }, 1, null);
    }

    public KakaoTvIntroController(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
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

    public static final View access$getButtonPlayPause$p(KakaoTvIntroController kakaoTvIntroController0) {
        return kakaoTvIntroController0.buttonPlayPause;
    }

    public static final ImageView access$getImageFull$p(KakaoTvIntroController kakaoTvIntroController0) {
        return kakaoTvIntroController0.imageFull;
    }

    public static final OnKakaoTVPlayerControllerListener access$getListener$p(KakaoTvIntroController kakaoTvIntroController0) {
        return kakaoTvIntroController0.getListener();
    }

    public static final void access$removeHideComponentsMessage(KakaoTvIntroController kakaoTvIntroController0) {
        kakaoTvIntroController0.removeHideComponentsMessage();
    }

    public static final void access$sendHideComponentsMessage(KakaoTvIntroController kakaoTvIntroController0) {
        kakaoTvIntroController0.sendHideComponentsMessage();
    }

    public static final void access$setListener$p(KakaoTvIntroController kakaoTvIntroController0, OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0) {
        kakaoTvIntroController0.setListener(baseKakaoTVController$OnKakaoTVPlayerControllerListener0);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public List getFadeInOutViewList() {
        return h0.listOf(new View[]{this.containerTop, this.imageFull, this.viewDim, this.buttonPlayPause});
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onChangedFullScreenButtonData(ButtonData kTVButtonMediator$ButtonData0) {
        int v;
        Context context0;
        A.checkNotNullParameter(kTVButtonMediator$ButtonData0, "buttonData");
        this.imageFull.setSelected(kTVButtonMediator$ButtonData0.isSelected());
        ImageView imageView0 = this.imageFull;
        if(this.isSelected()) {
            context0 = this.getContext();
            v = string.content_description_normal_screen;
        }
        else {
            context0 = this.getContext();
            v = string.content_description_full_screen;
        }
        imageView0.setContentDescription(context0.getString(v));
        this.imageFull.setImageResource(kTVButtonMediator$ButtonData0.getImageResourceId());
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onPause() {
        this.buttonPlayPause.setSelected(false);
        this.updatePlayPauseButtonDescription();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void onStart(boolean z) {
        this.buttonPlayPause.setSelected(true);
        this.updatePlayPauseButtonDescription();
    }

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void showControllerView(boolean z) {
        super.showControllerView(z);
        this.updatePlayPauseButtonDescription();
    }

    private final void updatePlayPauseButtonDescription() {
        String s = this.buttonPlayPause.isSelected() ? this.getContext().getString(string.content_description_pause) : this.getContext().getString(string.content_description_start);
        this.buttonPlayPause.setContentDescription(s);
    }
}

