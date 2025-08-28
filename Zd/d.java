package zd;

import Ib.V2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.extension.ViewKt;

public final class d extends c {
    public static final int $stable = 8;
    public final V2 b;

    public d(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public d(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public d(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        V2 v20 = V2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(v20, "inflate(...)");
        this.b = v20;
        int v1 = context0.getResources().getDimensionPixelOffset(R0.navigation_bar_button_size);
        this.setLayoutParams(new FrameLayout.LayoutParams(v1, v1));
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.TabBarIconButton, v, 0);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        this.setImageResource(typedArray0.getResourceId(b1.TabBarIconButton_ButtonDrawable, 0));
        typedArray0.recycle();
    }

    public d(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final ImageView getButton() {
        A.checkNotNullExpressionValue(this.b.button, "button");
        return this.b.button;
    }

    public final void setBadgeColor(int v) {
        ShapeDrawable shapeDrawable0 = new ShapeDrawable(new OvalShape());
        shapeDrawable0.getPaint().setColor(this.getContext().getColor(v));
        this.b.badge.setBackground(shapeDrawable0);
    }

    public final void setBadgeVisible(boolean z) {
        ViewKt.setVisibleOrGone(this.b.badge, z);
        if(Build.VERSION.SDK_INT >= 30) {
            this.setStateDescription((z ? this.getContext().getString(Z0.acc_updated) : null));
        }
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.button.setEnabled(z);
    }

    public final void setImageResource(int v) {
        this.b.button.setImageResource(v);
    }

    public final void setImageScaleType(ImageView.ScaleType imageView$ScaleType0) {
        A.checkNotNullParameter(imageView$ScaleType0, "scaleType");
        this.b.button.setScaleType(imageView$ScaleType0);
    }
}

