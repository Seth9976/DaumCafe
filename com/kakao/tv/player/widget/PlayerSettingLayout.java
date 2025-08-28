package com.kakao.tv.player.widget;

import U7.l;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.TextView;
import androidx.lifecycle.Y;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.common.model.VideoProfile;
import com.kakao.tv.player.R.dimen;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.R.string;
import com.kakao.tv.player.models.VideoQuality;
import com.kakao.tv.player.utils.AccessibilityUtils;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.PlayerQualityUtils;
import com.kakao.tv.player.view.KakaoTVPlayerPresenter;
import com.kakao.tv.player.view.viewmodels.KTVPlayerViewModel;
import com.kakao.tv.player.widget.screensize.KTVScreenSizeLayout;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001<B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u001F\u0010\u000E\u001A\u00020\r2\u000E\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\nH\u0002\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0011J\u001D\u0010\u0015\u001A\u00020\u00142\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00130\nH\u0002\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001A\u00020\r2\u0006\u0010\u0018\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0015\u0010\u001D\u001A\u00020\r2\u0006\u0010\u001C\u001A\u00020\u001B\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0017\u0010!\u001A\u00020\r2\u0006\u0010 \u001A\u00020\u001FH\u0014\u00A2\u0006\u0004\b!\u0010\"J\u000F\u0010#\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b#\u0010\u0011J\u000F\u0010$\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b$\u0010\u0011J\u000F\u0010%\u001A\u00020\rH\u0016\u00A2\u0006\u0004\b%\u0010\u0011R\u0014\u0010\'\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\'\u0010(R\u0014\u0010*\u001A\u00020)8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001A\u00020)8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010-\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b-\u0010(R\u0014\u0010.\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b.\u0010(R\u0014\u0010/\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b/\u0010(R\u0014\u00100\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b0\u0010(R\u0014\u00101\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b1\u0010(R\u0014\u00102\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b2\u0010(R\u0014\u00103\u001A\u00020&8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b3\u0010(R\u0018\u0010\u001C\u001A\u0004\u0018\u00010\u001B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001C\u00104R\u0014\u00105\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001A\u0002078\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b8\u00109R\u001C\u0010:\u001A\b\u0012\u0004\u0012\u00020\u00130\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b:\u0010;\u00A8\u0006="}, d2 = {"Lcom/kakao/tv/player/widget/PlayerSettingLayout;", "Lcom/kakao/tv/player/widget/screensize/KTVScreenSizeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/kakao/tv/player/models/Subtitle;", "list", "Lkotlin/L;", "onChangedSubtitleList", "(Ljava/util/List;)V", "updateQualityLayout", "()V", "updateViewMargins", "Lcom/kakao/tv/player/models/VideoQuality;", "", "getQualityText", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;", "presenter", "setPlayerPresenter", "(Lcom/kakao/tv/player/view/KakaoTVPlayerPresenter;)V", "Lcom/kakao/tv/player/widget/PlayerSettingLayout$OnPlayerSettingLayoutListener;", "listener", "setOnPlayerSettingLayoutListener", "(Lcom/kakao/tv/player/widget/PlayerSettingLayout$OnPlayerSettingLayoutListener;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "minimalize", "normalize", "fullScreen", "Landroid/view/View;", "imageQuality", "Landroid/view/View;", "Landroid/widget/TextView;", "textQualityAuto", "Landroid/widget/TextView;", "textQuality", "textQualityCaption", "imageSubtitle", "textSubtitle", "imageShare", "imageReport", "textShare", "textReport", "Lcom/kakao/tv/player/widget/PlayerSettingLayout$OnPlayerSettingLayoutListener;", "layoutWidthThreshold", "I", "", "canChangeQuality", "Z", "videoQualityList", "Ljava/util/List;", "OnPlayerSettingLayoutListener", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class PlayerSettingLayout extends KTVScreenSizeLayout {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0005\u001A\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u000F\u0010\u0007\u001A\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000F\u0010\b\u001A\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/kakao/tv/player/widget/PlayerSettingLayout$OnPlayerSettingLayoutListener;", "", "Lkotlin/L;", "onClickQuality", "()V", "onClickSubtitle", "onClickShare", "onClickReport", "onClickClose", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface OnPlayerSettingLayoutListener {
        void onClickClose();

        void onClickQuality();

        void onClickReport();

        void onClickShare();

        void onClickSubtitle();
    }

    private HashMap _$_findViewCache;
    private boolean canChangeQuality;
    private final View imageQuality;
    private final View imageReport;
    private final View imageShare;
    private final View imageSubtitle;
    private final int layoutWidthThreshold;
    private OnPlayerSettingLayoutListener listener;
    private final TextView textQuality;
    private final TextView textQualityAuto;
    private final View textQualityCaption;
    private final View textReport;
    private final View textShare;
    private final View textSubtitle;
    private List videoQualityList;

    public PlayerSettingLayout(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public PlayerSettingLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public PlayerSettingLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.layoutWidthThreshold = context0.getResources().getDimensionPixelSize(dimen.ktv_layout_width_size_threshold_dp);
        this.videoQualityList = h0.emptyList();
        View.inflate(context0, layout.ktv_player_setting_layout, this);
        KotlinUtils.clickWithDebounce$default(this, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickClose();
                }
            }
        }, 1, null);
        View view0 = this.findViewById(id.ktv_text_quality);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.ktv_text_quality)");
        this.textQuality = (TextView)view0;
        View view1 = this.findViewById(id.ktv_text_quality_auto);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.ktv_text_quality_auto)");
        this.textQualityAuto = (TextView)view1;
        View view2 = this.findViewById(id.ktv_image_quality);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.ktv_image_quality)");
        this.imageQuality = view2;
        KotlinUtils.clickWithDebounce$default(view2, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickQuality();
                }
            }
        }, 1, null);
        View view3 = this.findViewById(id.ktv_text_quality_caption);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.ktv_text_quality_caption)");
        this.textQualityCaption = view3;
        KotlinUtils.clickWithDebounce$default(view3, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickQuality();
                }
            }
        }, 1, null);
        View view4 = this.findViewById(id.ktv_text_subtitle);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.ktv_text_subtitle)");
        this.imageSubtitle = view4;
        KotlinUtils.clickWithDebounce$default(view4, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickSubtitle();
                }
            }
        }, 1, null);
        View view5 = this.findViewById(id.ktv_text_subtitle_caption);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.ktv_text_subtitle_caption)");
        this.textSubtitle = view5;
        KotlinUtils.clickWithDebounce$default(view5, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickSubtitle();
                }
            }
        }, 1, null);
        View view6 = this.findViewById(id.ktv_text_share);
        A.checkNotNullExpressionValue(view6, "findViewById(R.id.ktv_text_share)");
        this.textShare = view6;
        KotlinUtils.clickWithDebounce$default(view6, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickShare();
                }
            }
        }, 1, null);
        View view7 = this.findViewById(id.ktv_image_share);
        A.checkNotNullExpressionValue(view7, "findViewById(R.id.ktv_image_share)");
        this.imageShare = view7;
        view7.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(context0, string.content_description_shared));
        KotlinUtils.clickWithDebounce$default(view7, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickShare();
                }
            }
        }, 1, null);
        View view8 = this.findViewById(id.ktv_text_report);
        A.checkNotNullExpressionValue(view8, "findViewById(R.id.ktv_text_report)");
        this.textReport = view8;
        KotlinUtils.clickWithDebounce$default(view8, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickReport();
                }
            }
        }, 1, null);
        View view9 = this.findViewById(id.ktv_image_report);
        A.checkNotNullExpressionValue(view9, "findViewById(R.id.ktv_image_report)");
        this.imageReport = view9;
        view9.setContentDescription(AccessibilityUtils.getAccessibilityButtonDescription(context0, string.content_description_report));
        KotlinUtils.clickWithDebounce$default(view9, 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickReport();
                }
            }
        }, 1, null);
        KotlinUtils.clickWithDebounce$default(this.findViewById(id.ktv_image_close), 0L, new l() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0 = PlayerSettingLayout.access$getListener$p(PlayerSettingLayout.this);
                if(playerSettingLayout$OnPlayerSettingLayoutListener0 != null) {
                    playerSettingLayout$OnPlayerSettingLayoutListener0.onClickClose();
                }
            }
        }, 1, null);
        this.updateViewMargins();
    }

    public PlayerSettingLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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

    public static final boolean access$getCanChangeQuality$p(PlayerSettingLayout playerSettingLayout0) {
        return playerSettingLayout0.canChangeQuality;
    }

    public static final OnPlayerSettingLayoutListener access$getListener$p(PlayerSettingLayout playerSettingLayout0) {
        return playerSettingLayout0.listener;
    }

    public static final List access$getVideoQualityList$p(PlayerSettingLayout playerSettingLayout0) {
        return playerSettingLayout0.videoQualityList;
    }

    public static final void access$setListener$p(PlayerSettingLayout playerSettingLayout0, OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0) {
        playerSettingLayout0.listener = playerSettingLayout$OnPlayerSettingLayoutListener0;
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void fullScreen() {
    }

    private final String getQualityText(List list0) {
        Object object1;
        Object object0 = null;
        Iterator iterator0 = list0.iterator();
        while(true) {
            object1 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object2 = iterator0.next();
            if(((VideoQuality)object2).isSelected()) {
                object0 = object2;
                break;
            }
        }
        VideoQuality videoQuality0 = (VideoQuality)object0;
        if(videoQuality0 != null) {
            if(videoQuality0.getVideoProfile() == VideoProfile.AUTO) {
                for(Object object3: list0) {
                    if(((VideoQuality)object3).isPlaying()) {
                        object1 = object3;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(((VideoQuality)object1) != null) {
                    videoQuality0 = (VideoQuality)object1;
                }
                return PlayerQualityUtils.INSTANCE.getQualityFromLabel(videoQuality0.getName());
            }
            return PlayerQualityUtils.INSTANCE.getQualityFromLabel(videoQuality0.getName());
        }
        return "";
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
    }

    private final void onChangedSubtitleList(List list0) {
        if(list0 != null && !list0.isEmpty() && list0.size() != 1) {
            KotlinUtils.visible(this.imageSubtitle);
            KotlinUtils.visible(this.textSubtitle);
            return;
        }
        KotlinUtils.gone(this.imageSubtitle);
        KotlinUtils.gone(this.textSubtitle);
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.updateViewMargins();
    }

    public final void setOnPlayerSettingLayoutListener(OnPlayerSettingLayoutListener playerSettingLayout$OnPlayerSettingLayoutListener0) {
        A.checkNotNullParameter(playerSettingLayout$OnPlayerSettingLayoutListener0, "listener");
        this.listener = playerSettingLayout$OnPlayerSettingLayoutListener0;
    }

    public final void setPlayerPresenter(KakaoTVPlayerPresenter kakaoTVPlayerPresenter0) {
        A.checkNotNullParameter(kakaoTVPlayerPresenter0, "presenter");
        kakaoTVPlayerPresenter0.getCommonViewModel().getScreenMode().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super();
            }

            public final void onChanged(ScreenMode kakaoTVEnums$ScreenMode0) {
                if(kakaoTVEnums$ScreenMode0 != null) {
                    PlayerSettingLayout.this.onChangedScreenMode(kakaoTVEnums$ScreenMode0);
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((ScreenMode)object0));
            }
        });
        KTVPlayerViewModel kTVPlayerViewModel0 = kakaoTVPlayerPresenter0.getPlayerViewModel();
        kTVPlayerViewModel0.getSubtitleList().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((List)object0));
            }

            public final void onChanged(List list0) {
                PlayerSettingLayout.this.onChangedSubtitleList(list0);
            }
        });
        kTVPlayerViewModel0.getCanChangeQuality().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super();
            }

            public final void onChanged(Boolean boolean0) {
                if(boolean0 != null) {
                    PlayerSettingLayout.this.canChangeQuality = boolean0.booleanValue();
                    PlayerSettingLayout.this.updateQualityLayout();
                }
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((Boolean)object0));
            }
        });
        kTVPlayerViewModel0.getVideoQualityList().observe(this.getLifecycleOwner(), new Y() {
            {
                PlayerSettingLayout.this = playerSettingLayout0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((List)object0));
            }

            public final void onChanged(List list0) {
                PlayerSettingLayout playerSettingLayout0 = PlayerSettingLayout.this;
                if(list0 == null) {
                    list0 = h0.emptyList();
                }
                playerSettingLayout0.videoQualityList = list0;
                PlayerSettingLayout.this.updateQualityLayout();
            }
        });
    }

    private final void updateQualityLayout() {
        VideoProfile videoProfile0;
        Object object0 = null;
        Iterator iterator0 = this.videoQualityList.iterator();
        while(true) {
            videoProfile0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object1 = iterator0.next();
            if(((VideoQuality)object1).isSelected()) {
                object0 = object1;
                break;
            }
        }
        if(((VideoQuality)object0) != null) {
            videoProfile0 = ((VideoQuality)object0).getVideoProfile();
        }
        boolean z = true;
        boolean z1 = videoProfile0 == VideoProfile.AUTO;
        KotlinUtils.setVisible(this.imageQuality, this.canChangeQuality);
        TextView textView0 = this.textQualityAuto;
        if(!this.canChangeQuality || !z1) {
            z = false;
        }
        KotlinUtils.setVisible(textView0, z);
        KotlinUtils.setVisible(this.textQuality, this.canChangeQuality);
        KotlinUtils.setVisible(this.textQualityCaption, this.canChangeQuality);
        int v = this.getResources().getDimensionPixelSize((z1 ? dimen.ktv_quality_text_size_auto : dimen.ktv_quality_text_size));
        this.textQuality.setTextSize(0, ((float)v));
        String s = this.getQualityText(this.videoQualityList);
        this.textQuality.setText(s);
    }

    private final void updateViewMargins() {
        Resources resources0 = this.getResources();
        Resources resources1 = this.getResources();
        A.checkNotNullExpressionValue(resources1, "resources");
        int v = resources0.getDimensionPixelSize((resources1.getDisplayMetrics().widthPixels > this.layoutWidthThreshold ? dimen.ktv_setting_button_margin : dimen.ktv_setting_button_margin_small));
        View view0 = this.imageQuality;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = null;
        if(!(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams0 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams1 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0;
        if(viewGroup$MarginLayoutParams1 == null) {
            viewGroup$MarginLayoutParams1 = null;
        }
        else {
            viewGroup$MarginLayoutParams1.setMarginEnd(v);
        }
        view0.setLayoutParams(viewGroup$MarginLayoutParams1);
        View view1 = this.imageSubtitle;
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = view1.getLayoutParams();
        if(!(viewGroup$LayoutParams1 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams1 = null;
        }
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams2 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams1;
        if(viewGroup$MarginLayoutParams2 == null) {
            viewGroup$MarginLayoutParams2 = null;
        }
        else {
            viewGroup$MarginLayoutParams2.setMarginEnd(v);
        }
        view1.setLayoutParams(viewGroup$MarginLayoutParams2);
        View view2 = this.imageShare;
        ViewGroup.LayoutParams viewGroup$LayoutParams2 = view2.getLayoutParams();
        if(!(viewGroup$LayoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            viewGroup$LayoutParams2 = null;
        }
        if(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2) != null) {
            ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2).setMarginEnd(v);
            viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)viewGroup$LayoutParams2;
        }
        view2.setLayoutParams(viewGroup$MarginLayoutParams0);
    }
}

