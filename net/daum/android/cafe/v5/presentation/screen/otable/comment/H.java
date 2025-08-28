package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import android.widget.FrameLayout;
import p7.v;
import r7.b;
import r7.c;

public abstract class h extends FrameLayout implements c {
    public v b;
    public boolean c;

    public final v componentManager() {
        if(this.b == null) {
            this.b = new v(this, true);
        }
        return this.b;
    }

    @Override  // r7.c
    public b componentManager() {
        return this.componentManager();
    }

    @Override  // r7.c
    public final Object generatedComponent() {
        return this.componentManager().generatedComponent();
    }
}

