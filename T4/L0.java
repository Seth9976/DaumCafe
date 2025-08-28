package t4;

import android.os.Message;

public final class l0 implements c {
    public final i a;

    public l0(i i0) {
        super();
        this.a = i0;
    }

    @Override  // t4.c
    public final void onBackgroundStateChanged(boolean z) {
        Message message0 = this.a.o.obtainMessage(1, Boolean.valueOf(z));
        this.a.o.sendMessage(message0);
    }
}

