package com.kakao.tv.player.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.factory.IFactory;
import com.kakao.tv.player.listener.OnComponentStateListener;
import com.kakao.tv.player.models.impression.ClipLink;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVCommonViewModel;
import com.kakao.tv.player.view.viewmodels.KTVFinishedViewModel;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0007\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\'(B\'\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0007H%¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\u000E\u0010\u000FJ\u0015\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001A\u00020\u00112\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001D\u0010\u001B\u001A\u00020\u00112\f\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001F\u001A\u00020\u00112\u0006\u0010\u001E\u001A\u00020\u001DH\u0016¢\u0006\u0004\b\u001F\u0010 J\u0017\u0010!\u001A\u00020\u00112\u0006\u0010\u001E\u001A\u00020\u001DH\u0016¢\u0006\u0004\b!\u0010 J\u0019\u0010$\u001A\u00020\u00112\b\u0010#\u001A\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%R\u0018\u0010\u0010\u001A\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u0006)"}, d2 = {"Lcom/kakao/tv/player/widget/BasePlayerFinishLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Lcom/kakao/tv/player/listener/OnComponentStateListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getLayoutResourceId", "()I", "Lcom/kakao/tv/player/widget/BasePlayerFinishLayout$PlayerCompletionLayoutListener;", "getListener", "()Lcom/kakao/tv/player/widget/BasePlayerFinishLayout$PlayerCompletionLayoutListener;", "listener", "Lkotlin/L;", "setListener", "(Lcom/kakao/tv/player/widget/BasePlayerFinishLayout$PlayerCompletionLayoutListener;)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "list", "onChangedRecommendedVideoList", "(Ljava/util/List;)V", "", "visible", "onChangedVisibleReplayButton", "(Z)V", "onChangedVisibleRecommendedVideoList", "", "url", "onChangedCoverThumbnailUrl", "(Ljava/lang/String;)V", "Lcom/kakao/tv/player/widget/BasePlayerFinishLayout$PlayerCompletionLayoutListener;", "Factory", "PlayerCompletionLayoutListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BasePlayerFinishLayout extends KTVScreenSizeLayout implements OnComponentStateListener {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/widget/BasePlayerFinishLayout$Factory;", "Lcom/kakao/tv/player/factory/IFactory;", "create", "Lcom/kakao/tv/player/widget/BasePlayerFinishLayout;", "context", "Landroid/content/Context;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Factory extends IFactory {
        BasePlayerFinishLayout create(Context arg1);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u0019\u0010\b\u001A\u00020\u00022\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u00022\u0006\u0010\u000B\u001A\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000F\u0010\u000E\u001A\u00020\u0002H&¢\u0006\u0004\b\u000E\u0010\u0004¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/widget/BasePlayerFinishLayout$PlayerCompletionLayoutListener;", "", "Lkotlin/L;", "onReplayButtonClick", "()V", "onCloseButtonClick", "Lcom/kakao/tv/player/models/impression/ClipLink;", "clipLink", "onRecommendClipClick", "(Lcom/kakao/tv/player/models/impression/ClipLink;)V", "", "url", "onRecommendItemViewableImpression", "(Ljava/lang/String;)V", "onShareButtonClick", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface PlayerCompletionLayoutListener {
        void onCloseButtonClick();

        void onRecommendClipClick(ClipLink arg1);

        void onRecommendItemViewableImpression(String arg1);

        void onReplayButtonClick();

        void onShareButtonClick();
    }

    private HashMap _$_findViewCache;
    private PlayerCompletionLayoutListener listener;

    public BasePlayerFinishLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public BasePlayerFinishLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public BasePlayerFinishLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    public BasePlayerFinishLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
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

    public abstract int getLayoutResourceId();

    public final PlayerCompletionLayoutListener getListener() {
        return this.listener;
    }

    public void onChangedCoverThumbnailUrl(String s) {
    }

    public void onChangedRecommendedVideoList(List list0) {
        A.checkNotNullParameter(list0, "list");
    }

    public void onChangedVisibleRecommendedVideoList(boolean z) {
    }

    public void onChangedVisibleReplayButton(boolean z) {
    }

    public final void setListener(PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0) {
        A.checkNotNullParameter(basePlayerFinishLayout$PlayerCompletionLayoutListener0, "listener");
        this.listener = basePlayerFinishLayout$PlayerCompletionLayoutListener0;
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        KTVCommonViewModel kTVCommonViewModel0 = kakaoTVPlayerPresenter0.getCommonViewModel();
        kTVCommonViewModel0.getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                BasePlayerFinishLayout.this = basePlayerFinishLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    BasePlayerFinishLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
        kTVCommonViewModel0.isVisibleCloseButton().observe(this.getLifecycleOwner(), new Y() {
            {
                BasePlayerFinishLayout.this = basePlayerFinishLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BasePlayerFinishLayout.this.onChangedVisibleCloseButton(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVCommonViewModel0.getCoverThumbnailUrl().observe(this.getLifecycleOwner(), new Y() {
            {
                BasePlayerFinishLayout.this = basePlayerFinishLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                BasePlayerFinishLayout.this.onChangedCoverThumbnailUrl(s);
            }
        });
        KTVFinishedViewModel kTVFinishedViewModel0 = kakaoTVPlayerPresenter0.getFinishedViewModel();
        kTVFinishedViewModel0.getRecommendedVideoList().observe(this.getLifecycleOwner(), new Y() {
            {
                BasePlayerFinishLayout.this = basePlayerFinishLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((List)object0));
            }

            public final void onChanged(List list0) {
                BasePlayerFinishLayout basePlayerFinishLayout0 = BasePlayerFinishLayout.this;
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                basePlayerFinishLayout0.onChangedRecommendedVideoList(list0);
            }
        });
        kTVFinishedViewModel0.isVisibleReplayButton().observe(this.getLifecycleOwner(), new Y() {
            {
                BasePlayerFinishLayout.this = basePlayerFinishLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BasePlayerFinishLayout.this.onChangedVisibleReplayButton(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVFinishedViewModel0.isVisibleRecommendedVideoList().observe(this.getLifecycleOwner(), new Y() {
            {
                BasePlayerFinishLayout.this = basePlayerFinishLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    BasePlayerFinishLayout.this.onChangedVisibleRecommendedVideoList(boolean0.booleanValue());
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
    }
}

