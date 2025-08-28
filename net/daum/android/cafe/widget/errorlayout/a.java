package net.daum.android.cafe.widget.errorlayout;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

public final class a {
    public a(s s0) {
        super();
    }

    public final ErrorLayout newInstance(Context context0, int v, int v1, ErrorLayoutType errorLayoutType0, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(errorLayoutType0, "errorLayoutType");
        A.checkNotNullParameter(view$OnClickListener0, "listener");
        ErrorLayout errorLayout0 = new ErrorLayout(context0, null, 0, 6, null);
        errorLayout0.setBackgroundColor(h.getColor(context0, v));
        errorLayout0.setLayoutParams(new ViewGroup.LayoutParams(-1, v1));
        errorLayout0.show(errorLayoutType0);
        errorLayout0.setOnButtonClickListener(view$OnClickListener0);
        return errorLayout0;
    }
}

