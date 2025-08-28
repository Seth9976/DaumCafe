package com.kakao.adfit.common.volley;

import android.os.Handler;
import com.kakao.adfit.p.f;
import java.util.concurrent.Executor;

public class c implements f {
    static class b implements Runnable {
        private final e a;
        private final g b;
        private final Runnable c;

        public b(e e0, g g0, Runnable runnable0) {
            super();
            this.a = e0;
            this.b = g0;
            this.c = runnable0;
        }

        @Override
        public void run() {
            if(this.a.s()) {
                this.a.c("canceled-at-delivery");
                return;
            }
            if(this.b.a()) {
                this.a.a(this.b.a);
            }
            else {
                this.a.a(this.b.c);
            }
            if(this.b.d) {
                this.a.a("intermediate-response");
            }
            else {
                this.a.c("done");
            }
            Runnable runnable0 = this.c;
            if(runnable0 != null) {
                runnable0.run();
            }
        }
    }

    private final Executor a;

    public c(Handler handler0) {
        class a implements Executor {
            final Handler a;
            final c b;

            public a(c c0, Handler handler0) {
                this.b = c0;
                this.a = handler0;
                super();
            }

            @Override
            public void execute(Runnable runnable0) {
                this.a.post(runnable0);
            }
        }

        super();
        this.a = new a(this, handler0);
    }

    @Override  // com.kakao.adfit.p.f
    public void a(e e0, VolleyError volleyError0) {
        e0.a("post-error");
        b c$b0 = new b(e0, g.a(volleyError0), null);
        this.a.execute(c$b0);
    }

    @Override  // com.kakao.adfit.p.f
    public void a(e e0, g g0) {
        this.a(e0, g0, null);
    }

    @Override  // com.kakao.adfit.p.f
    public void a(e e0, g g0, Runnable runnable0) {
        e0.t();
        e0.a("post-response");
        b c$b0 = new b(e0, g0, runnable0);
        this.a.execute(c$b0);
    }
}

