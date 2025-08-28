package kotlinx.coroutines.flow;

import U7.p;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;

public final class StartedLazily implements c0 {
    public StartedLazily() {
        super();
    }

    @Override  // kotlinx.coroutines.flow.c0
    public h command(e0 e00) {
        return j.flow(new p(null) {
            final e0 $subscriptionCount;
            private Object L$0;
            int label;

            {
                this.$subscriptionCount = e00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.StartedLazily.command.1(this.$subscriptionCount, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((kotlinx.coroutines.flow.StartedLazily.command.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        StartedLazily.command.1.1 startedLazily$command$1$10 = new StartedLazily.command.1.1(new Ref.BooleanRef(), i0);
                        this.label = 1;
                        if(this.$subscriptionCount.collect(startedLazily$command$1$10, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                throw new KotlinNothingValueException();
            }
        });
    }

    @Override
    public String toString() {
        return "SharingStarted.Lazily";
    }
}

