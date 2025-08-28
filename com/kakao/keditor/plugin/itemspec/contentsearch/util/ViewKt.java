package com.kakao.keditor.plugin.itemspec.contentsearch.util;

import android.view.View;
import com.kakao.keditor.R.color;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import u0.h;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u001B\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "", "isNightMode", "Lkotlin/L;", "setKePrimaryBackgroundColorBy", "(Landroid/view/View;Z)V", "commonplugins_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ViewKt {
    public static final void setKePrimaryBackgroundColorBy(View view0, boolean z) {
        A.checkNotNullParameter(view0, "<this>");
        int v = z ? color.ke_color_primary_background_night : color.ke_color_primary_background_default;
        view0.setBackgroundColor(h.getColor(view0.getContext(), v));
    }
}

