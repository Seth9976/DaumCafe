package kotlinx.coroutines.flow;

import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

public final class StartedWhileSubscribed implements c0 {
    public final long a;
    public final long b;

    public StartedWhileSubscribed(long v, long v1) {
        super();
        this.a = v;
        this.b = v1;
        if(Long.compare(v, 0L) < 0) {
            throw new IllegalArgumentException(a.j(v, "stopTimeout(", " ms) cannot be negative").toString());
        }
        if(v1 < 0L) {
            throw new IllegalArgumentException(a.j(v1, "replayExpiration(", " ms) cannot be negative").toString());
        }
    }

    @Override  // kotlinx.coroutines.flow.c0
    public h command(e0 e00) {
        return j.distinctUntilChanged(j.dropWhile(j.transformLatest(e00, new q(null) {
            int I$0;
            private Object L$0;
            int label;

            {
                StartedWhileSubscribed.this = startedWhileSubscribed0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Number)object1).intValue(), ((d)object2));
            }

            public final Object invoke(i i0, int v, d d0) {
                kotlinx.coroutines.flow.StartedWhileSubscribed.command.1 startedWhileSubscribed$command$10 = new kotlinx.coroutines.flow.StartedWhileSubscribed.command.1(StartedWhileSubscribed.this, d0);
                startedWhileSubscribed$command$10.L$0 = i0;
                startedWhileSubscribed$command$10.I$0 = v;
                return startedWhileSubscribed$command$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i0 = (i)this.L$0;
                        if(this.I$0 > 0) {
                            this.label = 1;
                            if(i0.emit(SharingCommand.START, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.L$0 = i0;
                            this.label = 2;
                            if(DelayKt.delay(StartedWhileSubscribed.this.a, this) == object1) {
                                return object1;
                            }
                        label_24:
                            if(StartedWhileSubscribed.this.b > 0L) {
                                this.L$0 = i0;
                                this.label = 3;
                                if(i0.emit(SharingCommand.STOP, this) == object1) {
                                    return object1;
                                }
                            label_29:
                                this.L$0 = i0;
                                this.label = 4;
                                if(DelayKt.delay(StartedWhileSubscribed.this.b, this) == object1) {
                                    return object1;
                                }
                            }
                        label_33:
                            this.L$0 = null;
                            this.label = 5;
                            if(i0.emit(SharingCommand.STOP_AND_RESET_REPLAY_CACHE, this) == object1) {
                                return object1;
                            }
                        }
                        break;
                    }
                    case 2: {
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_24;
                    }
                    case 3: {
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_29;
                    }
                    case 4: {
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_33;
                    }
                    case 1: 
                    case 5: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }), new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.StartedWhileSubscribed.command.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SharingCommand)object0), ((d)object1));
            }

            public final Object invoke(SharingCommand sharingCommand0, d d0) {
                return ((kotlinx.coroutines.flow.StartedWhileSubscribed.command.2)this.create(sharingCommand0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return ((SharingCommand)this.L$0) == SharingCommand.START ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
        }));
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof StartedWhileSubscribed && this.a == ((StartedWhileSubscribed)object0).a && this.b == ((StartedWhileSubscribed)object0).b;
    }

    @Override
    @IgnoreJRERequirement
    public int hashCode() {
        return Long.hashCode(this.b) + Long.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        List list0 = f0.createListBuilder(2);
        long v = this.a;
        if(Long.compare(v, 0L) > 0) {
            list0.add("stopTimeout=" + v + "ms");
        }
        long v1 = this.b;
        if(v1 < 0x7FFFFFFFFFFFFFFFL) {
            list0.add("replayExpiration=" + v1 + "ms");
        }
        List list1 = f0.build(list0);
        return j0.q(new StringBuilder("SharingStarted.WhileSubscribed("), s0.joinToString$default(list1, null, null, null, 0, null, null, 0x3F, null), ')');
    }
}

