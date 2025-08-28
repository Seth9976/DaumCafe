package V0;

import java.util.concurrent.ThreadPoolExecutor;

public final class x extends s {
    public final s a;
    public final ThreadPoolExecutor b;

    public x(s s0, ThreadPoolExecutor threadPoolExecutor0) {
        this.a = s0;
        this.b = threadPoolExecutor0;
        super();
    }

    @Override  // V0.s
    public void onFailed(Throwable throwable0) {
        ThreadPoolExecutor threadPoolExecutor0;
        try {
            threadPoolExecutor0 = this.b;
            this.a.onFailed(throwable0);
        }
        catch(Throwable throwable1) {
            threadPoolExecutor0.shutdown();
            throw throwable1;
        }
        threadPoolExecutor0.shutdown();
    }

    @Override  // V0.s
    public void onLoaded(U u0) {
        ThreadPoolExecutor threadPoolExecutor0;
        try {
            threadPoolExecutor0 = this.b;
            this.a.onLoaded(u0);
        }
        catch(Throwable throwable0) {
            threadPoolExecutor0.shutdown();
            throw throwable0;
        }
        threadPoolExecutor0.shutdown();
    }
}

