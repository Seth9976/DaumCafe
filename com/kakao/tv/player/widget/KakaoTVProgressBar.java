package com.kakao.tv.player.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.tv.player.R.color;
import com.kakao.tv.player.R.dimen;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u000F\u0010\r\u001A\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0010\u001A\u00020\t2\u0006\u0010\u000F\u001A\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001F\u0010\u0014\u001A\u00020\f2\u0006\u0010\u0012\u001A\u00020\t2\u0006\u0010\u0013\u001A\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\fH\u0014¢\u0006\u0004\b\u0016\u0010\u000EJ\u0017\u0010\u0018\u001A\u00020\f2\u0006\u0010\u0017\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001B\u001A\u00020\u001A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u0016\u0010\u001D\u001A\u00020\t8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001D\u0010\u001ER\u0016\u0010\u001F\u001A\u00020\t8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001F\u0010\u001E¨\u0006 "}, d2 = {"Lcom/kakao/tv/player/widget/KakaoTVProgressBar;", "Landroidx/appcompat/widget/AppCompatImageView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "init", "()V", "measureSpec", "getMeasureSpecSize", "(I)I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "onDetachedFromWindow", "visibility", "setVisibility", "(I)V", "Lcom/kakao/tv/player/widget/ProgressDrawable;", "progressDrawable", "Lcom/kakao/tv/player/widget/ProgressDrawable;", "maxProgressSize", "I", "minProgressSize", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KakaoTVProgressBar extends AppCompatImageView {
    private HashMap _$_findViewCache;
    private int maxProgressSize;
    private int minProgressSize;
    private ProgressDrawable progressDrawable;

    public KakaoTVProgressBar(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0);
    }

    public KakaoTVProgressBar(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0);
    }

    public KakaoTVProgressBar(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.init();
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

    private final int getMeasureSpecSize(int v) {
        int v1 = View.MeasureSpec.getMode(v);
        int v2 = View.MeasureSpec.getSize(v);
        if(v1 == 0x80000000) {
            return v2 <= this.minProgressSize ? v2 : this.minProgressSize;
        }
        return v2;
    }

    private final void init() {
        this.maxProgressSize = this.getResources().getDimensionPixelSize(dimen.kakaotv_progress_max_width_height);
        this.minProgressSize = this.getResources().getDimensionPixelSize(dimen.kakaotv_progress_min_width_height);
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "context");
        ProgressDrawable progressDrawable0 = new ProgressDrawable(context0);
        this.progressDrawable = progressDrawable0;
        progressDrawable0.setProgressColor(h.getColor(this.getContext(), color.ktv_c_B2FFFFFF));
        ProgressDrawable progressDrawable1 = this.progressDrawable;
        if(progressDrawable1 == null) {
            A.throwUninitializedPropertyAccessException("progressDrawable");
        }
        this.setImageDrawable(progressDrawable1);
        if(this.getVisibility() == 0) {
            ProgressDrawable progressDrawable2 = this.progressDrawable;
            if(progressDrawable2 == null) {
                A.throwUninitializedPropertyAccessException("progressDrawable");
            }
            progressDrawable2.start();
        }
    }

    @Override  // android.widget.ImageView
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProgressDrawable progressDrawable0 = this.progressDrawable;
        if(progressDrawable0 == null) {
            A.throwUninitializedPropertyAccessException("progressDrawable");
        }
        progressDrawable0.stop();
    }

    @Override  // android.widget.ImageView
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        this.setMeasuredDimension(this.getMeasureSpecSize(v), this.getMeasureSpecSize(v1));
    }

    @Override  // android.widget.ImageView
    public void setVisibility(int v) {
        if(v == this.getVisibility()) {
            return;
        }
        super.setVisibility(v);
        if(v == 0) {
            ProgressDrawable progressDrawable0 = this.progressDrawable;
            if(progressDrawable0 == null) {
                A.throwUninitializedPropertyAccessException("progressDrawable");
            }
            progressDrawable0.start();
            return;
        }
        ProgressDrawable progressDrawable1 = this.progressDrawable;
        if(progressDrawable1 == null) {
            A.throwUninitializedPropertyAccessException("progressDrawable");
        }
        progressDrawable1.stop();
    }
}

