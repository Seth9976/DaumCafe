package com.kakao.tv.player.widget.screensize;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.listener.OnScreenSizeListener;
import com.kakao.tv.player.widget.LifeCycleFrameLayout;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\b&\u0018\u00002\u00020\u00012\u00020\u0002B\'\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000E\u001A\u00020\r2\u0006\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0012\u001A\u00020\r2\u0006\u0010\u0011\u001A\u00020\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0011\u001A\u00020\u00108\u0004@\u0004X\u0084\u000E¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0013R$\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0018\u001A\u00020\u000B8\u0004@BX\u0084\u000E¢\u0006\f\n\u0004\b\f\u0010\u0019\u001A\u0004\b\f\u0010\u001A¨\u0006\u001B"}, d2 = {"Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Lcom/kakao/tv/player/widget/LifeCycleFrameLayout;", "Lcom/kakao/tv/player/listener/OnScreenSizeListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isNonScaleOption", "Lkotlin/L;", "setNonScaleOption", "(Z)V", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "onChangedScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "getScreenMode", "()Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "setScreenMode", "<set-?>", "Z", "()Z", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class KTVScreenSizeLayout extends LifeCycleFrameLayout implements OnScreenSizeListener {
    private HashMap _$_findViewCache;
    private boolean isNonScaleOption;
    private ScreenMode screenMode;

    public KTVScreenSizeLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KTVScreenSizeLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KTVScreenSizeLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.screenMode = ScreenMode.NORMAL;
    }

    public KTVScreenSizeLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // com.kakao.tv.player.widget.LifeCycleFrameLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.LifeCycleFrameLayout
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

    public final ScreenMode getScreenMode() {
        return this.screenMode;
    }

    public final boolean isNonScaleOption() {
        return this.isNonScaleOption;
    }

    public final void onChangedScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "screenMode");
        this.screenMode = kakaoTVEnums$ScreenMode0;
        float f = 1.0f;
        this.setScaleX((this.isNonScaleOption || kakaoTVEnums$ScreenMode0 != ScreenMode.MINI ? 1.0f : 2.0f));
        if(!this.isNonScaleOption && kakaoTVEnums$ScreenMode0 == ScreenMode.MINI) {
            f = 2.0f;
        }
        this.setScaleY(f);
        switch(KTVScreenSizeLayout.WhenMappings.$EnumSwitchMapping$0[kakaoTVEnums$ScreenMode0.ordinal()]) {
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

    public final void setNonScaleOption(boolean z) {
        this.isNonScaleOption = z;
        float f = 1.0f;
        this.setScaleX((z || this.screenMode != ScreenMode.MINI ? 1.0f : 2.0f));
        if(!z && this.screenMode == ScreenMode.MINI) {
            f = 2.0f;
        }
        this.setScaleY(f);
    }

    public final void setScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        A.checkNotNullParameter(kakaoTVEnums$ScreenMode0, "<set-?>");
        this.screenMode = kakaoTVEnums$ScreenMode0;
    }
}

