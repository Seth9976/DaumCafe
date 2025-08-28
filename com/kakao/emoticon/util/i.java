package com.kakao.emoticon.util;

import Bd.e;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final class i {
    public i() {
        super();
    }

    public static void hideSoftInput(Activity activity0) {
        activity0.getWindow().setSoftInputMode(3);
    }

    public static void hideSoftInput(Context context0, View view0) {
        if(view0 == null) {
            return;
        }
        ((InputMethodManager)context0.getSystemService("input_method")).hideSoftInputFromWindow(view0.getApplicationWindowToken(), 0);
    }

    public static void showSoftInput(Context context0, View view0, int v) {
        if(view0 == null) {
            return;
        }
        ((InputMethodManager)context0.getSystemService("input_method")).showSoftInput(view0, v);
    }

    public static void showSoftInputDelayed(Context context0, View view0) {
        if(view0 == null) {
            return;
        }
        view0.postDelayed(new e(27, context0, view0), 200L);
    }
}

