package com.kakao.kphotopicker.databinding;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.kphotopicker.R.id;
import com.kakao.kphotopicker.R.layout;
import com.kakao.kphotopicker.picker.item.PhotoGalleryImageView;

public final class KphotopickerItemFolderPickerBinding implements a {
    public final TextView count;
    public final TextView folderName;
    public final PhotoGalleryImageView image;
    private final LinearLayout rootView;

    private KphotopickerItemFolderPickerBinding(LinearLayout linearLayout0, TextView textView0, TextView textView1, PhotoGalleryImageView photoGalleryImageView0) {
        super();
        this.rootView = linearLayout0;
        this.count = textView0;
        this.folderName = textView1;
        this.image = photoGalleryImageView0;
    }

    public static KphotopickerItemFolderPickerBinding bind(View view0) {
        int v = id.count;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 != null) {
            v = id.folder_name;
            TextView textView1 = (TextView)b.findChildViewById(view0, v);
            if(textView1 != null) {
                v = id.image;
                PhotoGalleryImageView photoGalleryImageView0 = (PhotoGalleryImageView)b.findChildViewById(view0, v);
                if(photoGalleryImageView0 != null) {
                    return new KphotopickerItemFolderPickerBinding(((LinearLayout)view0), textView0, textView1, photoGalleryImageView0);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerItemFolderPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemFolderPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemFolderPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_folder_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemFolderPickerBinding.bind(view0);
    }
}

