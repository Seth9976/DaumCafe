package com.kakao.tv.player.view.cover;

import U7.l;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.S;
import androidx.lifecycle.Y;
import com.kakao.tv.player.R.id;
import com.kakao.tv.player.R.layout;
import com.kakao.tv.player.utils.KotlinUtils;
import java.util.HashMap;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002%&B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\fH\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\u0015\u0010\u0013\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0010R\u0018\u0010\u0012\u001A\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R$\u0010\u0018\u001A\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\"\u0010 \u001A\u0010\u0012\f\u0012\n \u001F*\u0004\u0018\u00010\n0\n0\u001E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010#\u001A\u00020\"8F¢\u0006\u0006\u001A\u0004\b#\u0010$¨\u0006\'"}, d2 = {"Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "message", "Lkotlin/L;", "setGuideMessage", "(Ljava/lang/String;)V", "startAnimation", "()V", "Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$ViewModel;", "viewModel", "bind", "(Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$ViewModel;)V", "onDetachedFromWindow", "Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$ViewModel;", "Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$Listener;", "listener", "Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$Listener;", "getListener", "()Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$Listener;", "setListener", "(Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$Listener;)V", "Landroidx/lifecycle/Y;", "kotlin.jvm.PlatformType", "guideMessageObserver", "Landroidx/lifecycle/Y;", "", "isVisible", "()Z", "Listener", "ViewModel", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVPreviewDecorView extends ConstraintLayout {
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$Listener;", "", "Lkotlin/L;", "onClickPurchase", "()V", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface Listener {
        void onClickPurchase();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001A\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/tv/player/view/cover/KakaoTVPreviewDecorView$ViewModel;", "", "Landroidx/lifecycle/S;", "", "getGuideMessage", "()Landroidx/lifecycle/S;", "guideMessage", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public interface ViewModel {
        S getGuideMessage();
    }

    private HashMap _$_findViewCache;
    private final Y guideMessageObserver;
    private Listener listener;
    private ViewModel viewModel;

    public KakaoTVPreviewDecorView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public KakaoTVPreviewDecorView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public KakaoTVPreviewDecorView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        View.inflate(context0, layout.ktv_player_tvod_preview_layout, this);
        KotlinUtils.clickWithDebounce$default(((TextView)this._$_findCachedViewById(id.ktv_button_purchase)), 0L, new l() {
            {
                KakaoTVPreviewDecorView.this = kakaoTVPreviewDecorView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((View)object0));
                return L.INSTANCE;
            }

            public final void invoke(View view0) {
                A.checkNotNullParameter(view0, "it");
                Listener kakaoTVPreviewDecorView$Listener0 = KakaoTVPreviewDecorView.this.getListener();
                if(kakaoTVPreviewDecorView$Listener0 != null) {
                    kakaoTVPreviewDecorView$Listener0.onClickPurchase();
                }
            }
        }, 1, null);
        this.guideMessageObserver = new KakaoTVPreviewDecorView.sam.androidx_lifecycle_Observer.0(new l() {
            {
                super(1, kakaoTVPreviewDecorView0, KakaoTVPreviewDecorView.class, "setGuideMessage", "setGuideMessage(Ljava/lang/String;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((String)object0));
                return L.INSTANCE;
            }

            public final void invoke(String s) {
                A.checkNotNullParameter(s, "p1");
                KakaoTVPreviewDecorView.access$setGuideMessage(((KakaoTVPreviewDecorView)this.receiver), s);
            }
        });
    }

    public KakaoTVPreviewDecorView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap0 = this._$_findViewCache;
        if(hashMap0 != null) {
            hashMap0.clear();
        }
    }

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

    public static final void access$setGuideMessage(KakaoTVPreviewDecorView kakaoTVPreviewDecorView0, String s) {
        kakaoTVPreviewDecorView0.setGuideMessage(s);
    }

    public final void bind(ViewModel kakaoTVPreviewDecorView$ViewModel0) {
        A.checkNotNullParameter(kakaoTVPreviewDecorView$ViewModel0, "viewModel");
        this.viewModel = kakaoTVPreviewDecorView$ViewModel0;
        kakaoTVPreviewDecorView$ViewModel0.getGuideMessage().observeForever(this.guideMessageObserver);
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final boolean isVisible() {
        return this.getVisibility() == 0;
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewModel kakaoTVPreviewDecorView$ViewModel0 = this.viewModel;
        if(kakaoTVPreviewDecorView$ViewModel0 != null) {
            S s0 = kakaoTVPreviewDecorView$ViewModel0.getGuideMessage();
            if(s0 != null) {
                s0.removeObserver(this.guideMessageObserver);
            }
        }
    }

    private final void setGuideMessage(String s) {
        TextView textView0 = (TextView)this._$_findCachedViewById(id.ktv_text_guide);
        A.checkNotNullExpressionValue(textView0, "ktv_text_guide");
        textView0.setText(s);
    }

    public final void setListener(Listener kakaoTVPreviewDecorView$Listener0) {
        this.listener = kakaoTVPreviewDecorView$Listener0;
    }

    private final void startAnimation() {
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(((TextView)this._$_findCachedViewById(id.ktv_text_guide)), "alpha", new float[]{0.0f, 1.0f});
        objectAnimator0.setDuration(800L);
        objectAnimator0.setRepeatCount(-1);
        objectAnimator0.setRepeatMode(2);
        objectAnimator0.setInterpolator(new DecelerateInterpolator());
        objectAnimator0.start();
    }
}

