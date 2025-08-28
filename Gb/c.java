package gb;

import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class c implements Runnable {
    public final int b;
    public final d c;

    public c(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override
    public final void run() {
        d d0 = this.c;
        if(this.b != 0) {
            d0.getClass();
            d0.b.l(ErrorLayoutType.API_RESULT_EXCEPTION_NOT_LOGINED);
            return;
        }
        d0.b.i.loadData();
    }
}

