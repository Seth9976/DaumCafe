package gb;

import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class a implements Runnable {
    public final int b;
    public final f c;

    public a(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override
    public final void run() {
        f f0 = this.c;
        if(this.b != 0) {
            f0.getClass();
            f0.l(ErrorLayoutType.API_RESULT_EXCEPTION_NOT_LOGINED);
            return;
        }
        f0.i.initLoad();
    }
}

