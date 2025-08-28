package Fd;

import Ib.v3;
import android.view.View;
import kotlin.collections.h0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.commentwrite.CommentAttachment;

public final class a implements Runnable {
    public final int b;
    public final d c;

    public a(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.b.svCommentWriterMultiAttachImage.fullScroll(66);
            return;
        }
        d d0 = this.c;
        int v = 0;
        for(Object object0: d0.c) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(((CommentAttachment)object0).isBlackImage()) {
                View view0 = d0.b.llCommentWriterMultiPhotos.getChildAt(v);
                if(view0 != null) {
                    ViewKt.setVisible(v3.bind(view0).vMarkBlackImage);
                }
            }
            ++v;
        }
    }
}

