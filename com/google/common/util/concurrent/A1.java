package com.google.common.util.concurrent;

import androidx.compose.ui.contentcapture.a;

public final class a1 extends k implements Runnable {
    public l1 i;

    @Override  // com.google.common.util.concurrent.r
    public final void b() {
        this.i = null;
    }

    @Override  // com.google.common.util.concurrent.r
    public final String k() {
        l1 l10 = this.i;
        if(l10 != null) {
            String s = String.valueOf(l10);
            return a.i(s.length() + 11, "delegate=[", s, "]");
        }
        return null;
    }

    @Override
    public void run() {
        l1 l10 = this.i;
        if(l10 != null) {
            this.setFuture(l10);
        }
    }
}

