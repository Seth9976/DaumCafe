package com.kakao.emoticon.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.kakao.emoticon.controller.f;
import com.kakao.emoticon.controller.k;

public class EmoticonSectionView extends FrameLayout {
    public f b;

    public EmoticonSectionView(Context context0) {
        super(context0);
    }

    public EmoticonSectionView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public EmoticonSectionView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f f0 = this.b;
        if(f0 != null) {
            ((k)f0).onRootViewAttached();
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        f f0 = this.b;
        if(f0 != null) {
            ((k)f0).onRootViewDetached();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        f f0 = this.b;
        if(f0 != null) {
            ((k)f0).onWindowFocusChanged(z);
        }
    }

    public void setViewEventListener(f f0) {
        this.b = f0;
    }
}

