package com.kakao.keditor.toolbar.toolbaroverlay.text;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.kakao.common.util.ResourcesUtilKt;
import com.kakao.common.util.UnitConversionKt;
import com.kakao.keditor.R.color;
import com.kakao.keditor.R.drawable;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u000F\u0010\f\u001A\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u000EH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0013\u001A\u00020\t8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/text/TextBackgroundColorMenuBtnView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getTRes", "()I", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/L;", "onDraw", "(Landroid/graphics/Canvas;)V", "color", "setColor", "(I)V", "I", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class TextBackgroundColorMenuBtnView extends View {
    private int color;

    public TextBackgroundColorMenuBtnView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
    }

    public TextBackgroundColorMenuBtnView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0);
    }

    public TextBackgroundColorMenuBtnView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        super(context0, attributeSet0, v);
    }

    private final int getTRes() {
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        boolean z = ResourcesUtilKt.isUsingNightModeResources(context0);
        Context context1 = this.getContext();
        A.checkNotNullExpressionValue(context1, "getContext(...)");
        ColorType colorType0 = ColorType.Companion.getTypeByDisplayColor(context1, this.color);
        if(colorType0 == null) {
            colorType0 = ColorType.CLEAR;
        }
        int v = colorType0.getSelectImage();
        return this.color == 0 || v == drawable.ke_ic_selected_check_b || z && v == drawable.ke_ic_selected_check_w_invertable || !z && v == drawable.ke_ic_selected_check_b_invertable ? drawable.ke_toolbar_ic_text_bg_t_b : drawable.ke_toolbar_ic_text_bg_t_w;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        super.onDraw(canvas0);
        Paint paint0 = new Paint();
        paint0.setAntiAlias(true);
        paint0.setColor(this.color);
        RectF rectF0 = new RectF(UnitConversionKt.dp2px(3.0f), UnitConversionKt.dp2px(3.0f), UnitConversionKt.dp2px(25.0f), UnitConversionKt.dp2px(25.0f));
        float f = UnitConversionKt.dp2px(2.5f);
        canvas0.drawRoundRect(rectF0, f, f, paint0);
        int v = this.getTRes();
        Drawable drawable0 = this.getResources().getDrawable(v);
        drawable0.setBounds(UnitConversionKt.dp2pxRoundDown(3.0f), UnitConversionKt.dp2pxRoundDown(3.0f), UnitConversionKt.dp2pxRoundDown(25.0f), UnitConversionKt.dp2pxRoundDown(25.0f));
        drawable0.draw(canvas0);
    }

    public final void setColor(int v) {
        this.color = v == 0 ? this.getResources().getColor(color.ke_toolbar_default_selected_font_background_color) : v;
        this.invalidate();
    }
}

