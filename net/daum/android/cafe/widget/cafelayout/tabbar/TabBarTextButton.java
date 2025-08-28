package net.daum.android.cafe.widget.cafelayout.tabbar;

import Ib.W2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout.LayoutParams;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.extension.ViewKt;
import u0.h;
import w0.t;
import zd.c;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000FH\u0016J\"\u0010\u0010\u001A\u00020\r2\u0006\u0010\u0002\u001A\u00020\u00032\b\u0010\u0004\u001A\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001A\u00020\u0007H\u0002J\u000E\u0010\u0011\u001A\u00020\r2\u0006\u0010\u0012\u001A\u00020\u0007J\u0010\u0010\u0013\u001A\u00020\r2\b\b\u0001\u0010\u0014\u001A\u00020\u0007J\u0010\u0010\u0015\u001A\u00020\r2\b\b\u0001\u0010\u0016\u001A\u00020\u0007J\u0010\u0010\u0017\u001A\u00020\r2\b\b\u0001\u0010\u0018\u001A\u00020\u0007J\u0010\u0010\u0019\u001A\u00020\r2\b\b\u0001\u0010\u0018\u001A\u00020\u0007R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/TabBarTextButton;", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/TabBarButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/TabMenuTextButtonBinding;", "setEnabled", "", "enabled", "", "initAttrs", "showRightCountBadge", "count", "setText", "textSrc", "setTextColor", "color", "setLeftDrawable", "drawableRes", "setRightDrawable", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TabBarTextButton extends c {
    public static final int $stable = 8;
    public final W2 b;

    public TabBarTextButton(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public TabBarTextButton(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public TabBarTextButton(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        W2 w20 = W2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(w20, "inflate(...)");
        this.b = w20;
        this.setLayoutParams(new FrameLayout.LayoutParams(0, context0.getResources().getDimensionPixelOffset(R0.tab_bar_height_default)));
        ColorStateList colorStateList0 = t.getColorStateList(this.getResources(), Q0.tab_bar_text_color, context0.getTheme());
        w20.tvText.setTextColor(colorStateList0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.TabBarTextButton, v, 0);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        CharSequence charSequence0 = typedArray0.getText(b1.TabBarTextButton_ButtonText);
        w20.tvText.setText(charSequence0);
        int v1 = typedArray0.getResourceId(b1.TabBarTextButton_ButtonLeftDrawable, 0);
        int v2 = typedArray0.getResourceId(b1.TabBarTextButton_ButtonRightDrawable, 0);
        w20.tvText.setCompoundDrawablesWithIntrinsicBounds(v1, 0, v2, 0);
        typedArray0.recycle();
    }

    public TabBarTextButton(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.tvText.setEnabled(z);
    }

    public final void setLeftDrawable(int v) {
        this.b.tvText.setCompoundDrawablesWithIntrinsicBounds(v, 0, 0, 0);
    }

    public final void setRightDrawable(int v) {
        this.b.tvText.setCompoundDrawablesWithIntrinsicBounds(0, 0, v, 0);
    }

    public final void setText(int v) {
        this.b.tvText.setText(v);
    }

    public final void setTextColor(int v) {
        int v1 = this.getContext().getColor(v);
        this.b.tvText.setTextColor(v1);
    }

    public final void showRightCountBadge(int v) {
        this.b.tvCount.setText(String.valueOf(v));
        ViewKt.setVisible(this.b.tvCount);
        Drawable drawable0 = h.getDrawable(this.getContext(), S0.tabbar_text_comment_count);
        this.b.tvCount.setBackground(drawable0);
        int v1 = this.getContext().getColor(Q0.type_only_white);
        this.b.tvCount.setTextColor(v1);
    }
}

