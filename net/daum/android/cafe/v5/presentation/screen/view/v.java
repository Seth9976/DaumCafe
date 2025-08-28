package net.daum.android.cafe.v5.presentation.screen.view;

import U7.l;
import android.view.KeyEvent;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;

public final class v implements TextView.OnEditorActionListener {
    public final l a;
    public final OcafeSearchInputKeywordView b;

    public v(l l0, OcafeSearchInputKeywordView ocafeSearchInputKeywordView0) {
        super();
        this.a = l0;
        this.b = ocafeSearchInputKeywordView0;
    }

    @Override  // android.widget.TextView$OnEditorActionListener
    public final boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
        if(v == 3) {
            String s = this.b.getKeyword();
            this.a.invoke(s);
            return true;
        }
        return false;
    }
}

