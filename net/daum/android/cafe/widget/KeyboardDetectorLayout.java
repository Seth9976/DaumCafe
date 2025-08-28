package net.daum.android.cafe.widget;

import B.e;
import Bb.l;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import bc.a;
import net.daum.android.cafe.extension.k;
import xd.r;

public class KeyboardDetectorLayout extends LinearLayout {
    public boolean b;
    public int c;
    public r d;

    public KeyboardDetectorLayout(Context context0) {
        super(context0);
    }

    public KeyboardDetectorLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public KeyboardDetectorLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        Rect rect0 = new Rect();
        k.scanForActivity(this.getContext()).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect0);
        int v2 = this.getResources().getDisplayMetrics().heightPixels;
        int v3 = rect0.top;
        int v4 = rect0.bottom - v3;
        int v5 = this.c;
        if(v3 <= 0) {
            v3 = v2 - v4;
            if(v3 < 0x60) {
                this.c = v3;
            }
            else {
                v3 = v5;
            }
        }
        int v6 = v2 - v3 - v4;
        StringBuilder stringBuilder0 = e.t(v3, v2, "(statusBarHeight, displayHeight, contentHeight, diff) = (", ", ", ", ");
        stringBuilder0.append(v4);
        stringBuilder0.append(", ");
        stringBuilder0.append(v6);
        stringBuilder0.append(")");
        a.d(stringBuilder0.toString(), new Object[0]);
        if(v4 == 0) {
            v6 = 0;
        }
        if(v6 <= vc.a.getSoftInputMinHeight(this.getResources())) {
            if(this.b) {
                this.b = false;
                r r1 = this.d;
                if(r1 != null) {
                    ((l)r1).onKeyboardHidden();
                }
            }
        }
        else if(!this.b) {
            this.b = true;
            r r0 = this.d;
            if(r0 != null) {
                ((l)r0).onKeyboardShown();
            }
        }
        super.onMeasure(v, v1);
    }

    public void setOnKeyboardDetectorListener(r r0) {
        this.d = r0;
    }
}

