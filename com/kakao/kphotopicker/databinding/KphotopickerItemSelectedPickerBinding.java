package com.kakao.kphotopicker.databinding;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.kphotopicker.R.id;
import com.kakao.kphotopicker.R.layout;
import com.kakao.kphotopicker.picker.item.PhotoGalleryImageView;

public final class KphotopickerItemSelectedPickerBinding implements a {
    public final PhotoGalleryImageView image;
    private final FrameLayout rootView;
    public final View unpick;

    private KphotopickerItemSelectedPickerBinding(FrameLayout frameLayout0, PhotoGalleryImageView photoGalleryImageView0, View view0) {
        super();
        this.rootView = frameLayout0;
        this.image = photoGalleryImageView0;
        this.unpick = view0;
    }

    public static KphotopickerItemSelectedPickerBinding bind(View view0) {
        int v = id.image;
        PhotoGalleryImageView photoGalleryImageView0 = (PhotoGalleryImageView)b.findChildViewById(view0, v);
        if(photoGalleryImageView0 != null) {
            v = id.unpick;
            View view1 = b.findChildViewById(view0, v);
            if(view1 != null) {
                return new KphotopickerItemSelectedPickerBinding(((FrameLayout)view0), photoGalleryImageView0, view1);
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerItemSelectedPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemSelectedPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemSelectedPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_selected_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemSelectedPickerBinding.bind(view0);
    }
}

