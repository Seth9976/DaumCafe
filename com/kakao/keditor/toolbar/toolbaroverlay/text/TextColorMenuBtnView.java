package com.kakao.keditor.toolbar.toolbaroverlay.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.keditor.R.color;
import com.kakao.keditor.R.drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0014¢\u0006\u0004\b\u000F\u0010\u0010J\u0015\u0010\u0012\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001A\u00020\t8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/text/TextColorMenuBtnView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/L;", "onDraw", "(Landroid/graphics/Canvas;)V", "colorRGB", "setColor", "(I)V", "color", "I", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextColorMenuBtnView extends View {
    private int color;

    public TextColorMenuBtnView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.color = this.getResources().getColor(color.ke_toolbar_default_selected_font_color);
    }

    public TextColorMenuBtnView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0);
        this.color = this.getResources().getColor(color.ke_toolbar_default_selected_font_color);
    }

    public TextColorMenuBtnView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0, v);
        this.color = this.getResources().getColor(color.ke_toolbar_default_selected_font_color);
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        super.onDraw(canvas0);
        Drawable drawable0 = this.getResources().getDrawable((this.isSelected() ? drawable.ke_toolbar_ic_text_color_t_selected : drawable.ke_toolbar_ic_text_color_t));
        drawable0.setBounds(UnitConversionKt.dp2pxRoundDown(3.0f), UnitConversionKt.dp2pxRoundDown(3.0f), UnitConversionKt.dp2pxRoundDown(25.0f), UnitConversionKt.dp2pxRoundDown(25.0f));
        drawable0.draw(canvas0);
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        paint0.setColor(this.color);
        float f = (float)UnitConversionKt.dp2pxRoundDown(7.0f);
        canvas0.drawRoundRect(new RectF(UnitConversionKt.dp2px(16.0f), UnitConversionKt.dp2px(15.0f), UnitConversionKt.dp2px(23.0f), UnitConversionKt.dp2px(22.0f)), f, f, paint0);
        paint0.setStyle(Paint.Style.STROKE);
        float f1 = (float)UnitConversionKt.dp2pxRoundDown(1.0f);
        RectF rectF0 = new RectF(UnitConversionKt.dp2px(16.5f), UnitConversionKt.dp2px(15.5f), UnitConversionKt.dp2px(22.5f), UnitConversionKt.dp2px(21.5f));
        paint0.setStrokeWidth(f1);
        paint0.setAntiAlias(false);
        paint0.setColor(this.getResources().getColor((this.isSelected() ? color.ke_toolbar_text_color_icon_border_selected : color.ke_toolbar_text_color_icon_border)));
        canvas0.drawRoundRect(rectF0, f, f, paint0);
    }

    public final void setColor(int v) {
        this.color = v == 0 ? this.getResources().getColor(color.ke_toolbar_default_selected_font_color) : v;
        this.invalidate();
    }
}

