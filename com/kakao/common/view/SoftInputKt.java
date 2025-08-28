package com.kakao.common.view;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.G0;
import androidx.core.view.K1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\n\u0010\t\u001A\u00020\n*\u00020\u0002\u001A\n\u0010\u000B\u001A\u00020\n*\u00020\f\u001A\u0014\u0010\r\u001A\u00020\n*\u00020\u00022\b\b\u0002\u0010\u000E\u001A\u00020\n\"\u001A\u0010\u0000\u001A\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0003\u0010\u0004\"\u001A\u0010\u0005\u001A\u0004\u0018\u00010\u0006*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001A\u0004\b\u0007\u0010\b¨\u0006\u000F"}, d2 = {"inputMethodService", "Landroid/view/inputmethod/InputMethodManager;", "Landroid/content/Context;", "getInputMethodService", "(Landroid/content/Context;)Landroid/view/inputmethod/InputMethodManager;", "window", "Landroid/view/Window;", "getWindow", "(Landroid/content/Context;)Landroid/view/Window;", "hideSoftInput", "", "imeVisible", "Landroid/view/View;", "showSoftInput", "showAnyway", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SoftInputKt {
    private static final InputMethodManager getInputMethodService(Context context0) {
        Object object0 = context0.getSystemService("input_method");
        return object0 instanceof InputMethodManager ? ((InputMethodManager)object0) : null;
    }

    // 去混淆评级： 低(20)
    private static final Window getWindow(Context context0) {
        return context0 instanceof Activity ? ((Activity)context0).getWindow() : null;
    }

    public static final boolean hideSoftInput(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        Window window0 = SoftInputKt.getWindow(context0);
        if(window0 != null) {
            View view0 = window0.getDecorView();
            if(view0 != null) {
                InputMethodManager inputMethodManager0 = SoftInputKt.getInputMethodService(context0);
                return inputMethodManager0 == null ? false : inputMethodManager0.hideSoftInputFromWindow(view0.getWindowToken(), 0);
            }
        }
        return false;
    }

    public static final boolean imeVisible(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        K1 k10 = G0.getRootWindowInsets(view0.getRootView());
        return k10 == null ? false : k10.isVisible(8);
    }

    public static final boolean showSoftInput(Context context0, boolean z) {
        A.checkNotNullParameter(context0, "<this>");
        if(z || context0.getResources().getConfiguration().hardKeyboardHidden != 1) {
            Window window0 = SoftInputKt.getWindow(context0);
            if(window0 != null) {
                View view0 = window0.getCurrentFocus();
                if(view0 != null) {
                    InputMethodManager inputMethodManager0 = SoftInputKt.getInputMethodService(context0);
                    return inputMethodManager0 == null ? false : inputMethodManager0.showSoftInput(view0, 0);
                }
            }
        }
        return false;
    }

    public static boolean showSoftInput$default(Context context0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return SoftInputKt.showSoftInput(context0, z);
    }
}

