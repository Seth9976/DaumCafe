package w0;

import Bd.f;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import com.kakao.keditor.widget.extention.a;

public abstract class q {
    public q() {
        super();
    }

    public final void callbackFailAsync(int v, Handler handler0) {
        q.getHandler(handler0).post(new f(this, v, 8));
    }

    public final void callbackSuccessAsync(Typeface typeface0, Handler handler0) {
        q.getHandler(handler0).post(new a(26, this, typeface0));
    }

    public static Handler getHandler(Handler handler0) {
        return handler0 == null ? new Handler(Looper.getMainLooper()) : handler0;
    }

    public abstract void onFontRetrievalFailed(int arg1);

    public abstract void onFontRetrieved(Typeface arg1);
}

