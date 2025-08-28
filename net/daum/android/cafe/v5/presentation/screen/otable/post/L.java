package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;

public final class l implements a {
    public final int b;
    public final p c;

    public l(p p0, int v) {
        this.b = v;
        this.c = p0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                WriterSuspendStatus writerSuspendStatus0 = this.c.c.getCommentWriterSuspended().toggle();
                ((I)this.c.e).onClickProfileSuspend(this.c.d.getWriter().getProfileId(), writerSuspendStatus0);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 1: {
                ((I)this.c.e).onClickEdit(this.c.d);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 2: {
                OtableRequestCommentId otableRequestCommentId0 = this.c.d.toRequestCommentId();
                ((I)this.c.e).onClickDelete(otableRequestCommentId0);
                this.c.dismiss();
                return L.INSTANCE;
            }
            case 3: {
                ((I)this.c.e).onClickReport(this.c.d.getCommentId());
                this.c.dismiss();
                return L.INSTANCE;
            }
            default: {
                ((I)this.c.e).onClickBlock(this.c.d.getWriter().getProfileId());
                this.c.dismiss();
                return L.INSTANCE;
            }
        }
    }
}

