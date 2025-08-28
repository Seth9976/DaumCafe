package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Fd.d;
import android.view.View.OnClickListener;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public final class k implements View.OnClickListener {
    public final OtableCommentWriterView b;

    public k(OtableCommentWriterView otableCommentWriterView0) {
        super();
        this.b = otableCommentWriterView0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        int v = view0.getId();
        OtableCommentWriterView otableCommentWriterView0 = this.b;
        if(v == T0.comment_writer_attach_remove) {
            if(!otableCommentWriterView0.e()) {
                d d0 = otableCommentWriterView0.d;
                if(d0 == null) {
                    A.throwUninitializedPropertyAccessException("attachLayout");
                    d0 = null;
                }
                d0.clear();
                otableCommentWriterView0.h();
                otableCommentWriterView0.g();
            }
        }
        else if(v == T0.iv_remove) {
            otableCommentWriterView0.h();
            otableCommentWriterView0.g();
        }
    }
}

