package net.daum.mf.login.util;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final class v {
    public static final v INSTANCE;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void hideSoftInput(View view0) {
        if(view0 == null) {
            return;
        }
        Object object0 = view0.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager0 = object0 instanceof InputMethodManager ? ((InputMethodManager)object0) : null;
        if(inputMethodManager0 == null) {
            return;
        }
        if(inputMethodManager0.isActive()) {
            inputMethodManager0.hideSoftInputFromWindow(view0.getWindowToken(), 0);
        }
    }
}

