package com.kakao.adfit.ads.talk;

import W7.d;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.TextView;
import com.kakao.adfit.n.r;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@r
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001F\u0010\r\u001A\u00020\f2\u0006\u0010\n\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/adfit/ads/talk/OriginalPriceTextView;", "Landroid/widget/TextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/L;", "onMeasure", "(II)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class OriginalPriceTextView extends TextView {
    public OriginalPriceTextView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OriginalPriceTextView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OriginalPriceTextView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.setPaintFlags(this.getPaintFlags() | 16);
    }

    public OriginalPriceTextView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // android.widget.TextView
    public void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        int v3 = View.MeasureSpec.getSize(v);
        if(v2 != 0 && v3 > 0) {
            CharSequence charSequence0 = this.getText();
            int v4 = charSequence0 == null ? 0 : charSequence0.length();
            if(v4 <= 0) {
                super.onMeasure(v, v1);
                return;
            }
            int v5 = d.roundToInt(this.getPaint().measureText(charSequence0, 0, v4));
            int v6 = this.getPaddingLeft();
            if(this.getPaddingRight() + v6 + v5 <= v3) {
                super.onMeasure(v, v1);
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, v2), v1);
            return;
        }
        super.onMeasure(v, v1);
    }
}

