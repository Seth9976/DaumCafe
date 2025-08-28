package com.kakao.common.view;

import U7.v;
import android.graphics.Rect;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import kotlin.jvm.internal.A;
import wb.e;
import wb.f;

public final class a implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int b;
    public final Object c;

    public a(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if(this.b != 0) {
            e e0 = (e)this.c;
            Rect rect0 = e0.f;
            e0.g.set(rect0);
            f.getSoftInputWindowFrame(e0.a, rect0);
            Rect rect1 = e0.g;
            if(!A.areEqual(rect0, rect1)) {
                e0.b = rect0.bottom < rect1.bottom;
            }
            if(e0.d == e0.c) {
                int v = rect1.bottom;
                if(v != 0) {
                    int v1 = Math.abs(rect0.bottom - v);
                    if(v1 != 0 && e0.d < v1) {
                        e0.d = v1;
                    }
                }
            }
            v v2 = e0.e;
            if(v2 != null) {
                v2.invoke(rect1.left, rect1.top, rect1.right, rect1.bottom, rect0.left, rect0.top, rect0.right, rect0.bottom);
            }
            return;
        }
        SoftInputWindowFrameDetector.globalLayoutListener$lambda$0(((SoftInputWindowFrameDetector)this.c));
    }
}

