package kotlinx.coroutines.reactive;

import U7.a;
import U7.l;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Result;
import kotlin.r;
import kotlinx.coroutines.P;
import kotlinx.coroutines.s;
import oe.c;
import oe.d;

public final class AwaitKt.awaitOne.2.1 implements c {
    public d b;
    public Object c;
    public boolean d;
    public boolean e;
    public final s f;
    public final Mode g;
    public final Object h;

    public AwaitKt.awaitOne.2.1(s s0, Mode mode0, Object object0) {
        super();
        this.f = s0;
        this.g = mode0;
        this.h = object0;
    }

    public final void a(a a0) {
        __monitor_enter(this);
        try {
            a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // oe.c
    public void onComplete() {
        s s0 = this.f;
        if(this.e) {
            AwaitKt.access$gotSignalInTerminalStateException(s0.getContext(), "onComplete");
            return;
        }
        this.e = true;
        Mode mode0 = this.g;
        if(this.d) {
            if(mode0 != Mode.FIRST_OR_DEFAULT && mode0 != Mode.FIRST && s0.isActive()) {
                s0.resumeWith(this.c);
            }
            return;
        }
        if(mode0 == Mode.FIRST_OR_DEFAULT || mode0 == Mode.SINGLE_OR_DEFAULT) {
            s0.resumeWith(this.h);
        }
        else if(s0.isActive()) {
            s0.resumeWith(Result.constructor-impl(r.createFailure(new NoSuchElementException("No value received via onNext for " + mode0))));
        }
    }

    @Override  // oe.c
    public void onError(Throwable throwable0) {
        s s0 = this.f;
        if(this.e) {
            AwaitKt.access$gotSignalInTerminalStateException(s0.getContext(), "onError");
            return;
        }
        this.e = true;
        s0.resumeWith(Result.constructor-impl(r.createFailure(throwable0)));
    }

    @Override  // oe.c
    public void onNext(Object object0) {
        d d0 = this.b;
        s s0 = this.f;
        if(d0 == null) {
            P.handleCoroutineException(s0.getContext(), new IllegalStateException("\'onNext\' was called before \'onSubscribe\'"));
            return;
        }
        if(this.e) {
            AwaitKt.access$gotSignalInTerminalStateException(s0.getContext(), "onNext");
            return;
        }
        Mode mode0 = this.g;
        switch(kotlinx.coroutines.reactive.a.$EnumSwitchMapping$0[mode0.ordinal()]) {
            case 1: 
            case 2: {
                if(this.d) {
                    AwaitKt.access$moreThanOneValueProvidedException(s0.getContext(), mode0);
                    return;
                }
                this.d = true;
                this.a(new a() {
                    final d $sub;

                    {
                        this.$sub = d0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$sub.cancel();
                    }
                });
                s0.resumeWith(object0);
                break;
            }
            case 3: 
            case 4: 
            case 5: {
                if(mode0 != Mode.SINGLE && mode0 != Mode.SINGLE_OR_DEFAULT || !this.d) {
                    this.c = object0;
                    this.d = true;
                    return;
                }
                this.a(new a() {
                    final d $sub;

                    {
                        this.$sub = d0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$sub.cancel();
                    }
                });
                if(s0.isActive()) {
                    s0.resumeWith(Result.constructor-impl(r.createFailure(new IllegalArgumentException("More than one onNext value for " + mode0))));
                    return;
                }
                break;
            }
        }
    }

    @Override  // oe.c
    public void onSubscribe(d d0) {
        if(this.b != null) {
            this.a(new a() {
                final d $sub;

                {
                    this.$sub = d0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$sub.cancel();
                }
            });
            return;
        }
        this.b = d0;
        kotlinx.coroutines.reactive.AwaitKt.awaitOne.2.1.onSubscribe.2 awaitKt$awaitOne$2$1$onSubscribe$20 = new l(d0) {
            final d $sub;

            {
                AwaitKt.awaitOne.2.1.this = awaitKt$awaitOne$2$10;
                this.$sub = d0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                kotlinx.coroutines.reactive.AwaitKt.awaitOne.2.1.onSubscribe.2.1 awaitKt$awaitOne$2$1$onSubscribe$2$10 = new a() {
                    final d $sub;

                    {
                        this.$sub = d0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$sub.cancel();
                    }
                };
                AwaitKt.awaitOne.2.1.this.a(awaitKt$awaitOne$2$1$onSubscribe$2$10);
            }
        };
        this.f.invokeOnCancellation(awaitKt$awaitOne$2$1$onSubscribe$20);
        this.a(new a(this.g) {
            final Mode $mode;
            final d $sub;

            {
                this.$sub = d0;
                this.$mode = mode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$sub.request((this.$mode == Mode.FIRST || this.$mode == Mode.FIRST_OR_DEFAULT ? 1L : 0x7FFFFFFFFFFFFFFFL));
            }
        });
    }
}

