package net.daum.android.cafe.widget.list;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;

public class ArticleStoppableListView extends ListView {
    public boolean b;

    public ArticleStoppableListView(Context context0) {
        super(context0);
        this.b = true;
    }

    public ArticleStoppableListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = true;
    }

    public ArticleStoppableListView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = true;
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.AbsListView
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        return this.b ? super.onInterceptTouchEvent(motionEvent0) : false;
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.AbsListView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return this.b ? super.onTouchEvent(motionEvent0) : false;
    }

    public void setEnablePager(boolean z) {
        this.b = z;
    }
}

