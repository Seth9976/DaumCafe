package net.daum.android.cafe.activity.myfeed.subscribe.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import net.daum.android.cafe.b1;
import ta.l;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\f\u001A\u00020\r2\u0006\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u0007H\u0002J\u0018\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u00072\u0006\u0010\u0010\u001A\u00020\u0007H\u0014R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/widget/ThumbnailImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dimensionRatio", "", "initAttrs", "", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ThumbnailImageView extends AppCompatImageView {
    public static final int $stable;
    public static final l Companion;
    public final float b;

    static {
        ThumbnailImageView.Companion = new l(null);
        ThumbnailImageView.$stable = 8;
    }

    public ThumbnailImageView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ThumbnailImageView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ThumbnailImageView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.b = 1.0f;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.ThumbnailImageView, v, 0);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        String s = typedArray0.getString(b1.ThumbnailImageView_dimensionRatio);
        if(s == null) {
            s = "1:1";
        }
        int v1 = T.indexOf$default(s, ':', 0, false, 6, null);
        if(v1 != -1) {
            String s1 = s.substring(0, v1);
            A.checkNotNullExpressionValue(s1, "substring(...)");
            float f = Float.parseFloat(s1);
            String s2 = s.substring(v1 + 1);
            A.checkNotNullExpressionValue(s2, "substring(...)");
            this.b = Math.abs(f / Float.parseFloat(s2));
        }
        typedArray0.recycle();
    }

    public ThumbnailImageView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // android.widget.ImageView
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        int v2 = this.getMeasuredWidth();
        this.setMeasuredDimension(v2, ((int)(((float)v2) / this.b)));
    }
}

