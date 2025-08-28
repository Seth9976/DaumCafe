package com.kakao.keditor.plugin.pluginspec.imagegrid.layout;

import android.view.View.OnLongClickListener;
import android.view.View;

public final class c implements View.OnLongClickListener {
    public final DragAndDropManager b;
    public final View c;

    public c(DragAndDropManager autoTemplateLayout$LayoutManager$DragAndDropManager0, View view0) {
        super();
        this.b = autoTemplateLayout$LayoutManager$DragAndDropManager0;
        this.c = view0;
    }

    @Override  // android.view.View$OnLongClickListener
    public final boolean onLongClick(View view0) {
        return DragAndDropManager.enableDragAndDropForChild$lambda$2(this.b, this.c, view0);
    }
}

