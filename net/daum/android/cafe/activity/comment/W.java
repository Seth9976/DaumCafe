package net.daum.android.cafe.activity.comment;

import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;

public final class w implements View.OnTouchListener {
    public final CommentsFragment b;

    public w(CommentsFragment commentsFragment0) {
        super();
        this.b = commentsFragment0;
    }

    @Override  // android.view.View$OnTouchListener
    public final boolean onTouch(View view0, MotionEvent motionEvent0) {
        this.b.F = 0;
        return false;
    }
}

