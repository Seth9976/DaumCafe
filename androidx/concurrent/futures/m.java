package androidx.concurrent.futures;

import androidx.privacysandbox.ads.adservices.java.internal.a;
import com.google.common.util.concurrent.l1;

public abstract class m {
    public static l1 getFuture(j j0) {
        i i0 = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i0.c = n.create();
        l l0 = new l(i0);
        i0.b = l0;
        i0.a = j0.getClass();
        try {
            Object object0 = ((a)j0).attachCompleter(i0);
            if(object0 != null) {
                i0.a = object0;
                return l0;
            }
        }
        catch(Exception exception0) {
            l0.c.setException(exception0);
        }
        return l0;
    }
}

