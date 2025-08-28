package com.kakao.tv.player.widget;

import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.models.VideoQuality;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import com.kakao.tv.player.widget.tag.KTVFlowLayout.OnClickChildListener;
import com.kakao.tv.player.widget.tag.QualityFlowLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B\'\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\f\u001A\u00020\u000BH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001A\u00020\u000B2\u0006\u0010\u000F\u001A\u00020\u000E¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001A\u00020\u000B2\u0006\u0010\u0013\u001A\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001A\u00020\u000B2\b\u0010\u0017\u001A\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000F\u0010\u001A\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u001A\u0010\rJ\u000F\u0010\u001B\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u001B\u0010\rJ\u000F\u0010\u001C\u001A\u00020\u000BH\u0016¢\u0006\u0004\b\u001C\u0010\rJ\u0017\u0010\u001F\u001A\u00020\u000B2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016¢\u0006\u0004\b\u001F\u0010 R\u0014\u0010\"\u001A\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001A\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u000F\u001A\u0004\u0018\u00010\u000E8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000F\u0010\'R\u001E\u0010*\u001A\n\u0012\u0004\u0012\u00020)\u0018\u00010(8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001A\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerQualityLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "updateFlowLayoutPaddingHorizontal", "()V", "Lcom/kakao/tv/player/widget/PlayerQualityLayout$Listener;", "listener", "setListener", "(Lcom/kakao/tv/player/widget/PlayerQualityLayout$Listener;)V", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "minimalize", "normalize", "fullScreen", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Lcom/kakao/tv/player/widget/tag/QualityFlowLayout;", "flowLayout", "Lcom/kakao/tv/player/widget/tag/QualityFlowLayout;", "Landroid/widget/ImageView;", "imageClose", "Landroid/widget/ImageView;", "Lcom/kakao/tv/player/widget/PlayerQualityLayout$Listener;", "", "Lcom/kakao/tv/player/models/VideoQuality;", "qualityList", "Ljava/util/List;", "layoutWidthThreshold", "I", "Listener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerQualityLayout extends KTVScreenSizeLayout implements View.OnClickListener {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerQualityLayout$Listener;", "", "Lkotlin/L;", "onClickClose", "()V", "Lcom/kakao/tv/player/models/VideoQuality;", "quality", "onClickQuality", "(Lcom/kakao/tv/player/models/VideoQuality;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Listener {
        void onClickClose();

        void onClickQuality(VideoQuality arg1);
    }

    private HashMap _$_findViewCache;
    private final QualityFlowLayout flowLayout;
    private final ImageView imageClose;
    private final int layoutWidthThreshold;
    private Listener listener;
    private List qualityList;

    public PlayerQualityLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public PlayerQualityLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public PlayerQualityLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.layoutWidthThreshold = context0.getResources().getDimensionPixelSize(dimen.ktv_layout_width_size_threshold_dp);
        View.inflate(context0, layout.ktv_player_quality_layout, this);
        KotlinUtils.clickWithDebounce$default(this, 0L, new l() {
            {
                PlayerQualityLayout.this = playerQualityLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener playerQualityLayout$Listener0 = PlayerQualityLayout.access$getListener$p(PlayerQualityLayout.this);
                if(playerQualityLayout$Listener0 != null) {
                    playerQualityLayout$Listener0.onClickClose();
                }
            }
        }, 1, null);
        View view0 = this.findViewById(id.ktv_flow_layout);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_flow_layout)");
        this.flowLayout = (QualityFlowLayout)view0;
        ((QualityFlowLayout)view0).setOnClickChildListener(new OnClickChildListener() {
            {
                PlayerQualityLayout.this = playerQualityLayout0;
                super();
            }

            @Override  // com.kakao.tv.player.widget.tag.KTVFlowLayout$OnClickChildListener
            public void onClickChild(View view0, int v) {
                A.checkNotNullParameter(view0, "view");
                List list0 = PlayerQualityLayout.access$getQualityList$p(PlayerQualityLayout.this);
                if(list0 != null) {
                    VideoQuality videoQuality0 = (VideoQuality)s0.getOrNull(list0, v);
                    if(videoQuality0 != null) {
                        Listener playerQualityLayout$Listener0 = PlayerQualityLayout.access$getListener$p(PlayerQualityLayout.this);
                        if(playerQualityLayout$Listener0 != null) {
                            playerQualityLayout$Listener0.onClickQuality(videoQuality0);
                        }
                    }
                }
            }
        });
        View view1 = this.findViewById(id.ktv_image_close);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_image_close)");
        this.imageClose = (ImageView)view1;
        KotlinUtils.clickWithDebounce$default(((ImageView)view1), 0L, new l() {
            {
                PlayerQualityLayout.this = playerQualityLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener playerQualityLayout$Listener0 = PlayerQualityLayout.access$getListener$p(PlayerQualityLayout.this);
                if(playerQualityLayout$Listener0 != null) {
                    playerQualityLayout$Listener0.onClickClose();
                }
            }
        }, 1, null);
        this.updateFlowLayoutPaddingHorizontal();
    }

    public PlayerQualityLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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

    public static final Listener access$getListener$p(PlayerQualityLayout playerQualityLayout0) {
        return playerQualityLayout0.listener;
    }

    public static final List access$getQualityList$p(PlayerQualityLayout playerQualityLayout0) {
        return playerQualityLayout0.qualityList;
    }

    public static final void access$setListener$p(PlayerQualityLayout playerQualityLayout0, Listener playerQualityLayout$Listener0) {
        playerQualityLayout0.listener = playerQualityLayout$Listener0;
    }

    public static final void access$setQualityList$p(PlayerQualityLayout playerQualityLayout0, List list0) {
        playerQualityLayout0.qualityList = list0;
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

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        if(view0 == this || view0.getId() == id.ktv_image_close) {
            Listener playerQualityLayout$Listener0 = this.listener;
            if(playerQualityLayout$Listener0 != null) {
                playerQualityLayout$Listener0.onClickClose();
            }
        }
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.updateFlowLayoutPaddingHorizontal();
    }

    public final void setListener(Listener playerQualityLayout$Listener0) {
        A.checkNotNullParameter(playerQualityLayout$Listener0, "listener");
        this.listener = playerQualityLayout$Listener0;
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        List list0 = (List)kakaoTVPlayerPresenter0.getPlayerViewModel().getVideoQualityList().getValue$kakaotv_player_release();
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        this.qualityList = list0;
        QualityFlowLayout qualityFlowLayout0 = this.flowLayout;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(((VideoQuality)object0).getName());
        }
        qualityFlowLayout0.setQualities(arrayList0);
        QualityFlowLayout qualityFlowLayout1 = this.flowLayout;
        int v = 0;
        Iterator iterator1 = list0.iterator();
        while(true) {
            if(!iterator1.hasNext()) {
                v = -1;
                break;
            }
            Object object1 = iterator1.next();
            if(((VideoQuality)object1).isSelected()) {
                break;
            }
            ++v;
        }
        qualityFlowLayout1.setSelectedIndex(v);
        kakaoTVPlayerPresenter0.getCommonViewModel().getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerQualityLayout.this = playerQualityLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    PlayerQualityLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
    }

    private final void updateFlowLayoutPaddingHorizontal() {
        Resources resources0 = this.getResources();
        Resources resources1 = this.getResources();
        A.checkNotNullExpressionValue(resources1, "resources");
        int v = resources0.getDimensionPixelSize((resources1.getDisplayMetrics().widthPixels > this.layoutWidthThreshold ? dimen.ktv_quality_margin_horizontal_half : dimen.ktv_quality_margin_horizontal_half_small));
        this.flowLayout.setChildPaddingHorizontal(v);
    }
}

