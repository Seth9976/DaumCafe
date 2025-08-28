package com.kakao.kphotopicker.databinding;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kakao.kphotopicker.R.id;
import com.kakao.kphotopicker.R.layout;
import com.kakao.kphotopicker.picker.item.SquareRelativeLayout;

public final class KphotopickerItemCameraPickerBinding implements a {
    public final ImageView image;
    private final SquareRelativeLayout rootView;

    private KphotopickerItemCameraPickerBinding(SquareRelativeLayout squareRelativeLayout0, ImageView imageView0) {
        super();
        this.rootView = squareRelativeLayout0;
        this.image = imageView0;
    }

    public static KphotopickerItemCameraPickerBinding bind(View view0) {
        int v = id.image;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new KphotopickerItemCameraPickerBinding(((SquareRelativeLayout)view0), imageView0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public SquareRelativeLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerItemCameraPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemCameraPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemCameraPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_camera_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemCameraPickerBinding.bind(view0);
    }
}

