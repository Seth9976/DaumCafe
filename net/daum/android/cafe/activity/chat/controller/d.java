package net.daum.android.cafe.activity.chat.controller;

import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;

public final class d implements View.OnTouchListener {
    public final ChatRoomActivity b;

    public d(ChatRoomActivity chatRoomActivity0) {
        super();
        this.b = chatRoomActivity0;
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        this.b.hideSoftKeyboard();
        return false;
    }
}

