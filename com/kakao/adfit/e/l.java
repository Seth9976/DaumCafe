package com.kakao.adfit.e;

import android.os.Handler.Callback;
import android.os.Message;

public final class l implements Handler.Callback {
    public final f b;

    public l(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
        return f.a(this.b, message0);
    }
}

