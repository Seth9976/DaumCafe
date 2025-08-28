package com.kakao.kphotopicker.databinding;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.kphotopicker.R.layout;
import com.kakao.kphotopicker.picker.item.SquareRelativeLayout;

public final class KphotopickerItemLoadingPickerBinding implements a {
    private final SquareRelativeLayout rootView;

    private KphotopickerItemLoadingPickerBinding(SquareRelativeLayout squareRelativeLayout0) {
        super();
        this.rootView = squareRelativeLayout0;
    }

    public static KphotopickerItemLoadingPickerBinding bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new KphotopickerItemLoadingPickerBinding(((SquareRelativeLayout)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public SquareRelativeLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerItemLoadingPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemLoadingPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemLoadingPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_loading_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemLoadingPickerBinding.bind(view0);
    }
}

