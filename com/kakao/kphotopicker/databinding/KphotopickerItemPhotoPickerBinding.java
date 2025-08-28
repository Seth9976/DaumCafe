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
import com.kakao.kphotopicker.picker.item.PhotoGalleryImageView;

public final class KphotopickerItemPhotoPickerBinding implements a {
    public final View border;
    public final View gif;
    public final PhotoGalleryImageView image;
    public final TextView index;
    public final View indexBg;
    public final FrameLayout layerIndex;
    private final FrameLayout rootView;

    private KphotopickerItemPhotoPickerBinding(FrameLayout frameLayout0, View view0, View view1, PhotoGalleryImageView photoGalleryImageView0, TextView textView0, View view2, FrameLayout frameLayout1) {
        super();
        this.rootView = frameLayout0;
        this.border = view0;
        this.gif = view1;
        this.image = photoGalleryImageView0;
        this.index = textView0;
        this.indexBg = view2;
        this.layerIndex = frameLayout1;
    }

    public static KphotopickerItemPhotoPickerBinding bind(View view0) {
        int v = id.border;
        View view1 = b.findChildViewById(view0, v);
        if(view1 != null) {
            v = id.gif;
            View view2 = b.findChildViewById(view0, v);
            if(view2 != null) {
                v = id.image;
                View view3 = b.findChildViewById(view0, v);
                if(((PhotoGalleryImageView)view3) != null) {
                    v = id.index;
                    View view4 = b.findChildViewById(view0, v);
                    if(((TextView)view4) != null) {
                        v = id.index_bg;
                        View view5 = b.findChildViewById(view0, v);
                        if(view5 != null) {
                            v = id.layer_index;
                            View view6 = b.findChildViewById(view0, v);
                            if(((FrameLayout)view6) != null) {
                                return new KphotopickerItemPhotoPickerBinding(((FrameLayout)view0), view1, view2, ((PhotoGalleryImageView)view3), ((TextView)view4), view5, ((FrameLayout)view6));
                            }
                        }
                    }
                }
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

    public static KphotopickerItemPhotoPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemPhotoPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemPhotoPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_photo_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemPhotoPickerBinding.bind(view0);
    }
}

