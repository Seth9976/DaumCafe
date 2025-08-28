package com.kakao.tv.player.widget;

import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.models.impression.ClipLink;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.widget.decoration.KTVMarginItemDecoration;
import com.kakao.tv.player.widget.image.KTVImageView;
import com.kakao.tv.player.widget.list.KTVRecommendListAdapter.Listener;
import com.kakao.tv.player.widget.list.KTVRecommendListAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000E\b\u0016\u0018\u0000 @2\u00020\u0001:\u0001@B\u001D\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\'\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\nB/\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\fJ#\u0010\u000E\u001A\u00020\r2\u0006\u0010\u0003\u001A\u00020\u00022\n\b\u0001\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b\u000E\u0010\u0007J\u0017\u0010\u0011\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000FH\u0002\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0004H\u0014\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u001D\u0010\u0018\u001A\u00020\r2\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001C\u001A\u00020\r2\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u000F\u0010\u001E\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u000F\u0010 \u001A\u00020\rH\u0016\u00A2\u0006\u0004\b \u0010\u001FJ\u000F\u0010!\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b!\u0010\u001FJ\u0017\u0010\"\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000FH\u0014\u00A2\u0006\u0004\b\"\u0010\u0012J\u0019\u0010%\u001A\u00020\r2\b\u0010$\u001A\u0004\u0018\u00010#H\u0016\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010\'\u001A\u00020\r2\u0006\u0010\u001B\u001A\u00020\u001AH\u0016\u00A2\u0006\u0004\b\'\u0010\u001DJ\u0017\u0010(\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u000FH\u0004\u00A2\u0006\u0004\b(\u0010\u0012R\u0018\u0010*\u001A\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001A\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b,\u0010+R\u0018\u0010-\u001A\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b-\u0010+R\u0018\u0010/\u001A\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b/\u00100R\u0018\u00101\u001A\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b1\u0010+R\u0018\u00102\u001A\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b2\u0010+R\u0018\u00104\u001A\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00105R\"\u00106\u001A\u00020\u001A8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b6\u00107\u001A\u0004\b8\u00109\"\u0004\b:\u0010\u001DR\u0016\u0010;\u001A\u00020\u00048\u0002@\u0002X\u0083\u000E\u00A2\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001A\u0004\u0018\u00010)8TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\b=\u0010>\u00A8\u0006A"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerLiveFinishLayout;", "Lcom/kakao/tv/player/widget/BasePlayerFinishLayout;", "Landroid/content/Context;", "context", "", "resourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "Lkotlin/L;", "init", "Landroid/content/res/Configuration;", "newConfig", "updateLayout", "(Landroid/content/res/Configuration;)V", "getLayoutResourceId", "()I", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "list", "onChangedRecommendedVideoList", "(Ljava/util/List;)V", "", "visible", "onChangedVisibleRecommendedVideoList", "(Z)V", "minimalize", "()V", "normalize", "fullScreen", "onConfigurationChanged", "", "url", "onChangedCoverThumbnailUrl", "(Ljava/lang/String;)V", "onChangedVisibleCloseButton", "updateRecyclerViewLocation", "Landroid/view/View;", "layoutNormal", "Landroid/view/View;", "textMessage", "imageClose", "Landroid/view/ViewGroup;", "recyclerRecommend", "Landroid/view/ViewGroup;", "miniLayout", "imageFinish", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter;", "recommendListAdapter", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter;", "allowCoverThumbnail", "Z", "getAllowCoverThumbnail", "()Z", "setAllowCoverThumbnail", "layoutResourceId", "I", "getListView", "()Landroid/view/View;", "listView", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class PlayerLiveFinishLayout extends BasePlayerFinishLayout {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerLiveFinishLayout$Companion;", "", "()V", "PARENT", "", "UNSET", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final int PARENT = 0;
    private static final int UNSET = -1;
    private HashMap _$_findViewCache;
    private boolean allowCoverThumbnail;
    private View imageClose;
    private View imageFinish;
    private View layoutNormal;
    private int layoutResourceId;
    private View miniLayout;
    private KTVRecommendListAdapter recommendListAdapter;
    private ViewGroup recyclerRecommend;
    private View textMessage;

    static {
        PlayerLiveFinishLayout.Companion = new Companion(null);
    }

    public PlayerLiveFinishLayout(Context context0) {
        this(context0, null, 2, null);
    }

    public PlayerLiveFinishLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, null, 4, null);
    }

    public PlayerLiveFinishLayout(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public PlayerLiveFinishLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public PlayerLiveFinishLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public PlayerLiveFinishLayout(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public PlayerLiveFinishLayout(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public PlayerLiveFinishLayout(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public PlayerLiveFinishLayout(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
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

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        View view0 = this.miniLayout;
        if(view0 != null) {
            KotlinUtils.gone(view0);
        }
        View view1 = this.layoutNormal;
        if(view1 != null) {
            KotlinUtils.visible(view1);
        }
        if(!this.isNonScaleOption()) {
            View view2 = this.imageFinish;
            if(view2 != null) {
                view2.setScaleX(1.0f);
            }
            View view3 = this.imageFinish;
            if(view3 != null) {
                view3.setScaleY(1.0f);
            }
        }
        Resources resources0 = this.getResources();
        A.checkNotNullExpressionValue(resources0, "resources");
        Configuration configuration0 = resources0.getConfiguration();
        A.checkNotNullExpressionValue(configuration0, "resources.configuration");
        this.updateRecyclerViewLocation(configuration0);
    }

    public final boolean getAllowCoverThumbnail() {
        return this.allowCoverThumbnail;
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public int getLayoutResourceId() {
        return this.layoutResourceId;
    }

    public View getListView() {
        return this.recyclerRecommend;
    }

    private final void init(Context context0, Integer integer0) {
        int v = integer0 == null ? layout.ktv_player_live_finish_layout : ((int)integer0);
        this.layoutResourceId = v;
        View.inflate(context0, v, this);
        this.layoutNormal = this.findViewById(id.ktv_layout_normal);
        this.miniLayout = this.findViewById(id.ktv_layout_mini_finish);
        this.imageFinish = this.findViewById(id.ktv_image_finish);
        this.textMessage = this.findViewById(id.ktv_text_message);
        this.recyclerRecommend = (ViewGroup)this.findViewById(id.ktv_recycler_recommend);
        View view0 = this.findViewById(id.ktv_image_close);
        this.imageClose = view0;
        if(view0 != null) {
            KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
                {
                    PlayerLiveFinishLayout.this = playerLiveFinishLayout0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerLiveFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onCloseButtonClick();
                    }
                }
            }, 1, null);
        }
        ViewGroup viewGroup0 = this.recyclerRecommend instanceof RecyclerView ? this.recyclerRecommend : null;
        if(((RecyclerView)viewGroup0) != null) {
            this.recommendListAdapter = new KTVRecommendListAdapter(new Listener(context0) {
                final Context $context$inlined;

                {
                    PlayerLiveFinishLayout.this = playerLiveFinishLayout0;
                    this.$context$inlined = context0;
                    super();
                }

                @Override  // com.kakao.tv.player.widget.list.KTVRecommendListAdapter$Listener
                public void onClickRecommend(ClipLink clipLink0) {
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerLiveFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onRecommendClipClick(clipLink0);
                    }
                }

                @Override  // com.kakao.tv.player.widget.list.KTVRecommendListAdapter$Listener
                public void onItemViewableImpression(String s) {
                    A.checkNotNullParameter(s, "url");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerLiveFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onRecommendItemViewableImpression(s);
                    }
                }
            });
            int v1 = AndroidUtils.getDimenToPixel(context0, dimen.completion_fullscreen_recommend_pager_padding_left);
            int v2 = AndroidUtils.getDimenToPixel(context0, dimen.completion_recommend_pager_item_padding_right);
            ((RecyclerView)viewGroup0).addItemDecoration(new KTVMarginItemDecoration(v1, AndroidUtils.getDimenToPixel(context0, dimen.completion_recommend_pager_padding_right), v2, false));
            ((RecyclerView)viewGroup0).setAdapter(this.recommendListAdapter);
            ((RecyclerView)viewGroup0).setLayoutManager(new LinearLayoutManager(context0, 0, false));
        }
        this.setOnClickListener(com.kakao.tv.player.widget.PlayerLiveFinishLayout.init.3.INSTANCE);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Lkotlin/L;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.widget.PlayerLiveFinishLayout.init.3 implements View.OnClickListener {
            public static final com.kakao.tv.player.widget.PlayerLiveFinishLayout.init.3 INSTANCE;

            static {
                com.kakao.tv.player.widget.PlayerLiveFinishLayout.init.3.INSTANCE = new com.kakao.tv.player.widget.PlayerLiveFinishLayout.init.3();
            }

            public com.kakao.tv.player.widget.PlayerLiveFinishLayout.init.3() {
                super();
            }

            @Override  // android.view.View$OnClickListener
            public final void onClick(View view0) {
            }
        }

    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        View view0 = this.miniLayout;
        if(view0 != null) {
            KotlinUtils.visible(view0);
        }
        View view1 = this.layoutNormal;
        if(view1 != null) {
            KotlinUtils.gone(view1);
        }
        if(!this.isNonScaleOption()) {
            View view2 = this.imageFinish;
            if(view2 != null) {
                view2.setScaleX(0.5f);
            }
            View view3 = this.imageFinish;
            if(view3 != null) {
                view3.setScaleY(0.5f);
            }
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        View view0 = this.miniLayout;
        if(view0 != null) {
            KotlinUtils.gone(view0);
        }
        View view1 = this.layoutNormal;
        if(view1 != null) {
            KotlinUtils.visible(view1);
        }
        if(!this.isNonScaleOption()) {
            View view2 = this.imageFinish;
            if(view2 != null) {
                view2.setScaleX(1.0f);
            }
            View view3 = this.imageFinish;
            if(view3 != null) {
                view3.setScaleY(1.0f);
            }
        }
        Resources resources0 = this.getResources();
        A.checkNotNullExpressionValue(resources0, "resources");
        Configuration configuration0 = resources0.getConfiguration();
        A.checkNotNullExpressionValue(configuration0, "resources.configuration");
        this.updateRecyclerViewLocation(configuration0);
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public void onChangedCoverThumbnailUrl(String s) {
        if(this.allowCoverThumbnail && s != null && s.length() != 0) {
            View view0 = this.imageFinish instanceof KTVImageView ? this.imageFinish : null;
            if(((KTVImageView)view0) != null) {
                ((KTVImageView)view0).setBackgroundResource(0);
                KTVImageView.loadImage$default(((KTVImageView)view0), s, false, null, 6, null);
            }
        }
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public void onChangedRecommendedVideoList(List list0) {
        A.checkNotNullParameter(list0, "list");
        KTVRecommendListAdapter kTVRecommendListAdapter0 = this.recommendListAdapter;
        if(kTVRecommendListAdapter0 != null) {
            kTVRecommendListAdapter0.setItems(list0);
        }
        Resources resources0 = this.getResources();
        A.checkNotNullExpressionValue(resources0, "resources");
        Configuration configuration0 = resources0.getConfiguration();
        A.checkNotNullExpressionValue(configuration0, "resources.configuration");
        this.updateRecyclerViewLocation(configuration0);
    }

    @Override  // com.kakao.tv.player.listener.OnComponentStateListener
    public void onChangedVisibleCloseButton(boolean z) {
        View view0 = this.imageClose;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, z);
        }
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public void onChangedVisibleRecommendedVideoList(boolean z) {
        ViewGroup viewGroup0 = this.recyclerRecommend;
        if(viewGroup0 != null) {
            KotlinUtils.setVisible(viewGroup0, z);
        }
        Resources resources0 = this.getResources();
        A.checkNotNullExpressionValue(resources0, "resources");
        Configuration configuration0 = resources0.getConfiguration();
        A.checkNotNullExpressionValue(configuration0, "resources.configuration");
        this.updateRecyclerViewLocation(configuration0);
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.updateLayout(configuration0);
        this.updateRecyclerViewLocation(configuration0);
    }

    public final void setAllowCoverThumbnail(boolean z) {
        this.allowCoverThumbnail = z;
    }

    private final void updateLayout(Configuration configuration0) {
        View view0 = this.imageFinish;
        if(view0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            if(!(viewGroup$LayoutParams0 instanceof e)) {
                viewGroup$LayoutParams0 = null;
            }
            if(((e)viewGroup$LayoutParams0) != null) {
                ((e)viewGroup$LayoutParams0).dimensionRatio = configuration0.orientation == 1 ? "H,16:9" : "";
                view0.setLayoutParams(((e)viewGroup$LayoutParams0));
            }
        }
        this.requestLayout();
    }

    public final void updateRecyclerViewLocation(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = null;
        if(this.getScreenMode() != ScreenMode.FULL || configuration0.orientation != 1) {
            View view2 = this.textMessage;
            if(view2 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams3 = view2.getLayoutParams();
                if(!(viewGroup$LayoutParams3 instanceof e)) {
                    viewGroup$LayoutParams3 = null;
                }
                if(((e)viewGroup$LayoutParams3) != null) {
                    View view3 = this.getListView();
                    if(view3 == null || view3.getVisibility() != 0) {
                        ((e)viewGroup$LayoutParams3).bottomToTop = -1;
                        ((e)viewGroup$LayoutParams3).bottomToBottom = 0;
                    }
                    else {
                        View view4 = this.getListView();
                        ((e)viewGroup$LayoutParams3).bottomToTop = view4 == null ? -1 : view4.getId();
                        ((e)viewGroup$LayoutParams3).bottomToBottom = -1;
                    }
                    view2.setLayoutParams(((e)viewGroup$LayoutParams3));
                }
            }
            View view5 = this.getListView();
            if(view5 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams4 = view5.getLayoutParams();
                if(viewGroup$LayoutParams4 instanceof e) {
                    viewGroup$LayoutParams0 = viewGroup$LayoutParams4;
                }
                if(((e)viewGroup$LayoutParams0) != null) {
                    ((e)viewGroup$LayoutParams0).topToBottom = -1;
                    ((e)viewGroup$LayoutParams0).bottomToBottom = 0;
                    view5.setLayoutParams(((e)viewGroup$LayoutParams0));
                }
            }
        }
        else {
            View view0 = this.textMessage;
            if(view0 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams1 = view0.getLayoutParams();
                if(!(viewGroup$LayoutParams1 instanceof e)) {
                    viewGroup$LayoutParams1 = null;
                }
                if(((e)viewGroup$LayoutParams1) != null) {
                    ((e)viewGroup$LayoutParams1).bottomToTop = -1;
                    ((e)viewGroup$LayoutParams1).bottomToBottom = 0;
                    view0.setLayoutParams(((e)viewGroup$LayoutParams1));
                }
            }
            View view1 = this.getListView();
            if(view1 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams2 = view1.getLayoutParams();
                if(viewGroup$LayoutParams2 instanceof e) {
                    viewGroup$LayoutParams0 = viewGroup$LayoutParams2;
                }
                if(((e)viewGroup$LayoutParams0) != null) {
                    ((e)viewGroup$LayoutParams0).topToBottom = id.ktv_text_message;
                    ((e)viewGroup$LayoutParams0).bottomToBottom = -1;
                    view1.setLayoutParams(((e)viewGroup$LayoutParams0));
                }
            }
        }
        this.requestLayout();
    }
}

