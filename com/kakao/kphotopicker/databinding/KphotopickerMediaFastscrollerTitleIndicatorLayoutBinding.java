package com.kakao.kphotopicker.databinding;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.kakao.kphotopicker.R.id;
import com.kakao.kphotopicker.R.layout;

public final class KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding implements a {
    private final FrameLayout rootView;
    public final TextView text;

    private KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding(FrameLayout frameLayout0, TextView textView0) {
        super();
        this.rootView = frameLayout0;
        this.text = textView0;
    }

    public static KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding bind(View view0) {
        int v = id.text;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding(((FrameLayout)view0), textView0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_media_fastscroller_title_indicator_layout, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerMediaFastscrollerTitleIndicatorLayoutBinding.bind(view0);
    }
}

