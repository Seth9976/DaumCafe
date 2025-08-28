package com.kakao.adfit.e;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.kakao.adfit.d.a0;
import com.kakao.adfit.d.b0;
import kotlin.jvm.internal.A;

public abstract class g extends a implements a0 {
    public g(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    @Override  // com.kakao.adfit.d.a0
    public void b() {
        int v;
        b0 b00 = (b0)this.getViewModel();
        String s = b00 == null ? null : b00.b();
        this.getCtaButton().setText(s);
        this.getCtaButton().setVisibility((s == null || s.length() <= 0 ? 8 : 0));
        Drawable drawable0 = this.getCtaButton().getBackground();
        A.checkNotNull(drawable0, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        b0 b01 = (b0)this.getViewModel();
        if(b01 == null) {
            v = Color.rgb(0xFF, 0xFF, 0xFF);
        }
        else {
            Integer integer0 = b01.d();
            v = integer0 == null ? Color.rgb(0xFF, 0xFF, 0xFF) : ((int)integer0);
        }
        ((GradientDrawable)drawable0).setColor(v);
        ((GradientDrawable)drawable0).setAlpha(230);
    }

    @Override  // com.kakao.adfit.e.a
    public View getBottomPanelLayout() {
        return this.getBottomPanelLayout();
    }

    public Button getBottomPanelLayout() {
        return this.getCtaButton();
    }

    public abstract Button getCtaButton();
}

