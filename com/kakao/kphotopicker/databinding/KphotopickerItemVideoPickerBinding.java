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

public final class KphotopickerItemVideoPickerBinding implements a {
    public final View border;
    public final PhotoGalleryImageView image;
    public final TextView index;
    public final View indexBg;
    public final FrameLayout layerIndex;
    private final FrameLayout rootView;
    public final TextView videoDurationText;

    private KphotopickerItemVideoPickerBinding(FrameLayout frameLayout0, View view0, PhotoGalleryImageView photoGalleryImageView0, TextView textView0, View view1, FrameLayout frameLayout1, TextView textView1) {
        super();
        this.rootView = frameLayout0;
        this.border = view0;
        this.image = photoGalleryImageView0;
        this.index = textView0;
        this.indexBg = view1;
        this.layerIndex = frameLayout1;
        this.videoDurationText = textView1;
    }

    public static KphotopickerItemVideoPickerBinding bind(View view0) {
        int v = id.border;
        View view1 = b.findChildViewById(view0, v);
        if(view1 != null) {
            v = id.image;
            View view2 = b.findChildViewById(view0, v);
            if(((PhotoGalleryImageView)view2) != null) {
                v = id.index;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    v = id.index_bg;
                    View view4 = b.findChildViewById(view0, v);
                    if(view4 != null) {
                        v = id.layer_index;
                        View view5 = b.findChildViewById(view0, v);
                        if(((FrameLayout)view5) != null) {
                            v = id.video_duration_text;
                            View view6 = b.findChildViewById(view0, v);
                            if(((TextView)view6) != null) {
                                return new KphotopickerItemVideoPickerBinding(((FrameLayout)view0), view1, ((PhotoGalleryImageView)view2), ((TextView)view3), view4, ((FrameLayout)view5), ((TextView)view6));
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

    public static KphotopickerItemVideoPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemVideoPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemVideoPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_video_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemVideoPickerBinding.bind(view0);
    }
}

