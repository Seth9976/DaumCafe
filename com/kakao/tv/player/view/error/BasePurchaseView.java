package com.kakao.tv.player.view.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Y;
import com.kakao.tv.player.lifecycle.InternalLiveData;
import com.kakao.tv.player.view.viewmodels.KTVPlayerViewModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001A\u00020\f2\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\r\u0010\u000EJ\u0019\u0010\u0011\u001A\u00020\f2\b\u0010\u0010\u001A\u0004\u0018\u00010\u000FH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\fH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u000F0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000B\u001A\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000B\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/kakao/tv/player/view/error/BasePurchaseView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;", "viewModel", "Lkotlin/L;", "bind", "(Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;)V", "", "url", "onChangeThumbnailUrl", "(Ljava/lang/String;)V", "onDetachedFromWindow", "()V", "Landroidx/lifecycle/Y;", "thumbnailObserver", "Landroidx/lifecycle/Y;", "Lcom/kakao/tv/player/view/viewmodels/KTVPlayerViewModel;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public abstract class BasePurchaseView extends ConstraintLayout {
    private HashMap _$_findViewCache;
    private final Y thumbnailObserver;
    private KTVPlayerViewModel viewModel;

    public BasePurchaseView(Context context0) {
        this(context0, null, 0, 6, null);
    }

    public BasePurchaseView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0, 4, null);
    }

    public BasePurchaseView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.thumbnailObserver = new Y() {
            {
                BasePurchaseView.this = basePurchaseView0;
                super();
            }

            @Override  // androidx.lifecycle.Y
            public void onChanged(Object object0) {
                this.onChanged(((String)object0));
            }

            public final void onChanged(String s) {
                BasePurchaseView.this.onChangeThumbnailUrl(s);
            }
        };
    }

    public BasePurchaseView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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

    public final void bind(KTVPlayerViewModel kTVPlayerViewModel0) {
        A.checkNotNullParameter(kTVPlayerViewModel0, "viewModel");
        this.viewModel = kTVPlayerViewModel0;
        kTVPlayerViewModel0.getThumbnailImage().observeForever(this.thumbnailObserver);
    }

    public abstract void onChangeThumbnailUrl(String arg1);

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KTVPlayerViewModel kTVPlayerViewModel0 = this.viewModel;
        if(kTVPlayerViewModel0 != null) {
            InternalLiveData internalLiveData0 = kTVPlayerViewModel0.getThumbnailImage();
            if(internalLiveData0 != null) {
                internalLiveData0.removeObserver(this.thumbnailObserver);
            }
        }
    }
}

