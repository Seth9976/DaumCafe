package com.kakao.kphotopicker.picker.item;

import Ea.a;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A#\u0010\u0005\u001A\u00020\u0004*\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/view/View;", "parentView", "", "ratio", "Lkotlin/L;", "setWidthHeightByParent", "(Landroid/view/View;Landroid/view/View;F)V", "kphotopicker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class PickerAdapterKt {
    public static final void setWidthHeightByParent(View view0, View view1, float f) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(view1, "parentView");
        if(f <= 0.0f) {
            return;
        }
        view1.post(new a(view1, f, view0));
    }

    public static void setWidthHeightByParent$default(View view0, View view1, float f, int v, Object object0) {
        if((v & 2) != 0) {
            f = 1.0f;
        }
        PickerAdapterKt.setWidthHeightByParent(view0, view1, f);
    }

    private static final void setWidthHeightByParent$lambda$1(View view0, float f, View view1) {
        A.checkNotNullParameter(view0, "$parentView");
        A.checkNotNullParameter(view1, "$this_setWidthHeightByParent");
        float f1 = ((float)view0.getWidth()) * f;
        float f2 = ((float)view0.getHeight()) * f;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
        viewGroup$LayoutParams0.width = (int)f1;
        viewGroup$LayoutParams0.height = (int)f2;
        view1.requestLayout();
    }
}

