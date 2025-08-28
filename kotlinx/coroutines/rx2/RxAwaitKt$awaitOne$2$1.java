package kotlinx.coroutines.rx2;

import U7.l;
import io.reactivex.disposables.b;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;
import v7.H;

public final class RxAwaitKt.awaitOne.2.1 implements H {
    public b b;
    public Object c;
    public boolean d;
    public final s e;
    public final Mode f;
    public final Object g;

    public RxAwaitKt.awaitOne.2.1(s s0, Mode mode0, Object object0) {
        super();
        this.e = s0;
        this.f = mode0;
        this.g = object0;
    }

    @Override  // v7.H
    public void onComplete() {
        s s0 = this.e;
        if(this.d) {
            if(s0.isActive()) {
                s0.resumeWith(this.c);
            }
            return;
        }
        Mode mode0 = this.f;
        if(mode0 == Mode.FIRST_OR_DEFAULT) {
            s0.resumeWith(this.g);
            return;
        }
        if(s0.isActive()) {
            s0.resumeWith(Result.constructor-impl(r.createFailure(new NoSuchElementException("No value received via onNext for " + mode0))));
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        Object object0 = Result.constructor-impl(r.createFailure(throwable0));
        this.e.resumeWith(object0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Mode mode0 = this.f;
        s s0 = this.e;
        b b0 = null;
        switch(e.$EnumSwitchMapping$0[mode0.ordinal()]) {
            case 1: 
            case 2: {
                if(!this.d) {
                    this.d = true;
                    s0.resumeWith(object0);
                    b b1 = this.b;
                    if(b1 == null) {
                        A.throwUninitializedPropertyAccessException("subscription");
                    }
                    else {
                        b0 = b1;
                    }
                    b0.dispose();
                }
                return;
            }
            case 3: 
            case 4: {
                if(mode0 == Mode.SINGLE && this.d) {
                    if(s0.isActive()) {
                        s0.resumeWith(Result.constructor-impl(r.createFailure(new IllegalArgumentException("More than one onNext value for " + mode0))));
                    }
                    b b2 = this.b;
                    if(b2 == null) {
                        A.throwUninitializedPropertyAccessException("subscription");
                    }
                    else {
                        b0 = b2;
                    }
                    b0.dispose();
                    return;
                }
                this.c = object0;
                this.d = true;
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.b = b0;
        kotlinx.coroutines.rx2.RxAwaitKt.awaitOne.2.1.onSubscribe.1 rxAwaitKt$awaitOne$2$1$onSubscribe$10 = new l() {
            final b $sub;

            {
                this.$sub = b0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$sub.dispose();
            }
        };
        this.e.invokeOnCancellation(rxAwaitKt$awaitOne$2$1$onSubscribe$10);
    }
}

