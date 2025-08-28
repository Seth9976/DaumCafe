package com.kakao.tv.player.widget;

import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.models.Subtitle;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import com.kakao.tv.player.widget.tag.KTVFlowLayout.OnClickChildListener;
import com.kakao.tv.player.widget.tag.KTVFlowLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B\'\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001D\u0010\u000F\u001A\u00020\u000E2\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000BH\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001A\u00020\u000E2\u0006\u0010\u0015\u001A\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001A\u001A\u00020\u000E2\u0006\u0010\u0019\u001A\u00020\u0018¢\u0006\u0004\b\u001A\u0010\u001BJ\u000F\u0010\u001C\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001E\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u001E\u0010\u001DJ\u000F\u0010\u001F\u001A\u00020\u000EH\u0016¢\u0006\u0004\b\u001F\u0010\u001DJ\u0017\u0010\"\u001A\u00020\u000E2\u0006\u0010!\u001A\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001A\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001A\u00020\'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0015\u001A\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0015\u0010*R$\u0010\r\u001A\u0012\u0012\u0004\u0012\u00020\f0+j\b\u0012\u0004\u0012\u00020\f`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-¨\u0006/"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerSubtitleLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/kakao/tv/player/models/Subtitle;", "subtitleList", "Lkotlin/L;", "onChangedSubtitleList", "(Ljava/util/List;)V", "item", "addSubtitleItemView", "(Lcom/kakao/tv/player/models/Subtitle;)V", "Lcom/kakao/tv/player/widget/PlayerSubtitleLayout$Listener;", "listener", "setListener", "(Lcom/kakao/tv/player/widget/PlayerSubtitleLayout$Listener;)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "minimalize", "()V", "normalize", "fullScreen", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Lcom/kakao/tv/player/widget/tag/KTVFlowLayout;", "flowLayout", "Lcom/kakao/tv/player/widget/tag/KTVFlowLayout;", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "Lcom/kakao/tv/player/widget/PlayerSubtitleLayout$Listener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "Listener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerSubtitleLayout extends KTVScreenSizeLayout implements View.OnClickListener {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerSubtitleLayout$Listener;", "", "Lkotlin/L;", "onClickClose", "()V", "Lcom/kakao/tv/player/models/Subtitle;", "subtitle", "onClickSubtitleMenu", "(Lcom/kakao/tv/player/models/Subtitle;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Listener {
        void onClickClose();

        void onClickSubtitleMenu(Subtitle arg1);
    }

    private HashMap _$_findViewCache;
    private final KTVFlowLayout flowLayout;
    private final ImageView imageClose;
    private Listener listener;
    private final ArrayList subtitleList;

    public PlayerSubtitleLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public PlayerSubtitleLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public PlayerSubtitleLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.subtitleList = new ArrayList();
        View.inflate(context0, layout.ktv_player_subtitle_layout, this);
        KotlinUtils.clickWithDebounce$default(this, 0L, new l() {
            {
                PlayerSubtitleLayout.this = playerSubtitleLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener playerSubtitleLayout$Listener0 = PlayerSubtitleLayout.access$getListener$p(PlayerSubtitleLayout.this);
                if(playerSubtitleLayout$Listener0 != null) {
                    playerSubtitleLayout$Listener0.onClickClose();
                }
            }
        }, 1, null);
        View view0 = this.findViewById(id.ktv_flow_layout);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_flow_layout)");
        this.flowLayout = (KTVFlowLayout)view0;
        ((KTVFlowLayout)view0).setOnClickChildListener(new OnClickChildListener() {
            {
                PlayerSubtitleLayout.this = playerSubtitleLayout0;
                super();
            }

            @Override  // com.kakao.tv.player.widget.tag.KTVFlowLayout$OnClickChildListener
            public void onClickChild(View view0, int v) {
                A.checkNotNullParameter(view0, "view");
                Subtitle subtitle0 = (Subtitle)s0.getOrNull(PlayerSubtitleLayout.access$getSubtitleList$p(PlayerSubtitleLayout.this), v);
                if(subtitle0 != null) {
                    Listener playerSubtitleLayout$Listener0 = PlayerSubtitleLayout.access$getListener$p(PlayerSubtitleLayout.this);
                    if(playerSubtitleLayout$Listener0 != null) {
                        playerSubtitleLayout$Listener0.onClickSubtitleMenu(subtitle0);
                    }
                }
            }
        });
        View view1 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view1;
        KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
            {
                PlayerSubtitleLayout.this = playerSubtitleLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener playerSubtitleLayout$Listener0 = PlayerSubtitleLayout.access$getListener$p(PlayerSubtitleLayout.this);
                if(playerSubtitleLayout$Listener0 != null) {
                    playerSubtitleLayout$Listener0.onClickClose();
                }
            }
        }, 1, null);
    }

    public PlayerSubtitleLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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

    public static final Listener access$getListener$p(PlayerSubtitleLayout playerSubtitleLayout0) {
        return playerSubtitleLayout0.listener;
    }

    public static final ArrayList access$getSubtitleList$p(PlayerSubtitleLayout playerSubtitleLayout0) {
        return playerSubtitleLayout0.subtitleList;
    }

    public static final void access$setListener$p(PlayerSubtitleLayout playerSubtitleLayout0, Listener playerSubtitleLayout$Listener0) {
        playerSubtitleLayout0.listener = playerSubtitleLayout$Listener0;
    }

    private final void addSubtitleItemView(Subtitle subtitle0) {
        View view0 = null;
        View view1 = View.inflate(this.getContext(), layout.ktv_player_subtitle_item, null);
        if(view1 instanceof AppCompatTextView) {
            view0 = view1;
        }
        if(((AppCompatTextView)view0) != null) {
            ((AppCompatTextView)view0).setText(subtitle0.getOriginName());
        }
        view1.setSelected(subtitle0.isSelected());
        this.flowLayout.addView(view1);
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
    }

    private final void onChangedSubtitleList(List list0) {
        this.subtitleList.clear();
        this.subtitleList.addAll(list0);
        this.flowLayout.removeAllViews();
        for(Object object0: list0) {
            this.addSubtitleItemView(((Subtitle)object0));
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        if(view0 == this || view0.getId() == id.ktv_image_close) {
            Listener playerSubtitleLayout$Listener0 = this.listener;
            if(playerSubtitleLayout$Listener0 != null) {
                playerSubtitleLayout$Listener0.onClickClose();
            }
        }
    }

    public final void setListener(Listener playerSubtitleLayout$Listener0) {
        A.checkNotNullParameter(playerSubtitleLayout$Listener0, "listener");
        this.listener = playerSubtitleLayout$Listener0;
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        kakaoTVPlayerPresenter0.getPlayerViewModel().getSubtitleList().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerSubtitleLayout.this = playerSubtitleLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((List)object0));
            }

            public final void onChanged(List list0) {
                PlayerSubtitleLayout playerSubtitleLayout0 = PlayerSubtitleLayout.this;
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                playerSubtitleLayout0.onChangedSubtitleList(list0);
            }
        });
        kakaoTVPlayerPresenter0.getCommonViewModel().getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerSubtitleLayout.this = playerSubtitleLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    PlayerSubtitleLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
    }
}

