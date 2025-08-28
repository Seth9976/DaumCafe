package com.kakao.tv.player.view.cover;

import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.kakao.tv.common.model.KakaoTVEnums.ScreenMode;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.utils.KotlinUtils;
import com.kakao.tv.player.utils.TimeUtil;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000F\b\u0016\u0018\u00002\u00020\u0001B\u001D\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007B\'\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\nB/\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\n\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u0006\u0010\fJ#\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0003\u001A\u00020\u00022\n\b\u0001\u0010\r\u001A\u0004\u0018\u00010\u0004H\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0007J\u000F\u0010\u0010\u001A\u00020\u0004H\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001A\u00020\u000E2\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\u00020\u000E2\u0006\u0010\u001A\u001A\u00020\u0019H\u0016\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0017\u0010\u001F\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b\u001F\u0010 J\u0017\u0010!\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b\"\u0010 J\u0017\u0010#\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b#\u0010 J\u0017\u0010$\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u001DH\u0016\u00A2\u0006\u0004\b$\u0010 J\u000F\u0010%\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b%\u0010\u0013J\u000F\u0010&\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b&\u0010\u0013J\u000F\u0010\'\u001A\u00020\u000EH\u0016\u00A2\u0006\u0004\b\'\u0010\u0013R\u0018\u0010)\u001A\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001A\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010,\u001A\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010-\u001A\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b-\u0010*R\u0018\u0010.\u001A\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010*R\u0018\u0010/\u001A\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b/\u0010*R\u0016\u00100\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b2\u00101R\u0016\u00103\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b3\u00101R\u0016\u00104\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b4\u00101R\u0016\u00105\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b5\u00101R\u0016\u0010\u0005\u001A\u00020\u00048\u0002@\u0002X\u0083\u000E\u00A2\u0006\u0006\n\u0004\b\u0005\u00106\u00A8\u00067"}, d2 = {"Lcom/kakao/tv/player/view/cover/KakaoTVPlayerCoverView;", "Lcom/kakao/tv/player/view/cover/BaseKakaoTVPlayerCoverView;", "Landroid/content/Context;", "context", "", "layoutResourceId", "<init>", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "resourceId", "Lkotlin/L;", "init", "getLayoutResourceId", "()I", "show", "()V", "hide", "", "title", "onChangedCoverTextTitle", "(Ljava/lang/String;)V", "", "duration", "onChangedCoverTextDuration", "(J)V", "", "visible", "onChangedCoverTextDurationVisible", "(Z)V", "onChangedCoverImageLiveIconVisible", "onChangedCoverTextTitleVisible", "onChangedCoverImageHDVisible", "onChangedVisibleCloseButton", "minimalize", "normalize", "fullScreen", "Landroid/view/View;", "textDuration", "Landroid/view/View;", "textTitle", "imagePlayBtn", "imageClose", "imageLiveIcon", "imageHD", "isDurationVisible", "Z", "isTitleVisible", "isCloseVisible", "isLiveIconVisible", "isHdVisible", "I", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public class KakaoTVPlayerCoverView extends BaseKakaoTVPlayerCoverView {
    private HashMap _$_findViewCache;
    private View imageClose;
    private View imageHD;
    private View imageLiveIcon;
    private View imagePlayBtn;
    private boolean isCloseVisible;
    private boolean isDurationVisible;
    private boolean isHdVisible;
    private boolean isLiveIconVisible;
    private boolean isTitleVisible;
    private int layoutResourceId;
    private View textDuration;
    private View textTitle;

    public KakaoTVPlayerCoverView(Context context0) {
        this(context0, null, 2, null);
    }

    public KakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, null, 4, null);
    }

    public KakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init(context0, integer0);
    }

    public KakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVPlayerCoverView(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVPlayerCoverView(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVPlayerCoverView(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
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
        View view0 = this.textDuration;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.isDurationVisible);
        }
        View view1 = this.textTitle;
        if(view1 != null) {
            KotlinUtils.setVisible(view1, this.isTitleVisible);
        }
        View view2 = this.imageClose;
        if(view2 != null) {
            KotlinUtils.setVisible(view2, this.isCloseVisible);
        }
        View view3 = this.imageLiveIcon;
        if(view3 != null) {
            KotlinUtils.setVisible(view3, this.isLiveIconVisible);
        }
        View view4 = this.imageHD;
        if(view4 != null) {
            KotlinUtils.setVisible(view4, this.isHdVisible);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public int getLayoutResourceId() {
        return this.layoutResourceId;
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void hide() {
        KotlinUtils.gone(this);
    }

    private final void init(Context context0, Integer integer0) {
        int v = integer0 == null ? layout.ktv_player_cover_layout : ((int)integer0);
        this.layoutResourceId = v;
        View.inflate(context0, v, this);
        this.textDuration = this.findViewById(id.ktv_player_cover_duration_txt);
        this.textTitle = this.findViewById(id.ktv_text_cover_title);
        View view0 = this.findViewById(id.ktv_player_cover_play_btn);
        this.imagePlayBtn = view0;
        if(view0 != null) {
            KotlinUtils.clickWithDebounce$default(view0, 0L, new l() {
                {
                    KakaoTVPlayerCoverView.this = kakaoTVPlayerCoverView0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerCoverViewListener baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0 = KakaoTVPlayerCoverView.this.getListener();
                    if(baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0 != null) {
                        baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0.onClickPlayPause();
                    }
                }
            }, 1, null);
        }
        View view1 = this.findViewById(id.ktv_image_close);
        this.imageClose = view1;
        if(view1 != null) {
            KotlinUtils.clickWithDebounce$default(view1, 0L, new l() {
                {
                    KakaoTVPlayerCoverView.this = kakaoTVPlayerCoverView0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerCoverViewListener baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0 = KakaoTVPlayerCoverView.this.getListener();
                    if(baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0 != null) {
                        baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0.onClickClose();
                    }
                }
            }, 1, null);
        }
        this.imageLiveIcon = this.findViewById(id.ktv_image_live_icon);
        View view2 = this.findViewById(id.ktv_image_cover_hd);
        this.imageHD = view2;
        if(view2 != null) {
            KotlinUtils.clickWithDebounce$default(view2, 0L, new l() {
                {
                    KakaoTVPlayerCoverView.this = kakaoTVPlayerCoverView0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((View)object0));
                    return L.INSTANCE;
                }

                public final void invoke(View view0) {
                    A.checkNotNullParameter(view0, "it");
                    OnKakaoTVPlayerCoverViewListener baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0 = KakaoTVPlayerCoverView.this.getListener();
                    if(baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0 != null) {
                        baseKakaoTVPlayerCoverView$OnKakaoTVPlayerCoverViewListener0.onClickHD();
                    }
                }
            }, 1, null);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void minimalize() {
        View view0 = this.textDuration;
        if(view0 != null) {
            KotlinUtils.gone(view0);
        }
        View view1 = this.textTitle;
        if(view1 != null) {
            KotlinUtils.gone(view1);
        }
        View view2 = this.imageClose;
        if(view2 != null) {
            KotlinUtils.gone(view2);
        }
        View view3 = this.imageLiveIcon;
        if(view3 != null) {
            KotlinUtils.gone(view3);
        }
        View view4 = this.imageHD;
        if(view4 != null) {
            KotlinUtils.gone(view4);
        }
    }

    @Override  // com.kakao.tv.player.listener.OnScreenSizeListener
    public void normalize() {
        View view0 = this.textDuration;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.isDurationVisible);
        }
        View view1 = this.textTitle;
        if(view1 != null) {
            KotlinUtils.setVisible(view1, this.isTitleVisible);
        }
        View view2 = this.imageClose;
        if(view2 != null) {
            KotlinUtils.setVisible(view2, this.isCloseVisible);
        }
        View view3 = this.imageLiveIcon;
        if(view3 != null) {
            KotlinUtils.setVisible(view3, this.isLiveIconVisible);
        }
        View view4 = this.imageHD;
        if(view4 != null) {
            KotlinUtils.setVisible(view4, this.isHdVisible);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedCoverImageHDVisible(boolean z) {
        this.isHdVisible = z;
        View view0 = this.imageHD;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.getScreenMode() != ScreenMode.MINI && z);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedCoverImageLiveIconVisible(boolean z) {
        this.isLiveIconVisible = z;
        View view0 = this.imageLiveIcon;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.getScreenMode() != ScreenMode.MINI && z);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedCoverTextDuration(long v) {
        View view0 = this.textDuration instanceof TextView ? this.textDuration : null;
        if(((TextView)view0) != null) {
            ((TextView)view0).setText(TimeUtil.timeToString(v * 1000L));
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedCoverTextDurationVisible(boolean z) {
        this.isDurationVisible = z;
        View view0 = this.textDuration;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.getScreenMode() != ScreenMode.MINI && z);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedCoverTextTitle(String s) {
        A.checkNotNullParameter(s, "title");
        View view0 = this.textTitle instanceof TextView ? this.textTitle : null;
        if(((TextView)view0) != null) {
            ((TextView)view0).setText(s);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedCoverTextTitleVisible(boolean z) {
        this.isTitleVisible = z;
        View view0 = this.textTitle;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.getScreenMode() != ScreenMode.MINI && z);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void onChangedVisibleCloseButton(boolean z) {
        this.isCloseVisible = z;
        View view0 = this.imageClose;
        if(view0 != null) {
            KotlinUtils.setVisible(view0, this.getScreenMode() != ScreenMode.MINI && z);
        }
    }

    @Override  // com.kakao.tv.player.view.cover.BaseKakaoTVPlayerCoverView
    public void show() {
        KotlinUtils.visible(this);
    }
}

