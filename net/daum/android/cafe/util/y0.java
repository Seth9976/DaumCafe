package net.daum.android.cafe.util;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.util.function.Function;

public final class y0 implements Function {
    public final int a;

    public y0(int v) {
        this.a = v;
        super();
    }

    @Override
    public final Object apply(Object object0) {
        switch(this.a) {
            case 0: {
                return ((Activity)object0).getWindow();
            }
            case 1: {
                return ((Window)object0).getDecorView();
            }
            case 2: {
                return ((View)object0).getRootWindowInsets();
            }
            default: {
                return ((WindowInsets)object0).getDisplayCutout();
            }
        }
    }
}

