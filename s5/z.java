package s5;

import android.os.Handler.Callback;
import android.os.Message;

public final class z implements Handler.Callback {
    public final C b;

    public z(C c0) {
        super();
        this.b = c0;
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        if(message0.what != 0) {
            return false;
        }
        C c0 = this.b;
        B b0 = (B)message0.obj;
        Object object0 = c0.a;
        __monitor_enter(object0);
        try {
            if(c0.c == b0 || c0.d == b0) {
                c0.a(b0, 2);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return true;
    }
}

