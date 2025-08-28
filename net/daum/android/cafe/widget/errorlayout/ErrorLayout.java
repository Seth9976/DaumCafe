package net.daum.android.cafe.widget.errorlayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.extension.ViewKt;
import u0.h;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\u0013\u001A\u00020\u00142\u0006\u0010\r\u001A\u00020\u0002J\u000E\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0010\u001A\u00020\u000FJ\u0006\u0010\u0016\u001A\u00020\u0014J\u0010\u0010\u0017\u001A\u00020\u00142\u0006\u0010\u0018\u001A\u00020\fH\u0016R\u0010\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0082\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001A\u0004\u0018\u00010\u0002X\u0082\u000E¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001A\u0004\u0018\u00010\u000F2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F@BX\u0086\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/widget/errorlayout/ErrorLayout;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "contentView", "Landroid/view/View;", "listener", "value", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "type", "getType", "()Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setOnButtonClickListener", "", "show", "hide", "onClick", "v", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ErrorLayout extends RelativeLayout implements View.OnClickListener {
    public static final int $stable;
    public static final a Companion;
    public View b;
    public View.OnClickListener c;
    public ErrorLayoutType d;

    static {
        ErrorLayout.Companion = new a(null);
        ErrorLayout.$stable = 8;
    }

    public ErrorLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public ErrorLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public ErrorLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.ErrorLayout);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        int v1 = typedArray0.getResourceId(b1.ErrorLayout_bgRes, Q0.bg_1_white);
        int v2 = typedArray0.getResourceId(b1.ErrorLayout_bgDrawableRes, 0);
        typedArray0.recycle();
        if(v2 == 0) {
            this.setBackgroundColor(h.getColor(context0, v1));
        }
        else {
            this.setBackgroundResource(v2);
        }
        ViewKt.setGone(this);
    }

    public ErrorLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final ErrorLayoutType getType() {
        return this.d;
    }

    public final void hide() {
        ViewKt.setGone(this);
    }

    public static final ErrorLayout newInstance(Context context0, int v, int v1, ErrorLayoutType errorLayoutType0, View.OnClickListener view$OnClickListener0) {
        return ErrorLayout.Companion.newInstance(context0, v, v1, errorLayoutType0, view$OnClickListener0);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        View.OnClickListener view$OnClickListener0 = this.c;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(view0);
        }
    }

    public final void setOnButtonClickListener(View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(view$OnClickListener0, "listener");
        this.c = view$OnClickListener0;
    }

    public final void show(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "type");
        this.d = errorLayoutType0;
        View view0 = this.b;
        if(view0 != null) {
            this.removeView(view0);
        }
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        this.b = errorLayoutType0.createContent(context0, this);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-1, -2);
        relativeLayout$LayoutParams0.addRule(13);
        View view1 = this.b;
        if(view1 != null) {
            view1.setLayoutParams(relativeLayout$LayoutParams0);
        }
        this.addView(this.b);
        ViewKt.setVisible(this);
    }
}

