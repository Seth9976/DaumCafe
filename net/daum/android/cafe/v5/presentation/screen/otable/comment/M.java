package net.daum.android.cafe.v5.presentation.screen.otable.comment;

public final class m implements Runnable {
    public final int b;
    public final OtableCommentWriterView c;

    public m(OtableCommentWriterView otableCommentWriterView0, int v) {
        this.b = v;
        this.c = otableCommentWriterView0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.requestLayout();
            return;
        }
        OtableCommentWriterView.c(this.c);
    }
}

