package net.daum.android.cafe.v5.presentation.screen.view;

import Ib.b3;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.b1;
import w0.v;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001A\u00020\u000E2\b\b\u0001\u0010\u000F\u001A\u00020\u0007J\u0010\u0010\u0010\u001A\u00020\u000E2\b\b\u0001\u0010\u0011\u001A\u00020\u0007R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/BottomMenuItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lnet/daum/android/cafe/databinding/ViewBottomMenuItemBinding;", "setText", "", "textRes", "setIcon", "drawableRes", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BottomMenuItemView extends ConstraintLayout {
    public static final int $stable = 8;
    public final b3 b;

    public BottomMenuItemView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 0, 14, null);
    }

    public BottomMenuItemView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 0, 12, null);
    }

    public BottomMenuItemView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, v, 0, 8, null);
    }

    public BottomMenuItemView(Context context0, AttributeSet attributeSet0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, v1);
        b3 b30 = b3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(b30, "inflate(...)");
        this.b = b30;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.BottomMenuItemView);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        int v2 = v.getResourceIdOrThrow(typedArray0, b1.BottomMenuItemView_icon);
        String s = typedArray0.getString(b1.BottomMenuItemView_textMenu);
        int v3 = v.getColorOrThrow(typedArray0, b1.BottomMenuItemView_textColor);
        typedArray0.recycle();
        b30.ivIcon.setImageResource(v2);
        b30.tvText.setText(s);
        b30.tvText.setTextColor(v3);
    }

    public BottomMenuItemView(Context context0, AttributeSet attributeSet0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(context0, attributeSet0, v, v1);
    }

    public final void setIcon(int v) {
        this.b.ivIcon.setImageResource(v);
    }

    public final void setText(int v) {
        this.b.tvText.setText(v);
    }
}

