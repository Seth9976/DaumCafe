package net.daum.android.cafe.v5.presentation.screen.view;

import android.view.KeyEvent;
import android.view.View.OnKeyListener;
import android.view.View;

public final class u implements View.OnKeyListener {
    @Override  // android.view.View$OnKeyListener
    public final boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        return keyEvent0.getKeyCode() == 66;
    }
}

