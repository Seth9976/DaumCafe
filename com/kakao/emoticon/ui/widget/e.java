package com.kakao.emoticon.ui.widget;

import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;

public final class e implements View.OnTouchListener {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.view.View$OnTouchListener
    public final boolean onTouch(View view0, MotionEvent motionEvent0) {
        return true;
    }
}

