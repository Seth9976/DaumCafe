package wb;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final void hideSoftInput(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        InputMethodManager inputMethodManager0 = null;
        Window window0 = context0 instanceof Activity ? ((Activity)context0).getWindow() : null;
        if(window0 != null) {
            View view0 = window0.getDecorView();
            if(view0 != null) {
                Object object0 = context0.getSystemService("input_method");
                if(object0 instanceof InputMethodManager) {
                    inputMethodManager0 = (InputMethodManager)object0;
                }
                if(inputMethodManager0 != null) {
                    inputMethodManager0.hideSoftInputFromWindow(view0.getWindowToken(), 0);
                }
            }
        }
    }

    public static final void showSoftInput(Context context0) {
        A.checkNotNullParameter(context0, "<this>");
        InputMethodManager inputMethodManager0 = null;
        Window window0 = context0 instanceof Activity ? ((Activity)context0).getWindow() : null;
        if(window0 != null) {
            View view0 = window0.getCurrentFocus();
            if(view0 != null) {
                Object object0 = context0.getSystemService("input_method");
                if(object0 instanceof InputMethodManager) {
                    inputMethodManager0 = (InputMethodManager)object0;
                }
                if(inputMethodManager0 != null) {
                    inputMethodManager0.showSoftInput(view0, 0);
                }
            }
        }
    }
}

