package com.airbnb.lottie.compose;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import kotlin.coroutines.d;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C;

public final class LottieCompositionResultImpl implements j {
    public static final int $stable;
    public final A b;
    public final D0 c;
    public final D0 d;
    public final a2 e;
    public final a2 f;
    public final a2 g;
    public final a2 h;

    public LottieCompositionResultImpl() {
        super();
        this.b = C.CompletableDeferred$default(null, 1, null);
        this.c = S1.mutableStateOf$default(null, null, 2, null);
        this.d = S1.mutableStateOf$default(null, null, 2, null);
        this.e = N1.derivedStateOf(new a() {
            {
                LottieCompositionResultImpl.this = lottieCompositionResultImpl0;
                super(0);
            }

            public final Boolean invoke() {
                return LottieCompositionResultImpl.this.getValue() != null || LottieCompositionResultImpl.this.getError() != null ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.f = N1.derivedStateOf(new a() {
            {
                LottieCompositionResultImpl.this = lottieCompositionResultImpl0;
                super(0);
            }

            public final Boolean invoke() {
                return LottieCompositionResultImpl.this.getValue() != null || LottieCompositionResultImpl.this.getError() != null;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.g = N1.derivedStateOf(new a() {
            {
                LottieCompositionResultImpl.this = lottieCompositionResultImpl0;
                super(0);
            }

            public final Boolean invoke() {
                return LottieCompositionResultImpl.this.getError() == null ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.h = N1.derivedStateOf(new a() {
            {
                LottieCompositionResultImpl.this = lottieCompositionResultImpl0;
                super(0);
            }

            public final Boolean invoke() {
                return LottieCompositionResultImpl.this.getValue() == null ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    @Override  // com.airbnb.lottie.compose.j
    public Object await(d d0) {
        return ((B)this.b).await(d0);
    }

    public final void complete$lottie_compose_release(com.airbnb.lottie.j j0) {
        __monitor_enter(this);
        try {
            kotlin.jvm.internal.A.checkNotNullParameter(j0, "composition");
            if(!this.isComplete()) {
                this.c.setValue(j0);
                ((B)this.b).complete(j0);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return;
    label_11:
        __monitor_exit(this);
    }

    public final void completeExceptionally$lottie_compose_release(Throwable throwable0) {
        __monitor_enter(this);
        try {
            kotlin.jvm.internal.A.checkNotNullParameter(throwable0, "error");
            if(!this.isComplete()) {
                this.d.setValue(throwable0);
                ((B)this.b).completeExceptionally(throwable0);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_9:
        __monitor_exit(this);
        return;
    label_11:
        __monitor_exit(this);
    }

    @Override  // com.airbnb.lottie.compose.j
    public Throwable getError() {
        return (Throwable)this.d.getValue();
    }

    @Override  // com.airbnb.lottie.compose.j
    public com.airbnb.lottie.j getValue() {
        return (com.airbnb.lottie.j)this.c.getValue();
    }

    @Override  // com.airbnb.lottie.compose.j
    public Object getValue() {
        return this.getValue();
    }

    @Override  // com.airbnb.lottie.compose.j
    public boolean isComplete() {
        return ((Boolean)this.f.getValue()).booleanValue();
    }

    @Override  // com.airbnb.lottie.compose.j
    public boolean isFailure() {
        return ((Boolean)this.g.getValue()).booleanValue();
    }

    @Override  // com.airbnb.lottie.compose.j
    public boolean isLoading() {
        return ((Boolean)this.e.getValue()).booleanValue();
    }

    @Override  // com.airbnb.lottie.compose.j
    public boolean isSuccess() {
        return ((Boolean)this.h.getValue()).booleanValue();
    }
}

