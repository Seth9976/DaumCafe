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

public final class KphotopickerItemMediaPermissionActionBinding implements a {
    public final TextView mediaPermissionDesc;
    public final TextView mediaPermissionTitle;
    private final LinearLayout rootView;

    private KphotopickerItemMediaPermissionActionBinding(LinearLayout linearLayout0, TextView textView0, TextView textView1) {
        super();
        this.rootView = linearLayout0;
        this.mediaPermissionDesc = textView0;
        this.mediaPermissionTitle = textView1;
    }

    public static KphotopickerItemMediaPermissionActionBinding bind(View view0) {
        int v = id.media_permission_desc;
        TextView textView0 = (TextView)b.findChildViewById(view0, v);
        if(textView0 != null) {
            v = id.media_permission_title;
            TextView textView1 = (TextView)b.findChildViewById(view0, v);
            if(textView1 != null) {
                return new KphotopickerItemMediaPermissionActionBinding(((LinearLayout)view0), textView0, textView1);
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

    public static KphotopickerItemMediaPermissionActionBinding inflate(LayoutInflater layoutInflater0) {
        return KphotopickerItemMediaPermissionActionBinding.inflate(layoutInflater0, null, false);
    }

    public static KphotopickerItemMediaPermissionActionBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(layout.kphotopicker_item_media_permission_action, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return KphotopickerItemMediaPermissionActionBinding.bind(view0);
    }
}

