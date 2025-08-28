package com.kakao.kphotopicker.databinding;

import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.kphotopicker.R.layout;

public final class KphotopickerActivityPhotoPickerBinding implements a {
    public final FragmentContainerView contentView;
    private final FragmentContainerView rootView;

    private KphotopickerActivityPhotoPickerBinding(FragmentContainerView fragmentContainerView0, FragmentContainerView fragmentContainerView1) {
        super();
        this.rootView = fragmentContainerView0;
        this.contentView = fragmentContainerView1;
    }

    public static KphotopickerActivityPhotoPickerBinding bind(View view0) {
        if(view0 == null) {
            throw new NullPointerException("rootView");
        }
        return new KphotopickerActivityPhotoPickerBinding(((FragmentContainerView)view0), ((FragmentContainerView)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public FragmentContainerView getRoot() {
        return this.rootView;
    }

    public static KphotopickerActivityPhotoPickerBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerActivityPhotoPickerBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerActivityPhotoPickerBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_activity_photo_picker, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerActivityPhotoPickerBinding.bind(view0);
    }
}

