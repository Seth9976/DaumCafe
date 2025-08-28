package com.bumptech.glide.load.engine;

import android.os.Handler.Callback;
import android.os.Message;

public final class a0 implements Handler.Callback {
    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        if(message0.what == 1) {
            ((X)message0.obj).recycle();
            return true;
        }
        return false;
    }
}

