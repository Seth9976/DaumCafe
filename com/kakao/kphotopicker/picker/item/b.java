package com.kakao.kphotopicker.picker.item;

import android.view.View.OnLongClickListener;
import android.view.View;
import androidx.recyclerview.widget.z1;

public final class b implements View.OnLongClickListener {
    public final z1 b;
    public final PickerAdapter c;
    public final int d;

    public b(z1 z10, PickerAdapter pickerAdapter0, int v) {
        super();
        this.b = z10;
        this.c = pickerAdapter0;
        this.d = v;
    }

    @Override  // android.view.View$OnLongClickListener
    public final boolean onLongClick(View view0) {
        return PickerAdapter.onBindViewHolder$lambda$1$lambda$0(this.b, this.c, this.d, view0);
    }
}

