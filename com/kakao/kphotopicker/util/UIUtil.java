package com.kakao.kphotopicker.util;

import android.content.Context;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\bJ\u000E\u0010\t\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\n"}, d2 = {"Lcom/kakao/kphotopicker/util/UIUtil;", "", "()V", "dp2px", "", "context", "Landroid/content/Context;", "dpSize", "", "getDisplayWidth", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class UIUtil {
    public static final UIUtil INSTANCE;

    static {
        UIUtil.INSTANCE = new UIUtil();
    }

    private UIUtil() {
        super();
    }

    public final int dp2px(Context context0, float f) {
        A.checkNotNullParameter(context0, "context");
        return (int)TypedValue.applyDimension(1, f, context0.getResources().getDisplayMetrics());
    }

    public final int getDisplayWidth(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return context0.getResources().getDisplayMetrics().widthPixels;
    }
}

