package com.kakao.keditor.plugin.itemspec.textlist;

import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;
import android.widget.LinearLayout;
import com.kakao.keditor.plugin.databinding.KeItemListContentBinding;

public final class a implements View.OnKeyListener {
    public final KeItemListContentBinding b;
    public final TextListItem c;
    public final LinearLayout d;
    public final TextListItemSpec e;
    public final View f;

    public a(KeItemListContentBinding keItemListContentBinding0, TextListItem textListItem0, LinearLayout linearLayout0, TextListItemSpec textListItemSpec0, View view0) {
        super();
        this.b = keItemListContentBinding0;
        this.c = textListItem0;
        this.d = linearLayout0;
        this.e = textListItemSpec0;
        this.f = view0;
    }

    @Override  // android.view.View$OnKeyListener
    public final boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        return TextListItemSpec.addItemView$lambda$15$lambda$14$lambda$13(this.b, this.c, this.d, this.e, this.f, view0, v, keyEvent0);
    }
}

