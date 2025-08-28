package androidx.work.impl.constraints.controllers;

import U1.h;
import U7.p;
import androidx.work.impl.model.K;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.j;

public abstract class ConstraintController {
    public final h a;

    public ConstraintController(h h0) {
        A.checkNotNullParameter(h0, "tracker");
        super();
        this.a = h0;
    }

    public abstract int getReason();

    public static void getReason$annotations() {
    }

    public abstract boolean hasConstraint(K arg1);

    public final boolean isConstrained(K k0) {
        A.checkNotNullParameter(k0, "workSpec");
        return this.hasConstraint(k0) && this.isConstrained(this.a.readSystemState());
    }

    public abstract boolean isConstrained(Object arg1);

    public final kotlinx.coroutines.flow.h track() {
        return j.callbackFlow(new p(null) {
            private Object L$0;
            int label;

            {
                ConstraintController.this = constraintController0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.work.impl.constraints.controllers.ConstraintController.track.1(ConstraintController.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((androidx.work.impl.constraints.controllers.ConstraintController.track.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        c c0 = new c(ConstraintController.this, y0);
                        ConstraintController.this.a.addListener(c0);
                        androidx.work.impl.constraints.controllers.ConstraintController.track.1.1 constraintController$track$1$10 = new U7.a(c0) {
                            final c $listener;

                            {
                                ConstraintController.this = constraintController0;
                                this.$listener = c0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                ConstraintController.this.a.removeListener(this.$listener);
                            }
                        };
                        this.label = 1;
                        return ProduceKt.awaitClose(y0, constraintController$track$1$10, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }
}

