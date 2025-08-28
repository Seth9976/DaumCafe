package com.kakao.kphotopicker.databinding;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.kphotopicker.R.layout;

public final class FastscrollDefaultBubbleBinding implements a {
    private final TextView rootView;

    private FastscrollDefaultBubbleBinding(TextView textView0) {
        super();
        this.rootView = textView0;
    }

    public static FastscrollDefaultBubbleBinding bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new FastscrollDefaultBubbleBinding(((TextView)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public TextView getRoot() {
        return this.rootView;
    }

    public static FastscrollDefaultBubbleBinding inflate(LayoutInflater layoutInflater0) {
        return FastscrollDefaultBubbleBinding.inflate(layoutInflater0, null, false);
    }

    public static FastscrollDefaultBubbleBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.fastscroll__default_bubble, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return FastscrollDefaultBubbleBinding.bind(view0);
    }
}

