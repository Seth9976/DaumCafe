package androidx.activity.result;

import U7.a;
import j.b;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.n;
import s0.r;

public final class ActivityResultCallerLauncher extends f {
    public final f a;
    public final b b;
    public final Object c;
    public final b d;

    public ActivityResultCallerLauncher(f f0, b b0, Object object0) {
        A.checkNotNullParameter(f0, "launcher");
        A.checkNotNullParameter(b0, "callerContract");
        super();
        this.a = f0;
        this.b = b0;
        this.c = object0;
        this.d = (b)n.lazy(new a() {
            {
                ActivityResultCallerLauncher.this = activityResultCallerLauncher0;
                super(0);
            }

            public final e invoke() {
                return new e(ActivityResultCallerLauncher.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }).getValue();
    }

    public final b getCallerContract() {
        return this.b;
    }

    public final Object getCallerInput() {
        return this.c;
    }

    @Override  // androidx.activity.result.f
    public b getContract() {
        return this.d;
    }

    @Override  // androidx.activity.result.f
    public void launch(Object object0, r r0) {
        this.launch(((L)object0), r0);
    }

    public void launch(L l0, r r0) {
        A.checkNotNullParameter(l0, "input");
        this.a.launch(this.c, r0);
    }

    @Override  // androidx.activity.result.f
    public void unregister() {
        this.a.unregister();
    }
}

