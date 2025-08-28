package com.kakao.tv.player.widget;

import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.models.impression.ClipLink;
import com.kakao.tv.player.utils.AndroidUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.widget.decoration.KTVMarginItemDecoration;
import com.kakao.tv.player.widget.list.KTVRecommendListAdapter.Listener;
import com.kakao.tv.player.widget.list.KTVRecommendListAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 82\u00020\u0001:\u00018B\u001D\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\'\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\nB/\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\fJ\u000F\u0010\r\u001A\u00020\u0004H\u0014\u00A2\u0006\u0004\b\r\u0010\u000EJ\u001D\u0010\u0013\u001A\u00020\u00122\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FH\u0016\u00A2\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001A\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u0018J\u0017\u0010\u001D\u001A\u00020\u00122\u0006\u0010\u001C\u001A\u00020\u001BH\u0016\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010\u001F\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u000F\u0010!\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b!\u0010 J\u000F\u0010\"\u001A\u00020\u0012H\u0016\u00A2\u0006\u0004\b\"\u0010 J\u000F\u0010#\u001A\u00020\u0012H\u0004\u00A2\u0006\u0004\b#\u0010 J#\u0010%\u001A\u00020\u00122\u0006\u0010\u0003\u001A\u00020\u00022\n\b\u0001\u0010$\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b%\u0010\u0007R\u0018\u0010\'\u001A\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\'\u0010(R\u0018\u0010)\u001A\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010(R\u0018\u0010*\u001A\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010+\u001A\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010(R\u0018\u0010,\u001A\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b,\u0010(R\u0018\u0010.\u001A\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001A\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001A\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001A\u00020\u00048\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0005\u001A\u00020\u00048\u0002@\u0002X\u0083\u000E\u00A2\u0006\u0006\n\u0004\b\u0005\u00107\u00A8\u00069"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerVodFinishLayout;", "Lcom/kakao/tv/player/widget/BasePlayerFinishLayout;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "getLayoutResourceId", "()I", "", "Lcom/kakao/tv/player/models/impression/ClipLink;", "list", "Lkotlin/L;", "onChangedRecommendedVideoList", "(Ljava/util/List;)V", "", "visible", "onChangedVisibleReplayButton", "(Z)V", "onChangedVisibleRecommendedVideoList", "onChangedVisibleCloseButton", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "minimalize", "()V", "normalize", "fullScreen", "updateRecyclerViewLocation", "resourceId", "init", "Landroid/view/View;", "layoutNormal", "Landroid/view/View;", "imageClose", "imageShare", "imageMiniReplay", "textReplay", "Landroid/view/ViewGroup;", "recyclerRecommend", "Landroid/view/ViewGroup;", "Lcom/kakao/tv/player/widget/decoration/KTVMarginItemDecoration;", "marginItemDecoration", "Lcom/kakao/tv/player/widget/decoration/KTVMarginItemDecoration;", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter;", "recommendListAdapter", "Lcom/kakao/tv/player/widget/list/KTVRecommendListAdapter;", "screenWidth", "I", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class PlayerVodFinishLayout extends BasePlayerFinishLayout {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerVodFinishLayout$Companion;", "", "()V", "PARENT", "", "UNSET", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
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
    private View imageClose;
    private View imageMiniReplay;
    private View imageShare;
    private View layoutNormal;
    private int layoutResourceId;
    private KTVMarginItemDecoration marginItemDecoration;
    private KTVRecommendListAdapter recommendListAdapter;
    private ViewGroup recyclerRecommend;
    private int screenWidth;
    private View textReplay;

    static {
        PlayerVodFinishLayout.Companion = new Companion(null);
    }

    public PlayerVodFinishLayout(Context context0) {
        this(context0, null, 2, null);
    }

    public PlayerVodFinishLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, null, 4, null);
    }

    public PlayerVodFinishLayout(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public PlayerVodFinishLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        int v1 = this.getResources().getDimensionPixelSize(dimen.completion_recommend_pager_padding_left);
        Context context1 = this.getContext();
        A.checkNotNullExpressionValue(context1, "context");
        this.screenWidth = (int)(((double)(AndroidUtils.getScreenWidth(context1) / 10 + v1)) * 0.5);
        this.init(context0, integer0);
    }

    public PlayerVodFinishLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public PlayerVodFinishLayout(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public PlayerVodFinishLayout(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public PlayerVodFinishLayout(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public PlayerVodFinishLayout(Context context0, Integer integer0, int v, s s0) {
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

    public static final void access$setRecyclerRecommend$p(PlayerVodFinishLayout playerVodFinishLayout0, ViewGroup viewGroup0) {
        playerVodFinishLayout0.recyclerRecommend = viewGroup0;
    }

    public static final void access$setScreenMode$p(PlayerVodFinishLayout playerVodFinishLayout0, ScreenMode kakaoTVEnums$ScreenMode0) {
        playerVodFinishLayout0.setScreenMode(kakaoTVEnums$ScreenMode0);
    }

    public static final void access$setScreenWidth$p(PlayerVodFinishLayout playerVodFinishLayout0, int v) {
        playerVodFinishLayout0.screenWidth = v;
    }

    public static final void access$setTextReplay$p(PlayerVodFinishLayout playerVodFinishLayout0, View view0) {
        playerVodFinishLayout0.textReplay = view0;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
        View view0 = this.imageMiniReplay;
        if(view0 != null) {
            KotlinUtils.gone(view0);
        }
        View view1 = this.layoutNormal;
        if(view1 != null) {
            KotlinUtils.visible(view1);
        }
        this.updateRecyclerViewLocation();
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public int getLayoutResourceId() {
        return this.layoutResourceId;
    }

    private final void init(Context context0, Integer integer0) {
        int v = integer0 == null ? layout.ktv_player_vod_finish_layout : ((int)integer0);
        this.layoutResourceId = v;
        View.inflate(context0, v, this);
        this.layoutNormal = this.findViewById(id.ktv_layout_normal);
        View view0 = this.findViewById(id.ktv_image_close);
        this.imageClose = view0;
        if(view0 != null) {
            KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
                {
                    PlayerVodFinishLayout.this = playerVodFinishLayout0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerVodFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onCloseButtonClick();
                    }
                }
            }, 1, null);
        }
        View view1 = this.findViewById(id.ktv_btn_mini_replay);
        this.imageMiniReplay = view1;
        if(view1 != null) {
            KotlinUtils.clickWithDebounce$default(view1, 0L, new l() {
                {
                    PlayerVodFinishLayout.this = playerVodFinishLayout0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerVodFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onReplayButtonClick();
                    }
                }
            }, 1, null);
        }
        View view2 = this.findViewById(id.ktv_text_replay);
        this.textReplay = view2;
        if(view2 != null) {
            KotlinUtils.clickWithDebounce$default(view2, 0L, new l() {
                {
                    PlayerVodFinishLayout.this = playerVodFinishLayout0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerVodFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onReplayButtonClick();
                    }
                }
            }, 1, null);
        }
        View view3 = this.findViewById(id.ktv_image_share);
        this.imageShare = view3;
        if(view3 != null) {
            KotlinUtils.clickWithDebounce$default(view3, 0L, new l() {
                {
                    PlayerVodFinishLayout.this = playerVodFinishLayout0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerVodFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onShareButtonClick();
                    }
                }
            }, 1, null);
        }
        ViewGroup viewGroup0 = (ViewGroup)this.findViewById(id.ktv_recycler_recommend);
        this.recyclerRecommend = viewGroup0;
        if(!(viewGroup0 instanceof RecyclerView)) {
            viewGroup0 = null;
        }
        if(((RecyclerView)viewGroup0) != null) {
            int v1 = AndroidUtils.getDimenToPixel(context0, dimen.completion_fullscreen_recommend_pager_padding_left);
            int v2 = AndroidUtils.getDimenToPixel(context0, dimen.completion_recommend_pager_item_padding_right);
            this.marginItemDecoration = new KTVMarginItemDecoration(v1, AndroidUtils.getDimenToPixel(context0, dimen.completion_recommend_pager_padding_right), v2, false);
            KTVRecommendListAdapter kTVRecommendListAdapter0 = new KTVRecommendListAdapter(new Listener(context0) {
                final Context $context$inlined;

                {
                    PlayerVodFinishLayout.this = playerVodFinishLayout0;
                    this.$context$inlined = context0;
                    super();
                }

                @Override  // com.kakao.tv.player.widget.list.KTVRecommendListAdapter$Listener
                public void onClickRecommend(ClipLink clipLink0) {
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerVodFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onRecommendClipClick(clipLink0);
                    }
                }

                @Override  // com.kakao.tv.player.widget.list.KTVRecommendListAdapter$Listener
                public void onItemViewableImpression(String s) {
                    A.checkNotNullParameter(s, "url");
                    PlayerCompletionLayoutListener basePlayerFinishLayout$PlayerCompletionLayoutListener0 = PlayerVodFinishLayout.this.getListener();
                    if(basePlayerFinishLayout$PlayerCompletionLayoutListener0 != null) {
                        basePlayerFinishLayout$PlayerCompletionLayoutListener0.onRecommendItemViewableImpression(s);
                    }
                }
            });
            this.recommendListAdapter = kTVRecommendListAdapter0;
            ((RecyclerView)viewGroup0).setAdapter(kTVRecommendListAdapter0);
            KTVMarginItemDecoration kTVMarginItemDecoration0 = this.marginItemDecoration;
            if(kTVMarginItemDecoration0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ItemDecoration");
            }
            ((RecyclerView)viewGroup0).addItemDecoration(kTVMarginItemDecoration0);
            ((RecyclerView)viewGroup0).setLayoutManager(new LinearLayoutManager(context0, 0, false));
            ((RecyclerView)viewGroup0).addOnScrollListener(new k1(context0) {
                final Context $context$inlined;

                {
                    PlayerVodFinishLayout.this = playerVodFinishLayout0;
                    this.$context$inlined = context0;
                    super();
                }

                @Override  // androidx.recyclerview.widget.k1
                public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
                    A.checkNotNullParameter(recyclerView0, "recyclerView");
                    float f = ((float)recyclerView0.computeHorizontalScrollOffset()) / ((float)PlayerVodFinishLayout.this.screenWidth);
                    float f1 = 1.0f;
                    if(f > 1.0f) {
                        f = 1.0f;
                    }
                    if(PlayerVodFinishLayout.this.getScreenMode() != ScreenMode.FULL) {
                        f1 = 1.0f - f;
                    }
                    View view0 = PlayerVodFinishLayout.this.textReplay;
                    if(view0 != null) {
                        view0.setAlpha(f1);
                    }
                    if(((double)f1) >= 0.7) {
                        View view1 = PlayerVodFinishLayout.this.textReplay;
                        if(view1 != null) {
                            view1.bringToFront();
                        }
                    }
                    else {
                        ViewGroup viewGroup0 = PlayerVodFinishLayout.this.recyclerRecommend;
                        if(viewGroup0 != null) {
                            viewGroup0.bringToFront();
                        }
                    }
                }
            });
        }
        this.setOnClickListener(com.kakao.tv.player.widget.PlayerVodFinishLayout.init.6.INSTANCE);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Lkotlin/L;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.widget.PlayerVodFinishLayout.init.6 implements View.OnClickListener {
            public static final com.kakao.tv.player.widget.PlayerVodFinishLayout.init.6 INSTANCE;

            static {
                com.kakao.tv.player.widget.PlayerVodFinishLayout.init.6.INSTANCE = new com.kakao.tv.player.widget.PlayerVodFinishLayout.init.6();
            }

            public com.kakao.tv.player.widget.PlayerVodFinishLayout.init.6() {
                super();
            }

            @Override  // android.view.View$OnClickListener
            public final void onClick(View view0) {
            }
        }

    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        View view0 = this.imageMiniReplay;
        if(view0 != null) {
            KotlinUtils.visible(view0);
        }
        View view1 = this.layoutNormal;
        if(view1 != null) {
            KotlinUtils.gone(view1);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        View view0 = this.imageMiniReplay;
        if(view0 != null) {
            KotlinUtils.gone(view0);
        }
        View view1 = this.layoutNormal;
        if(view1 != null) {
            KotlinUtils.visible(view1);
        }
        this.updateRecyclerViewLocation();
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public void onChangedRecommendedVideoList(List list0) {
        A.checkNotNullParameter(list0, "list");
        KTVRecommendListAdapter kTVRecommendListAdapter0 = this.recommendListAdapter;
        if(kTVRecommendListAdapter0 != null) {
            kTVRecommendListAdapter0.setItems(list0);
        }
        this.updateRecyclerViewLocation();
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
        if(this.imageMiniReplay == null || this.imageMiniReplay.getVisibility() != 0) {
            ViewGroup viewGroup0 = this.recyclerRecommend;
            if(viewGroup0 != null) {
                KotlinUtils.setVisible(viewGroup0, z);
            }
        }
        this.updateRecyclerViewLocation();
    }

    @Override  // com.kakao.tv.player.widget.BasePlayerFinishLayout
    public void onChangedVisibleReplayButton(boolean z) {
        View view0 = this.textReplay;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, z);
        }
        this.updateRecyclerViewLocation();
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.updateRecyclerViewLocation();
    }

    public final void updateRecyclerViewLocation() {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = null;
        int v = 0;
        if(this.getScreenMode() == ScreenMode.FULL || (this.recyclerRecommend == null || this.recyclerRecommend.getVisibility() != 0)) {
            Resources resources0 = this.getResources();
            A.checkNotNullExpressionValue(resources0, "resources");
            boolean z = resources0.getConfiguration().orientation == 2;
            View view2 = this.textReplay;
            if(view2 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams3 = view2.getLayoutParams();
                if(!(viewGroup$LayoutParams3 instanceof e)) {
                    viewGroup$LayoutParams3 = null;
                }
                if(((e)viewGroup$LayoutParams3) != null) {
                    if(!z || (this.recyclerRecommend == null || this.recyclerRecommend.getVisibility() != 0)) {
                        ((e)viewGroup$LayoutParams3).bottomToTop = -1;
                        ((e)viewGroup$LayoutParams3).bottomToBottom = 0;
                    }
                    else {
                        ((e)viewGroup$LayoutParams3).bottomToTop = this.recyclerRecommend == null ? -1 : this.recyclerRecommend.getId();
                        ((e)viewGroup$LayoutParams3).bottomToBottom = -1;
                    }
                    ((e)viewGroup$LayoutParams3).endToEnd = 0;
                    view2.setLayoutParams(((e)viewGroup$LayoutParams3));
                }
            }
            ViewGroup viewGroup1 = this.recyclerRecommend;
            if(viewGroup1 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams4 = viewGroup1.getLayoutParams();
                if(viewGroup$LayoutParams4 instanceof e) {
                    viewGroup$LayoutParams0 = viewGroup$LayoutParams4;
                }
                if(((e)viewGroup$LayoutParams0) != null) {
                    if(z) {
                        ((e)viewGroup$LayoutParams0).bottomToBottom = 0;
                        ((e)viewGroup$LayoutParams0).topToTop = -1;
                        ((e)viewGroup$LayoutParams0).topToBottom = -1;
                        ((e)viewGroup$LayoutParams0).bottomMargin = viewGroup1.getResources().getDimensionPixelOffset(dimen.completion_recycler_view_bottom_margin);
                        ((e)viewGroup$LayoutParams0).topMargin = 0;
                    }
                    else {
                        ((e)viewGroup$LayoutParams0).bottomToBottom = -1;
                        ((e)viewGroup$LayoutParams0).topToBottom = id.ktv_text_replay;
                        ((e)viewGroup$LayoutParams0).topToTop = -1;
                        ((e)viewGroup$LayoutParams0).bottomMargin = 0;
                        ((e)viewGroup$LayoutParams0).topMargin = viewGroup1.getResources().getDimensionPixelOffset(dimen.completion_recycler_view_top_margin);
                    }
                    ((e)viewGroup$LayoutParams0).height = viewGroup1.getResources().getDimensionPixelOffset(dimen.completion_recommend_item_height_full);
                    viewGroup1.setLayoutParams(((e)viewGroup$LayoutParams0));
                }
            }
            KTVMarginItemDecoration kTVMarginItemDecoration2 = this.marginItemDecoration;
            if(kTVMarginItemDecoration2 != null) {
                kTVMarginItemDecoration2.setFirstMargin(this.getResources().getDimensionPixelSize(dimen.completion_fullscreen_recommend_pager_padding_left));
            }
            KTVMarginItemDecoration kTVMarginItemDecoration3 = this.marginItemDecoration;
            if(kTVMarginItemDecoration3 != null) {
                kTVMarginItemDecoration3.setLastMargin(this.getResources().getDimensionPixelSize(dimen.completion_fullscreen_recommend_pager_padding_left));
            }
        }
        else {
            View view0 = this.textReplay;
            if(view0 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams1 = view0.getLayoutParams();
                if(!(viewGroup$LayoutParams1 instanceof e)) {
                    viewGroup$LayoutParams1 = null;
                }
                if(((e)viewGroup$LayoutParams1) != null) {
                    ((e)viewGroup$LayoutParams1).bottomToTop = -1;
                    ((e)viewGroup$LayoutParams1).bottomToBottom = 0;
                    ((e)viewGroup$LayoutParams1).endToEnd = this.recyclerRecommend == null || this.recyclerRecommend.getVisibility() != 0 ? 0 : -1;
                    view0.measure(View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 0));
                    view0.setLayoutParams(((e)viewGroup$LayoutParams1));
                }
            }
            ViewGroup viewGroup0 = this.recyclerRecommend;
            if(viewGroup0 != null) {
                ViewGroup.LayoutParams viewGroup$LayoutParams2 = viewGroup0.getLayoutParams();
                if(viewGroup$LayoutParams2 instanceof e) {
                    viewGroup$LayoutParams0 = viewGroup$LayoutParams2;
                }
                if(((e)viewGroup$LayoutParams0) != null) {
                    ((e)viewGroup$LayoutParams0).bottomToBottom = 0;
                    ((e)viewGroup$LayoutParams0).topToBottom = -1;
                    ((e)viewGroup$LayoutParams0).topToTop = 0;
                    ((e)viewGroup$LayoutParams0).bottomMargin = 0;
                    ((e)viewGroup$LayoutParams0).topMargin = 0;
                    ((e)viewGroup$LayoutParams0).height = viewGroup0.getResources().getDimensionPixelOffset(dimen.completion_recommend_item_height_normal);
                    viewGroup0.setLayoutParams(((e)viewGroup$LayoutParams0));
                }
            }
            KTVMarginItemDecoration kTVMarginItemDecoration0 = this.marginItemDecoration;
            if(kTVMarginItemDecoration0 != null) {
                View view1 = this.textReplay;
                if(view1 != null) {
                    v = view1.getMeasuredWidth();
                }
                kTVMarginItemDecoration0.setFirstMargin(v);
            }
            KTVMarginItemDecoration kTVMarginItemDecoration1 = this.marginItemDecoration;
            if(kTVMarginItemDecoration1 != null) {
                kTVMarginItemDecoration1.setLastMargin(this.getResources().getDimensionPixelSize(dimen.completion_recommend_pager_padding_top));
            }
        }
        KTVRecommendListAdapter kTVRecommendListAdapter0 = this.recommendListAdapter;
        if(kTVRecommendListAdapter0 != null) {
            kTVRecommendListAdapter0.notifyDataSetChanged();
        }
        this.requestLayout();
    }
}

