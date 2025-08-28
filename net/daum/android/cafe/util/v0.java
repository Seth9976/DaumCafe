package net.daum.android.cafe.util;

import Ib.X2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.x;
import u5.j;

public final class v0 {
    public static final int $stable;
    public static final v0 INSTANCE;

    static {
        v0.INSTANCE = new v0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void setTabLayoutWithCount(Context context0, j j0, String s, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j0, "tab");
        A.checkNotNullParameter(s, "title");
        X2 x20 = X2.inflate(LayoutInflater.from(context0));
        A.checkNotNullExpressionValue(x20, "inflate(...)");
        x20.titleText.setText(s);
        String s1 = x.getFormattedCount(v);
        x20.countText.setText(s1);
        j0.setCustomView(x20.getRoot());
        j0.setContentDescription(s + " " + v + " 개");
    }

    public static final void updateTabLayoutCount(j j0, int v) {
        A.checkNotNullParameter(j0, "tab");
        View view0 = j0.getCustomView();
        if(view0 == null) {
            throw new IllegalStateException("should set customView before using this method");
        }
        X2 x20 = X2.bind(view0);
        A.checkNotNullExpressionValue(x20, "bind(...)");
        String s = x.getFormattedCount(v);
        x20.countText.setText(s);
        j0.setContentDescription(x20.titleText.getText() + " " + v + " 개");
    }
}

