package j4;

import android.os.Handler;
import com.kakao.keditor.widget.extention.a;

public final class m {
    public final Handler a;
    public final Object b;
    public boolean c;

    public m(Handler handler0, Object object0) {
        super();
        this.a = handler0;
        this.b = object0;
    }

    public void dispatch(l l0) {
        a a0 = new a(5, this, l0);
        this.a.post(a0);
    }

    public void release() {
        this.c = true;
    }
}

