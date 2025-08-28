package net.daum.android.cafe;

import android.view.inputmethod.InputMethodManager;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.E;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterView;

public final class j0 extends L0 {
    public final F a;
    public final s b;

    public j0(F f0, s s0) {
        super();
        this.a = f0;
        this.b = s0;
    }

    @Override  // net.daum.android.cafe.L0
    public void injectOtableCommentWriterView(OtableCommentWriterView otableCommentWriterView0) {
        E.injectFragment(otableCommentWriterView0, this.b.a);
        E.injectInputManager(otableCommentWriterView0, ((InputMethodManager)this.a.N.get()));
    }
}

