package com.kakao.tv.player.view.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.listener.OnComponentStateListener;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001DB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0015\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001A\u00020\u000F2\u0006\u0010\u0013\u001A\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0017\u001A\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001A\u001A\u00020\u000F2\u0006\u0010\u0019\u001A\u00020\u0016¢\u0006\u0004\b\u001A\u0010\u001BR\u0018\u0010\u0019\u001A\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0019\u0010\u001C¨\u0006\u001E"}, d2 = {"Lcom/kakao/tv/player/view/error/BaseErrorView;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Lcom/kakao/tv/player/listener/OnComponentStateListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "Lkotlin/L;", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "", "message", "setMessage", "(Ljava/lang/String;)V", "Lcom/kakao/tv/player/view/error/BaseErrorView$OnKakaoTVErrorViewListener;", "getListener", "()Lcom/kakao/tv/player/view/error/BaseErrorView$OnKakaoTVErrorViewListener;", "listener", "setListener", "(Lcom/kakao/tv/player/view/error/BaseErrorView$OnKakaoTVErrorViewListener;)V", "Lcom/kakao/tv/player/view/error/BaseErrorView$OnKakaoTVErrorViewListener;", "OnKakaoTVErrorViewListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BaseErrorView extends KTVScreenSizeLayout implements OnComponentStateListener {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000F\u0010\u0007\u001A\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000F\u0010\b\u001A\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000F\u0010\t\u001A\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0004J\u000F\u0010\n\u001A\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/view/error/BaseErrorView$OnKakaoTVErrorViewListener;", "", "Lkotlin/L;", "onRestoreClick", "()V", "onCloseButtonClick", "onErrorRetry", "onOpenLink", "onOpenKakaoAuthLogin", "onCertificationCompleteCheck", "onClickMiniMode", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnKakaoTVErrorViewListener {
        void onCertificationCompleteCheck();

        void onClickMiniMode();

        void onCloseButtonClick();

        void onErrorRetry();

        void onOpenKakaoAuthLogin();

        void onOpenLink();

        void onRestoreClick();
    }

    private HashMap _$_findViewCache;
    private OnKakaoTVErrorViewListener listener;

    public BaseErrorView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, null, 0, 6, null);
    }

    public BaseErrorView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0, 0, 4, null);
    }

    public BaseErrorView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    @Override  // com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout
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

    public final OnKakaoTVErrorViewListener getListener() {
        return this.listener;
    }

    public final void setListener(OnKakaoTVErrorViewListener baseErrorView$OnKakaoTVErrorViewListener0) {
        A.checkNotNullParameter(baseErrorView$OnKakaoTVErrorViewListener0, "listener");
        this.listener = baseErrorView$OnKakaoTVErrorViewListener0;
    }

    public abstract void setMessage(String arg1);

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        KTVCommonViewModel kTVCommonViewModel0 = kakaoTVPlayerPresenter0.getCommonViewModel();
        kTVCommonViewModel0.isVisibleCloseButtonForError().observe(this.getLifecycleOwner(), new Y() {
            {
                BaseErrorView.this = baseErrorView0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                boolean z = A.areEqual(boolean0, Boolean.TRUE);
                BaseErrorView.this.onChangedVisibleCloseButton(z);
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVCommonViewModel0.getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                BaseErrorView.this = baseErrorView0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    BaseErrorView.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
    }
}

