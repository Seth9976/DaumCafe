package com.kakao.tv.player.view.error;

import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.widget.image.KTVImageView;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00012B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u0011\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0010J\u000F\u0010\u0012\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0010J/\u0010\u001A\u001A\u00020\f2\b\u0010\u0014\u001A\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001A\u00020\u00132\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0019\u001A\u00020\u0018\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0015\u0010\u001D\u001A\u00020\f2\u0006\u0010\u001C\u001A\u00020\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010\u001F\u001A\u00020\fH\u0014\u00A2\u0006\u0004\b\u001F\u0010\u0010J\u0019\u0010!\u001A\u00020\f2\b\u0010 \u001A\u0004\u0018\u00010\u0013H\u0016\u00A2\u0006\u0004\b!\u0010\"R\u001A\u0010$\u001A\b\u0012\u0004\u0012\u00020\n0#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0014\u001A\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0014\u0010&R\u0018\u0010\u0019\u001A\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0019\u0010\'R\u0016\u0010\u0017\u001A\u00020\u00168\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0017\u0010(R\u0016\u0010)\u001A\u00020\u00168\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010\u000B\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u000B\u0010*R$\u0010,\u001A\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b,\u0010-\u001A\u0004\b.\u0010/\"\u0004\b0\u00101\u00A8\u00063"}, d2 = {"Lcom/kakao/tv/player/view/error/KakaoTvPurchaseView;", "Lcom/kakao/tv/player/view/error/BasePurchaseView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "screenMode", "Lkotlin/L;", "onChangedScreenMode", "(Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;)V", "minimalize", "()V", "normalize", "fullScreen", "", "checkUrl", "message", "", "isFeed", "Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "commonViewModel", "bind", "(Ljava/lang/String;Ljava/lang/String;ZLcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;)V", "visible", "setReplayButtonVisible", "(Z)V", "onDetachedFromWindow", "url", "onChangeThumbnailUrl", "(Ljava/lang/String;)V", "Landroidx/lifecycle/Y;", "screenModeObserver", "Landroidx/lifecycle/Y;", "Ljava/lang/String;", "Lcom/kakao/tv/player/view/viewmodels/KTVCommonViewModel;", "Z", "isVisibleReplayButton", "Lcom/kakao/tv/common/model/KakaoTVEnums$ScreenMode;", "Lcom/kakao/tv/player/view/error/KakaoTvPurchaseView$Listener;", "listener", "Lcom/kakao/tv/player/view/error/KakaoTvPurchaseView$Listener;", "getListener", "()Lcom/kakao/tv/player/view/error/KakaoTvPurchaseView$Listener;", "setListener", "(Lcom/kakao/tv/player/view/error/KakaoTvPurchaseView$Listener;)V", "Listener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTvPurchaseView extends BasePurchaseView {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\u0007\u001A\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/view/error/KakaoTvPurchaseView$Listener;", "", "", "isFullscreen", "Lkotlin/L;", "onClickFullScreen", "(Z)V", "onClickReplay", "()V", "onClickClose", "", "purchaseLink", "onClickPurchase", "(Ljava/lang/String;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Listener {
        void onClickClose();

        void onClickFullScreen(boolean arg1);

        void onClickPurchase(String arg1);

        void onClickReplay();
    }

    private HashMap _$_findViewCache;
    private String checkUrl;
    private KTVCommonViewModel commonViewModel;
    private boolean isFeed;
    private boolean isVisibleReplayButton;
    private Listener listener;
    private ScreenMode screenMode;
    private final Y screenModeObserver;

    public KakaoTvPurchaseView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KakaoTvPurchaseView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KakaoTvPurchaseView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.screenModeObserver = new Y() {
            {
                KakaoTvPurchaseView.this = kakaoTvPurchaseView0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    KakaoTvPurchaseView.access$onChangedScreenMode(KakaoTvPurchaseView.this, kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        };
        this.screenMode = ScreenMode.NORMAL;
        View.inflate(context0, layout.ktv_player_tvod_purchase_layout, this);
        KotlinUtils.clickWithDebounce$default(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_close)), 0L, new l() {
            {
                KakaoTvPurchaseView.this = kakaoTvPurchaseView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener kakaoTvPurchaseView$Listener0 = KakaoTvPurchaseView.this.getListener();
                if(kakaoTvPurchaseView$Listener0 != null) {
                    kakaoTvPurchaseView$Listener0.onClickClose();
                }
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(((TextView)this._$_findCachedViewById(id.ktv_button_purchase)), 0L, new l() {
            {
                KakaoTvPurchaseView.this = kakaoTvPurchaseView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                String s = KakaoTvPurchaseView.access$getCheckUrl$p(KakaoTvPurchaseView.this);
                if(s != null) {
                    Listener kakaoTvPurchaseView$Listener0 = KakaoTvPurchaseView.this.getListener();
                    if(kakaoTvPurchaseView$Listener0 != null) {
                        kakaoTvPurchaseView$Listener0.onClickPurchase(s);
                    }
                }
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_fullscreen)), 0L, new l() {
            {
                KakaoTvPurchaseView.this = kakaoTvPurchaseView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                view0.setSelected(!view0.isSelected());
                Listener kakaoTvPurchaseView$Listener0 = KakaoTvPurchaseView.this.getListener();
                if(kakaoTvPurchaseView$Listener0 != null) {
                    kakaoTvPurchaseView$Listener0.onClickFullScreen(view0.isSelected());
                }
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(((LinearLayout)this._$_findCachedViewById(id.ktv_button_replay)), 0L, new l() {
            {
                KakaoTvPurchaseView.this = kakaoTvPurchaseView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener kakaoTvPurchaseView$Listener0 = KakaoTvPurchaseView.this.getListener();
                if(kakaoTvPurchaseView$Listener0 != null) {
                    kakaoTvPurchaseView$Listener0.onClickReplay();
                }
            }
        }, 1, null);
    }

    public KakaoTvPurchaseView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // com.kakao.tv.player.view.error.BasePurchaseView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.view.error.BasePurchaseView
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

    public static final String access$getCheckUrl$p(KakaoTvPurchaseView kakaoTvPurchaseView0) {
        return kakaoTvPurchaseView0.checkUrl;
    }

    public static final void access$onChangedScreenMode(KakaoTvPurchaseView kakaoTvPurchaseView0, ScreenMode kakaoTVEnums$ScreenMode0) {
        kakaoTvPurchaseView0.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
    }

    public static final void access$setCheckUrl$p(KakaoTvPurchaseView kakaoTvPurchaseView0, String s) {
        kakaoTvPurchaseView0.checkUrl = s;
    }

    public final void bind(String s, String s1, boolean z, KTVCommonViewModel kTVCommonViewModel0) {
        A.checkNotNullParameter(s1, "message");
        A.checkNotNullParameter(kTVCommonViewModel0, "commonViewModel");
        this.checkUrl = s;
        this.commonViewModel = kTVCommonViewModel0;
        this.isFeed = z;
        TextView textView0 = (TextView)this._$_findCachedViewById(id.ktv_text_desc);
        A.checkNotNullExpressionValue(textView0, "ktv_text_desc");
        textView0.setText(s1);
        kTVCommonViewModel0.getScreenMode().observeForever(this.screenModeObserver);
    }

    private final void fullScreen() {
        KotlinUtils.gone(((AppCompatImageView)this._$_findCachedViewById(id.image_error_icon_mini)));
        KotlinUtils.setVisible(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_close)), !this.isVisibleReplayButton);
        AppCompatImageView appCompatImageView0 = (AppCompatImageView)this._$_findCachedViewById(id.ktv_button_fullscreen);
        A.checkNotNullExpressionValue(appCompatImageView0, "ktv_button_fullscreen");
        appCompatImageView0.setSelected(true);
        KotlinUtils.setVisible(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_fullscreen)), this.isVisibleReplayButton);
        KotlinUtils.setVisible(((LinearLayout)this._$_findCachedViewById(id.ktv_button_replay)), this.isVisibleReplayButton);
        KotlinUtils.visible(((TextView)this._$_findCachedViewById(id.ktv_text_desc)));
        KotlinUtils.visible(((TextView)this._$_findCachedViewById(id.ktv_button_purchase)));
    }

    public final Listener getListener() {
        return this.listener;
    }

    private final void minimalize() {
        KotlinUtils.visible(((AppCompatImageView)this._$_findCachedViewById(id.image_error_icon_mini)));
        KotlinUtils.gone(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_close)));
        KotlinUtils.gone(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_fullscreen)));
        KotlinUtils.gone(((LinearLayout)this._$_findCachedViewById(id.ktv_button_replay)));
        KotlinUtils.gone(((TextView)this._$_findCachedViewById(id.ktv_text_desc)));
        KotlinUtils.gone(((TextView)this._$_findCachedViewById(id.ktv_button_purchase)));
    }

    private final void normalize() {
        KotlinUtils.gone(((AppCompatImageView)this._$_findCachedViewById(id.image_error_icon_mini)));
        KotlinUtils.setVisible(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_close)), !this.isFeed);
        KotlinUtils.gone(((AppCompatImageView)this._$_findCachedViewById(id.ktv_button_fullscreen)));
        KotlinUtils.setVisible(((LinearLayout)this._$_findCachedViewById(id.ktv_button_replay)), this.isVisibleReplayButton);
        KotlinUtils.visible(((TextView)this._$_findCachedViewById(id.ktv_text_desc)));
        KotlinUtils.visible(((TextView)this._$_findCachedViewById(id.ktv_button_purchase)));
    }

    @Override  // com.kakao.tv.player.view.error.BasePurchaseView
    public void onChangeThumbnailUrl(String s) {
        View view0 = this._$_findCachedViewById(id.ktv_image_thumbnail);
        if(s == null) {
            s = "";
        }
        KTVImageView.loadImage$default(((KTVImageView)view0), s, false, null, 6, null);
    }

    private final void onChangedScreenMode(ScreenMode kakaoTVEnums$ScreenMode0) {
        this.screenMode = kakaoTVEnums$ScreenMode0;
        switch(KakaoTvPurchaseView.WhenMappings.$EnumSwitchMapping$0[kakaoTVEnums$ScreenMode0.ordinal()]) {
            case 1: {
                this.fullScreen();
                return;
            }
            case 2: {
                this.normalize();
                return;
            }
            case 3: {
                this.minimalize();
            }
        }
    }

    @Override  // com.kakao.tv.player.view.error.BasePurchaseView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KTVCommonViewModel kTVCommonViewModel0 = this.commonViewModel;
        if(kTVCommonViewModel0 != null) {
            InternalLiveData internalLiveData0 = kTVCommonViewModel0.getScreenMode();
            if(internalLiveData0 != null) {
                internalLiveData0.removeObserver(this.screenModeObserver);
            }
        }
    }

    public final void setListener(Listener kakaoTvPurchaseView$Listener0) {
        this.listener = kakaoTvPurchaseView$Listener0;
    }

    public final void setReplayButtonVisible(boolean z) {
        this.isVisibleReplayButton = z;
        this.onChangedScreenMode(this.screenMode);
    }
}

