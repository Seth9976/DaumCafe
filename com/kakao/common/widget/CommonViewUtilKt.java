package com.kakao.common.widget;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.kakao.common.util.UnitConversionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import y0.j;
import y0.k;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0019\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/widget/ImageView;", "", "radius", "Lkotlin/L;", "convertRoundedDrawable", "(Landroid/widget/ImageView;F)V", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CommonViewUtilKt {
    public static final void convertRoundedDrawable(ImageView imageView0, float f) {
        A.checkNotNullParameter(imageView0, "<this>");
        imageView0.post(new a(imageView0, f, 0));
    }

    private static final void convertRoundedDrawable$lambda$2(ImageView imageView0, float f) {
        A.checkNotNullParameter(imageView0, "$this_convertRoundedDrawable");
        Drawable drawable0 = imageView0.getDrawable();
        if(drawable0 != null && drawable0 instanceof BitmapDrawable) {
            j j0 = k.create(imageView0.getContext().getResources(), ((BitmapDrawable)drawable0).getBitmap());
            j0.setCornerRadius(UnitConversionKt.dp2px(f));
            A.checkNotNullExpressionValue(j0, "apply(...)");
            imageView0.setImageDrawable(j0);
        }
    }
}

