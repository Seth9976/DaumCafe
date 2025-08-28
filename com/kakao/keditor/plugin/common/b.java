package com.kakao.keditor.plugin.common;

import O4.f;
import android.app.Dialog;
import android.content.DialogInterface.OnShowListener;
import android.content.DialogInterface;
import android.view.View.OnCreateContextMenuListener;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;

public final class b implements DialogInterface.OnShowListener {
    public final int a;
    public final View.OnCreateContextMenuListener b;

    public b(View.OnCreateContextMenuListener view$OnCreateContextMenuListener0, int v) {
        this.a = v;
        this.b = view$OnCreateContextMenuListener0;
        super();
    }

    @Override  // android.content.DialogInterface$OnShowListener
    public final void onShow(DialogInterface dialogInterface0) {
        View.OnCreateContextMenuListener view$OnCreateContextMenuListener0 = this.b;
        if(this.a != 0) {
            View view0 = ((Dialog)view$OnCreateContextMenuListener0).findViewById(f.design_bottom_sheet);
            A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((FrameLayout)view0).setBackgroundResource(Q0.transparent);
            return;
        }
        LinkFormDialog.onCreateView$lambda$0(((LinkFormDialog)view$OnCreateContextMenuListener0), dialogInterface0);
    }
}

