package kotlinx.coroutines.flow;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;

public final class StartedLazily.command.1.1 implements i {
    public final Ref.BooleanRef b;
    public final i c;

    public StartedLazily.command.1.1(Ref.BooleanRef ref$BooleanRef0, i i0) {
        super();
        this.b = ref$BooleanRef0;
        this.c = i0;
    }

    public final Object emit(int v, d d0) {
        kotlinx.coroutines.flow.StartedLazily.command.1.1.emit.1 startedLazily$command$1$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.StartedLazily.command.1.1.emit.1) {
            startedLazily$command$1$1$emit$10 = (kotlinx.coroutines.flow.StartedLazily.command.1.1.emit.1)d0;
            int v1 = startedLazily$command$1$1$emit$10.label;
            if((v1 & 0x80000000) == 0) {
                startedLazily$command$1$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        StartedLazily.command.1.1.this = startedLazily$command$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return StartedLazily.command.1.1.this.emit(0, this);
                    }
                };
            }
            else {
                startedLazily$command$1$1$emit$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            startedLazily$command$1$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    StartedLazily.command.1.1.this = startedLazily$command$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return StartedLazily.command.1.1.this.emit(0, this);
                }
            };
        }
        Object object0 = startedLazily$command$1$1$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(startedLazily$command$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(v > 0) {
                    Ref.BooleanRef ref$BooleanRef0 = this.b;
                    if(!ref$BooleanRef0.element) {
                        ref$BooleanRef0.element = true;
                        startedLazily$command$1$1$emit$10.label = 1;
                        return this.c.emit(SharingCommand.START, startedLazily$command$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
                    }
                }
                return L.INSTANCE;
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

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Number)object0).intValue(), d0);
    }
}

