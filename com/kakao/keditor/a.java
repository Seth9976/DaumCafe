package com.kakao.keditor;

import android.view.View;
import android.view.ViewTreeObserver.OnGlobalFocusChangeListener;

public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final KeditorView b;

    public a(KeditorView keditorView0) {
        super();
        this.b = keditorView0;
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view0, View view1) {
        KeditorView.internalGlobalFocusChangeListener$lambda$2(this.b, view0, view1);
    }
}

