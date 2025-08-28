package com.kakao.tv.player.view.cover;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.factory.IFactory;
import com.kakao.tv.player.lifecycle.OnDestroyable;
import com.kakao.tv.player.lifecycle.SimpleLifecycleOwner;
import com.kakao.tv.player.listener.OnScreenSizeListener;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.view.viewmodels.KTVCoverViewModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000B\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002@AB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\u001B\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b\u0006\u0010\nB#\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\u0006\u0010\rJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u000BH%\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0010H&\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0010H&\u00A2\u0006\u0004\b\u0017\u0010\u0016J\u000F\u0010\u0019\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0015\u0010\u001C\u001A\u00020\u00102\u0006\u0010\u001B\u001A\u00020\u0018\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010 \u001A\u00020\u00102\u0006\u0010\u001F\u001A\u00020\u001E\u00A2\u0006\u0004\b \u0010!J\u0015\u0010$\u001A\u00020\u00102\u0006\u0010#\u001A\u00020\"\u00A2\u0006\u0004\b$\u0010%J\u0017\u0010\'\u001A\u00020\u00102\u0006\u0010&\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b\'\u0010!J\u0017\u0010*\u001A\u00020\u00102\u0006\u0010)\u001A\u00020(H\u0016\u00A2\u0006\u0004\b*\u0010+J\u0017\u0010.\u001A\u00020\u00102\u0006\u0010-\u001A\u00020,H\u0016\u00A2\u0006\u0004\b.\u0010/J\u0017\u00100\u001A\u00020\u00102\u0006\u0010&\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b0\u0010!J\u0017\u00101\u001A\u00020\u00102\u0006\u0010&\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b1\u0010!J\u0017\u00102\u001A\u00020\u00102\u0006\u0010&\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b2\u0010!J\u0017\u00103\u001A\u00020\u00102\u0006\u0010&\u001A\u00020\u001EH\u0016\u00A2\u0006\u0004\b3\u0010!J\u000F\u00104\u001A\u00020\u0010H\u0014\u00A2\u0006\u0004\b4\u0010\u0016J\u000F\u00105\u001A\u00020\u0010H\u0014\u00A2\u0006\u0004\b5\u0010\u0016J\u000F\u00106\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b6\u0010\u0016R\u0014\u00108\u001A\u0002078\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\u001B\u001A\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001B\u0010:R\"\u0010\u000F\u001A\u00020\u000E8\u0004@\u0004X\u0084\u000E\u00A2\u0006\u0012\n\u0004\b\u000F\u0010;\u001A\u0004\b<\u0010=\"\u0004\b>\u0010\u0012R\u0016\u0010\u001F\u001A\u00020\u001E8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001F\u0010?\u00A8\u0006B"}, d2 = {"Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView;", "Landroid/widget/LinearLayout;", "Lcom/kakao/tv/player/listener/OnScreenSizeListener;", "Lcom/kakao/tv/player/lifecycle/OnDestroyable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "Lkotlin/L;", "onChangedScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "getLayoutResourceId", "()I", "show", "()V", "hide", "Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener;", "getListener", "()Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener;", "listener", "setListener", "(Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener;)V", "", "isNonScaleOption", "setNonScaleOption", "(Z)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "visible", "onChangedVisibleCloseButton", "", "title", "onChangedCoverTextTitle", "(Ljava/lang/String;)V", "", "duration", "onChangedCoverTextDuration", "(J)V", "onChangedCoverTextDurationVisible", "onChangedCoverImageLiveIconVisible", "onChangedCoverTextTitleVisible", "onChangedCoverImageHDVisible", "onAttachedToWindow", "onDetachedFromWindow", "onDestroy", "Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "lifecycleOwner", "Lcom/kakao/tv/player/lifecycle/SimpleLifecycleOwner;", "Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener;", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "getScreenMode", "()Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "setScreenMode", "Z", "Factory", "OnKakaoTVPlayerCoverViewListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BaseKakaoTVPlayerCoverView extends LinearLayout implements OnDestroyable, OnScreenSizeListener {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView$Factory;", "Lcom/kakao/tv/player/factory/IFactory;", "create", "Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView;", "context", "Landroid/content/Context;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Factory extends IFactory {
        BaseKakaoTVPlayerCoverView create(Context arg1);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener;", "", "Lkotlin/L;", "onClickPlayPause", "()V", "onClickClose", "onClickHD", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnKakaoTVPlayerCoverViewListener {
        void onClickClose();

        void onClickHD();

        void onClickPlayPause();
    }

    private HashMap _$_findViewCache;
    private boolean isNonScaleOption;
    private final SimpleLifecycleOwner lifecycleOwner;
    private OnKakaoTVPlayerCoverViewListener listener;
    private ScreenMode screenMode;

    public BaseKakaoTVPlayerCoverView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public BaseKakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0);
    }

    public BaseKakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        SimpleLifecycleOwner simpleLifecycleOwner0 = new SimpleLifecycleOwner();
        this.lifecycleOwner = simpleLifecycleOwner0;
        this.screenMode = ScreenMode.NORMAL;
        simpleLifecycleOwner0.onCreated();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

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

    public abstract int getLayoutResourceId();

    public final OnKakaoTVPlayerCoverViewListener getListener() {
        return this.listener;
    }

    public final ScreenMode getScreenMode() {
        return this.screenMode;
    }

    public abstract void hide();

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.lifecycleOwner.onStart();
    }

    public void onChangedCoverImageHDVisible(boolean z) {
    }

    public void onChangedCoverImageLiveIconVisible(boolean z) {
    }

    public void onChangedCoverTextDuration(long v) {
    }

    public void onChangedCoverTextDurationVisible(boolean z) {
    }

    public void onChangedCoverTextTitle(String s) {
        A.checkNotNullParameter(s, "title");
    }

    public void onChangedCoverTextTitleVisible(boolean z) {
    }

    private final void onChangedScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        this.screenMode = kakaoTVEnums$ScreenMode0;
        float f = 1.0f;
        this.setScaleX((this.isNonScaleOption || kakaoTVEnums$ScreenMode0 != ScreenMode.MINI ? 1.0f : 2.0f));
        if(!this.isNonScaleOption && kakaoTVEnums$ScreenMode0 == ScreenMode.MINI) {
            f = 2.0f;
        }
        this.setScaleY(f);
        switch(BaseKakaoTVPlayerCoverView.WhenMappings.$EnumSwitchMapping$0[kakaoTVEnums$ScreenMode0.ordinal()]) {
            case 1: {
                this.minimalize();
                return;
            }
            case 2: {
                this.normalize();
                return;
            }
            case 3: {
                this.fullScreen();
            }
        }
    }

    public void onChangedVisibleCloseButton(boolean z) {
    }

    @Override  // com.kakao.tv.player.lifecycle.OnDestroyable
    public void onDestroy() {
        this.lifecycleOwner.onDestroy();
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.lifecycleOwner.onStop();
    }

    public final void setListener(OnKakaoTVPlayerCoverViewListener baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0) {
        A.checkNotNullParameter(baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0, "listener");
        this.listener = baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0;
    }

    public final void setNonScaleOption(boolean z) {
        this.isNonScaleOption = z;
        float f = 1.0f;
        this.setScaleX((z || this.screenMode != ScreenMode.MINI ? 1.0f : 2.0f));
        if(!z && this.screenMode == ScreenMode.MINI) {
            f = 2.0f;
        }
        this.setScaleY(f);
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        KTVCommonViewModel kTVCommonViewModel0 = kakaoTVPlayerPresenter0.getCommonViewModel();
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.1 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$10 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                if(s != null) {
                    BaseKakaoTVPlayerCoverView.this.onChangedCoverTextTitle(s);
                }
            }
        };
        kTVCommonViewModel0.getTitle().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$10);
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.2 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$20 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    BaseKakaoTVPlayerCoverView.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        };
        kTVCommonViewModel0.getScreenMode().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$20);
        KTVCoverViewModel kTVCoverViewModel0 = kakaoTVPlayerPresenter0.getCoverViewModel();
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.3 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$30 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(Long long0) {
                if(long0 != null) {
                    BaseKakaoTVPlayerCoverView.this.onChangedCoverTextDuration(((long)long0));
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Long)object0));
            }
        };
        kTVCoverViewModel0.getDuration().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$30);
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.4 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$40 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVPlayerCoverView.this.onChangedCoverTextDurationVisible((boolean0 == null ? true : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVCoverViewModel0.isVisibleDuration().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$40);
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.5 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$50 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVPlayerCoverView.this.onChangedCoverImageLiveIconVisible((boolean0 == null ? true : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVCoverViewModel0.isVisibleLiveIcon().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$50);
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.6 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$60 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVPlayerCoverView.this.onChangedCoverTextTitleVisible((boolean0 == null ? true : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVCoverViewModel0.isVisibleTitle().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$60);
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.7 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$70 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVPlayerCoverView.this.onChangedCoverImageHDVisible((boolean0 == null ? true : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVCoverViewModel0.isVisibleHDButton().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$70);
        com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView.setPlayerPresenter..inlined.apply.lambda.8 baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$80 = new Y() {
            {
                BaseKakaoTVPlayerCoverView.this = baseKakaoTVPlayerCoverView0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                BaseKakaoTVPlayerCoverView.this.onChangedVisibleCloseButton((boolean0 == null ? true : boolean0.booleanValue()));
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        };
        kTVCoverViewModel0.isVisibleCloseButton().observe(this.lifecycleOwner, baseKakaoTVPlayerCoverView$setPlayerPresenter$$inlined$apply$lambda$80);
    }

    public final void setScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "<set-?>");
        this.screenMode = kakaoTVEnums$ScreenMode0;
    }

    public abstract void show();
}

