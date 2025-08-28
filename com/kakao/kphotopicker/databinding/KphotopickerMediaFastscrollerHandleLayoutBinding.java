package com.kakao.kphotopicker.databinding;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.kphotopicker.R.layout;

public final class KphotopickerMediaFastscrollerHandleLayoutBinding implements a {
    private final FrameLayout rootView;

    private KphotopickerMediaFastscrollerHandleLayoutBinding(FrameLayout frameLayout0) {
        super();
        this.rootView = frameLayout0;
    }

    public static KphotopickerMediaFastscrollerHandleLayoutBinding bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new KphotopickerMediaFastscrollerHandleLayoutBinding(((FrameLayout)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerMediaFastscrollerHandleLayoutBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerMediaFastscrollerHandleLayoutBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerMediaFastscrollerHandleLayoutBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_media_fastscroller_handle_layout, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerMediaFastscrollerHandleLayoutBinding.bind(view0);
    }
}

