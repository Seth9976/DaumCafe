package com.bumptech.glide;

import G4.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import androidx.core.util.l;
import com.google.android.gms.internal.measurement.U3;
import m5.d;
import n1.b;
import q5.p;

public final class f implements c, U3, b {
    public static f a(Context context0, int v) {
        l.checkArgument(v != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArray0 = context0.obtainStyledAttributes(v, O4.l.MaterialCalendarItem);
        Rect rect0 = new Rect(typedArray0.getDimensionPixelOffset(O4.l.MaterialCalendarItem_android_insetLeft, 0), typedArray0.getDimensionPixelOffset(O4.l.MaterialCalendarItem_android_insetTop, 0), typedArray0.getDimensionPixelOffset(O4.l.MaterialCalendarItem_android_insetRight, 0), typedArray0.getDimensionPixelOffset(O4.l.MaterialCalendarItem_android_insetBottom, 0));
        d.getColorStateList(context0, typedArray0, O4.l.MaterialCalendarItem_itemFillColor);
        d.getColorStateList(context0, typedArray0, O4.l.MaterialCalendarItem_itemTextColor);
        d.getColorStateList(context0, typedArray0, O4.l.MaterialCalendarItem_itemStrokeColor);
        typedArray0.getDimensionPixelSize(O4.l.MaterialCalendarItem_itemStrokeWidth, 0);
        p.builder(context0, typedArray0.getResourceId(O4.l.MaterialCalendarItem_itemShapeAppearance, 0), typedArray0.getResourceId(O4.l.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).build();
        typedArray0.recycle();
        f f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        l.checkArgumentNonnegative(rect0.left);
        l.checkArgumentNonnegative(rect0.top);
        l.checkArgumentNonnegative(rect0.right);
        l.checkArgumentNonnegative(rect0.bottom);
        return f0;
    }
}

