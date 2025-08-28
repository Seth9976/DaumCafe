package t4;

import E4.g;
import E4.h;
import java.util.concurrent.ExecutorService;
import z4.c;

public abstract class j0 {
    public static final ExecutorService a;

    static {
        j0.a = ((g)h.zaa()).zac(2, new c("GAC_Executor"), 2);
    }

    public static ExecutorService zaa() {
        return j0.a;
    }
}

