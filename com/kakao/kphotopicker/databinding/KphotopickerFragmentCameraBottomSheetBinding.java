package com.kakao.kphotopicker.databinding;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.kphotopicker.R.id;
import com.kakao.kphotopicker.R.layout;

public final class KphotopickerFragmentCameraBottomSheetBinding implements a {
    public final RecyclerView cameraList;
    private final LinearLayout rootView;

    private KphotopickerFragmentCameraBottomSheetBinding(LinearLayout linearLayout0, RecyclerView recyclerView0) {
        super();
        this.rootView = linearLayout0;
        this.cameraList = recyclerView0;
    }

    public static KphotopickerFragmentCameraBottomSheetBinding bind(View view0) {
        int v = id.camera_list;
        RecyclerView recyclerView0 = (RecyclerView)b.findChildViewById(view0, v);
        if(recyclerView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new KphotopickerFragmentCameraBottomSheetBinding(((LinearLayout)view0), recyclerView0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static KphotopickerFragmentCameraBottomSheetBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerFragmentCameraBottomSheetBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerFragmentCameraBottomSheetBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_fragment_camera_bottom_sheet, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerFragmentCameraBottomSheetBinding.bind(view0);
    }
}

