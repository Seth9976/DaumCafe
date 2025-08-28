package com.kakao.kemoticon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\u001A\u001E\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006H\u0002¨\u0006\u0007"}, d2 = {"inflate", "Landroid/view/View;", "Landroid/view/ViewGroup;", "layoutId", "", "attach", "", "kemoticon_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class EmoticonKeyboardKt {
    public static final View access$inflate(ViewGroup viewGroup0, int v, boolean z) {
        return EmoticonKeyboardKt.inflate(viewGroup0, v, z);
    }

    private static final View inflate(ViewGroup viewGroup0, int v, boolean z) {
        View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(v, viewGroup0, z);
        A.checkNotNullExpressionValue(view0, "inflate(...)");
        return view0;
    }

    public static View inflate$default(ViewGroup viewGroup0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        return EmoticonKeyboardKt.inflate(viewGroup0, v, z);
    }
}

