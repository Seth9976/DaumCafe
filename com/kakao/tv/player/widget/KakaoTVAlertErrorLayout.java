package com.kakao.tv.player.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001B\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B%\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tB-\b\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\n\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/widget/KakaoTVAlertErrorLayout;", "Lcom/kakao/tv/player/widget/KakaoTVAlertLayout;", "context", "Landroid/content/Context;", "layoutResourceId", "", "(Landroid/content/Context;Ljava/lang/Integer;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILjava/lang/Integer;)V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVAlertErrorLayout extends KakaoTVAlertLayout {
    private HashMap _$_findViewCache;

    public KakaoTVAlertErrorLayout(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, null, 8, null);
    }

    public KakaoTVAlertErrorLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, null, 8, null);
        this.setOnClickListener(com.kakao.tv.player.widget.KakaoTVAlertErrorLayout.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Lkotlin/L;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
        final class com.kakao.tv.player.widget.KakaoTVAlertErrorLayout.1 implements View.OnClickListener {
            public static final com.kakao.tv.player.widget.KakaoTVAlertErrorLayout.1 INSTANCE;

            static {
                com.kakao.tv.player.widget.KakaoTVAlertErrorLayout.1.INSTANCE = new com.kakao.tv.player.widget.KakaoTVAlertErrorLayout.1();
            }

            public com.kakao.tv.player.widget.KakaoTVAlertErrorLayout.1() {
                super();
            }

            @Override  // android.view.View$OnClickListener
            public final void onClick(View view0) {
            }
        }

    }

    public KakaoTVAlertErrorLayout(Context context0, AttributeSet attributeSet0, int v, Integer integer0, int v1, s s0) {
        if((v1 & 8) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, v, integer0);
    }

    public KakaoTVAlertErrorLayout(Context context0, AttributeSet attributeSet0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, integer0);
    }

    public KakaoTVAlertErrorLayout(Context context0, AttributeSet attributeSet0, Integer integer0, int v, s s0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        this(context0, attributeSet0, integer0);
    }

    public KakaoTVAlertErrorLayout(Context context0, Integer integer0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, integer0);
    }

    public KakaoTVAlertErrorLayout(Context context0, Integer integer0, int v, s s0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(context0, integer0);
    }

    @Override  // com.kakao.tv.player.widget.KakaoTVAlertLayout
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

    @Override  // com.kakao.tv.player.widget.KakaoTVAlertLayout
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
}

