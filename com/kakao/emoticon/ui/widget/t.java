package com.kakao.emoticon.ui.widget;

import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class t {
    public ArrayList a;
    public static t b;

    public void add(s s0) {
        WeakReference weakReference0 = new WeakReference(s0);
        this.a.add(weakReference0);
    }

    public void clearOtherEmoticonSpan(View view0, s s0) {
        for(Object object0: this.a) {
            s s1 = (s)((WeakReference)object0).get();
            if(s1 != null && s1 != s0 && s1.getAttachedView() == view0) {
                s1.stopEmoticonSpan();
            }
        }
    }

    public void detachedEmoticonSpan(View view0) {
        for(Object object0: this.a) {
            s s0 = (s)((WeakReference)object0).get();
            if(s0 != null && s0.getAttachedView() == view0) {
                s0.clearView();
            }
        }
    }

    public static t getInstance() {
        if(t.b == null) {
            t t0 = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
            t0.a = new ArrayList();
            t.b = t0;
        }
        return t.b;
    }

    public boolean isEmoticonTouch(TextView textView0) {
        return textView0 == null || textView0.getMovementMethod() == null || !(textView0.getMovementMethod() instanceof U6.s) ? false : ((U6.s)textView0.getMovementMethod()).isEmoticonTouch();
    }
}

