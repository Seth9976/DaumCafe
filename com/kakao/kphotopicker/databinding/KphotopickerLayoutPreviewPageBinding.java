package com.kakao.kphotopicker.databinding;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import com.kakao.kphotopicker.R.id;
import com.kakao.kphotopicker.R.layout;

public final class KphotopickerLayoutPreviewPageBinding implements a {
    public final ImageView previewItemPhotoImage;
    private final FrameLayout rootView;
    public final AppCompatImageButton videoPlayButton;

    private KphotopickerLayoutPreviewPageBinding(FrameLayout frameLayout0, ImageView imageView0, AppCompatImageButton appCompatImageButton0) {
        super();
        this.rootView = frameLayout0;
        this.previewItemPhotoImage = imageView0;
        this.videoPlayButton = appCompatImageButton0;
    }

    public static KphotopickerLayoutPreviewPageBinding bind(View view0) {
        int v = id.preview_item_photo_image;
        ImageView imageView0 = (ImageView)b.findChildViewById(view0, v);
        if(imageView0 != null) {
            v = id.video_play_button;
            AppCompatImageButton appCompatImageButton0 = (AppCompatImageButton)b.findChildViewById(view0, v);
            if(appCompatImageButton0 != null) {
                return new KphotopickerLayoutPreviewPageBinding(((FrameLayout)view0), imageView0, appCompatImageButton0);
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

    public static KphotopickerLayoutPreviewPageBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerLayoutPreviewPageBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerLayoutPreviewPageBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_layout_preview_page, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerLayoutPreviewPageBinding.bind(view0);
    }
}

