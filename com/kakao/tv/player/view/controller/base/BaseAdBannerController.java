package com.kakao.tv.player.view.controller.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.lifecycle.Y;
import com.kakao.tv.ad.model.ADBanner.Type;
import com.kakao.tv.ad.model.AdBannerViewData;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.PlayerLog;
import com.kakao.tv.player.utils.animation.AnimationUtil;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVAdViewModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 32\u00020\u0001:\u00013B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\u0004\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\tH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\tH\u0002\u00A2\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\tH\u0002\u00A2\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001A\u00020\u000E2\u0006\u0010\u0017\u001A\u00020\u0016H$\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001B\u001A\u00020\u000E2\u0006\u0010\u001A\u001A\u00020\u0016H$\u00A2\u0006\u0004\b\u001B\u0010\u0019J\u0011\u0010\u001D\u001A\u0004\u0018\u00010\u001CH$\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0011\u0010\u001F\u001A\u0004\u0018\u00010\u001CH$\u00A2\u0006\u0004\b\u001F\u0010\u001EJ\u0011\u0010 \u001A\u0004\u0018\u00010\u001CH$\u00A2\u0006\u0004\b \u0010\u001EJ\u0011\u0010!\u001A\u0004\u0018\u00010\u001CH$\u00A2\u0006\u0004\b!\u0010\u001EJ\u0011\u0010\"\u001A\u0004\u0018\u00010\u001CH$\u00A2\u0006\u0004\b\"\u0010\u001EJ\u000F\u0010#\u001A\u00020\u000EH\u0004\u00A2\u0006\u0004\b#\u0010$J\u000F\u0010%\u001A\u00020\u000EH\u0004\u00A2\u0006\u0004\b%\u0010$J\u000F\u0010&\u001A\u00020\u000EH\u0004\u00A2\u0006\u0004\b&\u0010$J\u0017\u0010)\u001A\u00020\u000E2\u0006\u0010(\u001A\u00020\'H\u0016\u00A2\u0006\u0004\b)\u0010*R\u0018\u0010,\u001A\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001A\u00020\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001A\u00020\f8DX\u0084\u0004\u00A2\u0006\u0006\u001A\u0004\b0\u00101R\u0014\u00102\u001A\u00020\f8DX\u0084\u0004\u00A2\u0006\u0006\u001A\u0004\b2\u00101\u00A8\u00064"}, d2 = {"Lcom/kakao/tv/player/view/controller/base/BaseAdBannerController;", "Lcom/kakao/tv/player/view/controller/base/BaseKakaoTVController;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "visible", "Lkotlin/L;", "onChangedVisibleAdBanner", "(Z)V", "state", "onChangedAdBannerState", "(I)V", "handleMidTextBannerView", "handleRemindBannerView", "", "text", "onMidTextBanner", "(Ljava/lang/String;)V", "imageUrl", "onRemindBanner", "Landroid/view/View;", "getMidTextBannerView", "()Landroid/view/View;", "getMidTextBannerContentView", "getMidTextBannerInfoView", "getRemindBannerView", "getRemindBannerContentView", "onClickOpenMidTextBanner", "()V", "onClickCloseMidTextBanner", "onClickCloseRemindBanner", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel;", "adViewModel", "Lcom/kakao/tv/player/view/viewmodels/KTVAdViewModel;", "needAdBannerAnimation", "Z", "isMidTextBanner", "()Z", "isRemindBanner", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BaseAdBannerController extends BaseKakaoTVController {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/view/controller/base/BaseAdBannerController$Companion;", "", "()V", "TAG", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String TAG = "BaseAdBannerController";
    private HashMap _$_findViewCache;
    private KTVAdViewModel adViewModel;
    private boolean needAdBannerAnimation;

    static {
        BaseAdBannerController.Companion = new Companion(null);
    }

    public BaseAdBannerController(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
    }

    public BaseAdBannerController(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
    }

    public BaseAdBannerController(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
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

    public static final boolean access$getNeedAdBannerAnimation$p(BaseAdBannerController baseAdBannerController0) {
        return baseAdBannerController0.needAdBannerAnimation;
    }

    public abstract View getMidTextBannerContentView();

    public abstract View getMidTextBannerInfoView();

    public abstract View getMidTextBannerView();

    public abstract View getRemindBannerContentView();

    public abstract View getRemindBannerView();

    private final void handleMidTextBannerView(int v) {
        int v1 = 0;
        PlayerLog.d("handleMidTextBannerView", new Object[0]);
        switch(v) {
            case 0: {
                View view0 = this.getMidTextBannerContentView();
                if(view0 != null) {
                    KotlinUtils.gone(view0);
                }
                View view1 = this.getMidTextBannerInfoView();
                if(view1 != null) {
                    KotlinUtils.gone(view1);
                    return;
                }
                break;
            }
            case 1: {
                if(this.needAdBannerAnimation) {
                    View view2 = this.getMidTextBannerInfoView();
                    if(view2 != null) {
                        KotlinUtils.gone(view2);
                    }
                    View view3 = this.getMidTextBannerContentView();
                    if(view3 != null) {
                        KotlinUtils.visible(view3);
                    }
                    View view4 = this.getMidTextBannerContentView();
                    if(view4 != null) {
                        ViewPropertyAnimator viewPropertyAnimator0 = view4.animate();
                        if(viewPropertyAnimator0 != null) {
                            View view5 = this.getMidTextBannerContentView();
                            if(view5 != null) {
                                v1 = view5.getWidth();
                            }
                            ViewPropertyAnimator viewPropertyAnimator1 = viewPropertyAnimator0.translationX(-((float)v1));
                            if(viewPropertyAnimator1 != null) {
                                ViewPropertyAnimator viewPropertyAnimator2 = viewPropertyAnimator1.withEndAction(new Runnable() {
                                    {
                                        BaseAdBannerController.this = baseAdBannerController0;
                                        super();
                                    }

                                    @Override
                                    public final void run() {
                                        View view0 = BaseAdBannerController.this.getMidTextBannerInfoView();
                                        if(view0 != null) {
                                            KotlinUtils.visible(view0);
                                        }
                                        View view1 = BaseAdBannerController.this.getMidTextBannerContentView();
                                        if(view1 != null) {
                                            KotlinUtils.gone(view1);
                                        }
                                    }
                                });
                                if(viewPropertyAnimator2 != null) {
                                    viewPropertyAnimator2.start();
                                    return;
                                }
                            }
                        }
                    }
                }
                else {
                    View view6 = this.getMidTextBannerInfoView();
                    if(view6 != null) {
                        KotlinUtils.visible(view6);
                    }
                    View view7 = this.getMidTextBannerContentView();
                    if(view7 != null) {
                        KotlinUtils.gone(view7);
                        return;
                    }
                }
                break;
            }
            case 2: {
                View view8 = this.getMidTextBannerContentView();
                if(view8 != null) {
                    KotlinUtils.visible(view8);
                }
                View view9 = this.getMidTextBannerInfoView();
                if(view9 != null) {
                    KotlinUtils.gone(view9);
                }
                if(this.needAdBannerAnimation) {
                    View view10 = this.getMidTextBannerContentView();
                    if(view10 != null) {
                        ViewPropertyAnimator viewPropertyAnimator3 = view10.animate();
                        if(viewPropertyAnimator3 != null) {
                            ViewPropertyAnimator viewPropertyAnimator4 = viewPropertyAnimator3.translationX(0.0f);
                            if(viewPropertyAnimator4 != null) {
                                viewPropertyAnimator4.start();
                                return;
                            }
                        }
                    }
                }
                break;
            }
        }
    }

    private final void handleRemindBannerView(int v) {
        PlayerLog.d("handleRemindBannerView", new Object[0]);
        switch(v) {
            case 0: {
                View view0 = this.getRemindBannerContentView();
                if(view0 != null) {
                    KotlinUtils.gone(view0);
                    return;
                }
                break;
            }
            case 1: {
                if(this.needAdBannerAnimation) {
                    AnimationUtil.fadeOutView$default(this.getRemindBannerContentView(), 0L, null, 3, null);
                    return;
                }
                View view1 = this.getRemindBannerContentView();
                if(view1 != null) {
                    KotlinUtils.gone(view1);
                    return;
                }
                break;
            }
            case 2: {
                if(this.needAdBannerAnimation) {
                    AnimationUtil.fadeInView$default(this.getRemindBannerContentView(), 0L, null, 3, null);
                    return;
                }
                View view2 = this.getRemindBannerContentView();
                if(view2 != null) {
                    KotlinUtils.visible(view2);
                    return;
                }
                break;
            }
        }
    }

    public final boolean isMidTextBanner() {
        return (this.adViewModel == null ? null : this.adViewModel.getType()) == Type.MID_TEXT_BANNER;
    }

    public final boolean isRemindBanner() {
        return (this.adViewModel == null ? null : this.adViewModel.getType()) == Type.REMIND_BANNER;
    }

    private final void onChangedAdBannerState(int v) {
        PlayerLog.d(("onChangedAdBannerState(state: " + v + ')'), new Object[0]);
        if(this.isMidTextBanner()) {
            this.handleMidTextBannerView(v);
            return;
        }
        if(this.isRemindBanner()) {
            this.handleRemindBannerView(v);
        }
    }

    private final void onChangedVisibleAdBanner(boolean z) {
        PlayerLog.d(("onChangedVisibleAdBanner(visible " + z + ')'), new Object[0]);
        if(this.isMidTextBanner()) {
            View view0 = this.getMidTextBannerView();
            if(view0 != null) {
                KotlinUtils.setVisible(view0, z);
            }
        }
        else if(this.isRemindBanner()) {
            View view1 = this.getRemindBannerView();
            if(view1 != null) {
                KotlinUtils.setVisible(view1, z);
            }
        }
    }

    public final void onClickCloseMidTextBanner() {
        KTVAdViewModel kTVAdViewModel0 = this.adViewModel;
        if(kTVAdViewModel0 != null) {
            kTVAdViewModel0.closeAdBanner$kakaotv_player_release();
        }
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickCloseMidTextBanner();
        }
    }

    public final void onClickCloseRemindBanner() {
        KTVAdViewModel kTVAdViewModel0 = this.adViewModel;
        if(kTVAdViewModel0 != null) {
            kTVAdViewModel0.closeAdBanner$kakaotv_player_release();
        }
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickCloseRemindBanner();
        }
    }

    public final void onClickOpenMidTextBanner() {
        KTVAdViewModel kTVAdViewModel0 = this.adViewModel;
        if(kTVAdViewModel0 != null) {
            kTVAdViewModel0.openAdBanner$kakaotv_player_release();
        }
        OnKakaoTVPlayerControllerListener baseKakaoTVController$OnKakaoTVPlayerControllerListener0 = this.getListener();
        if(baseKakaoTVController$OnKakaoTVPlayerControllerListener0 != null) {
            baseKakaoTVController$OnKakaoTVPlayerControllerListener0.onClickOpenMidTextBanner();
        }
    }

    public abstract void onMidTextBanner(String arg1);

    public abstract void onRemindBanner(String arg1);

    @Override  // com.kakao.tv.player.view.controller.base.BaseKakaoTVController
    public void setPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        super.setPresenter(kakaoTVPlayerPresenter0);
        KTVAdViewModel kTVAdViewModel0 = kakaoTVPlayerPresenter0.getAdViewModel();
        kTVAdViewModel0.getViewData().observe(this.getLifecycleOwner(), new Y() {
            {
                BaseAdBannerController.this = baseAdBannerController0;
                super();
            }

            public final void onChanged(AdBannerViewData adBannerViewData0) {
                if(adBannerViewData0 != null) {
                    switch(BaseAdBannerController.WhenMappings.$EnumSwitchMapping$0[adBannerViewData0.getType().ordinal()]) {
                        case 1: {
                            BaseAdBannerController.this.onMidTextBanner(adBannerViewData0.getTitle());
                            break;
                        }
                        case 2: {
                            BaseAdBannerController.this.onRemindBanner(adBannerViewData0.getImageUrl());
                        }
                    }
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((AdBannerViewData)object0));
            }
        });
        kTVAdViewModel0.getState().observe(this.getLifecycleOwner(), new Y() {
            {
                BaseAdBannerController.this = baseAdBannerController0;
                super();
            }

            public final void onChanged(Integer integer0) {
                if(integer0 != null) {
                    BaseAdBannerController.this.onChangedAdBannerState(((int)integer0));
                    BaseAdBannerController.this.needAdBannerAnimation = true;
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Integer)object0));
            }
        });
        kTVAdViewModel0.getVisibleLiveData().observe(this.getLifecycleOwner(), new Y() {
            {
                BaseAdBannerController.this = baseAdBannerController0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BaseAdBannerController.this.onChangedVisibleAdBanner(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        this.adViewModel = kTVAdViewModel0;
    }
}

