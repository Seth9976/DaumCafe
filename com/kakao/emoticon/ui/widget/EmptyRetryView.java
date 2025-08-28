package com.kakao.emoticon.ui.widget;

import Ab.k;
import B6.d;
import B6.e;
import Bb.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.emoticon.controller.f;

public class EmptyRetryView extends FrameLayout {
    public View b;
    public ImageView c;
    public f d;
    public static final int e;

    public EmptyRetryView(Context context0) {
        super(context0);
    }

    public EmptyRetryView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public void inflate() {
        this.removeAllViews();
        View.inflate(this.getContext(), B6.f.layout_sectionview_empty, this);
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.inflate();
    }

    public void setReloadButton() {
        View view0 = this.findViewById(e.btn_reload);
        this.b = view0;
        if(view0 != null) {
            view0.setOnClickListener(new h(this, 11));
        }
    }

    public void setViewEventListener(f f0) {
        this.d = f0;
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        if(v == 0) {
            if(this.c != null && this.c.getVisibility() == 0) {
                this.postDelayed(new k(this, 25), 2000L);
                return;
            }
            if(this.b != null) {
                this.findViewById(e.iv_reload).setBackgroundResource(d.btn_reload);
            }
        }
        else if(v == 8) {
            ImageView imageView0 = this.c;
            if(imageView0 != null) {
                imageView0.clearAnimation();
                this.c.setVisibility(8);
            }
        }
        else if(this.b != null) {
            this.findViewById(e.iv_reload).setBackgroundResource(d.btn_reload);
        }
    }
}

