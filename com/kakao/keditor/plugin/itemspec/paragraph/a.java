package com.kakao.keditor.plugin.itemspec.paragraph;

import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;
import com.kakao.keditor.databinding.KeItemParagraphBinding;
import com.kakao.keditor.widget.KeditorEditText;

public final class a implements View.OnKeyListener {
    public final KeditorEditText b;
    public final ParagraphItemSpec c;
    public final KeItemParagraphBinding d;

    public a(ParagraphItemSpec paragraphItemSpec0, KeItemParagraphBinding keItemParagraphBinding0, KeditorEditText keditorEditText0) {
        super();
        this.b = keditorEditText0;
        this.c = paragraphItemSpec0;
        this.d = keItemParagraphBinding0;
    }

    @Override  // android.view.View$OnKeyListener
    public final boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        return ParagraphItemSpec.onItemBound$lambda$5$lambda$4(this.b, this.c, this.d, view0, v, keyEvent0);
    }
}

