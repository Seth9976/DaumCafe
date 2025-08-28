package com.kakao.keditor.plugin.itemspec.table;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/table/BindingAdapter;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "width", "Lkotlin/L;", "setLayoutWidth", "(Landroid/view/View;D)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class BindingAdapter {
    public static final BindingAdapter INSTANCE;

    static {
        BindingAdapter.INSTANCE = new BindingAdapter();
    }

    private BindingAdapter() {
        super();
    }

    public static final void setLayoutWidth(View view0, double f) {
        A.checkNotNullParameter(view0, "view");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        A.checkNotNullExpressionValue(viewGroup$LayoutParams0, "getLayoutParams(...)");
        viewGroup$LayoutParams0.width = (int)f;
        view0.setLayoutParams(viewGroup$LayoutParams0);
    }
}

