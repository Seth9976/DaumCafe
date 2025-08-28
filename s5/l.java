package s5;

import android.os.Message;

public final class l implements A {
    public final v a;

    public l(v v0) {
        super();
        this.a = v0;
    }

    @Override  // s5.A
    public void dismiss(int v) {
        Message message0 = v.D.obtainMessage(1, v, 0, this.a);
        v.D.sendMessage(message0);
    }

    @Override  // s5.A
    public void show() {
        Message message0 = v.D.obtainMessage(0, this.a);
        v.D.sendMessage(message0);
    }
}

