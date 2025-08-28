package w2;

import android.util.Log;
import com.airbnb.lottie.G;
import java.util.HashSet;

public final class c implements G {
    public static final HashSet a;

    static {
        c.a = new HashSet();
    }

    public c() {
        super();
    }

    @Override  // com.airbnb.lottie.G
    public void debug(String s) {
        this.debug(s, null);
    }

    @Override  // com.airbnb.lottie.G
    public void debug(String s, Throwable throwable0) {
        if(com.airbnb.lottie.c.DBG) {
            Log.d("LOTTIE", s, throwable0);
        }
    }

    @Override  // com.airbnb.lottie.G
    public void error(String s, Throwable throwable0) {
        if(com.airbnb.lottie.c.DBG) {
            Log.d("LOTTIE", s, throwable0);
        }
    }

    @Override  // com.airbnb.lottie.G
    public void warning(String s) {
        this.warning(s, null);
    }

    @Override  // com.airbnb.lottie.G
    public void warning(String s, Throwable throwable0) {
        HashSet hashSet0 = c.a;
        if(hashSet0.contains(s)) {
            return;
        }
        Log.w("LOTTIE", s, throwable0);
        hashSet0.add(s);
    }
}

