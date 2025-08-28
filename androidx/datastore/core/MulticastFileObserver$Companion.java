package androidx.datastore.core;

import U7.l;
import U7.p;
import java.io.File;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l0;

public final class MulticastFileObserver.Companion {
    public MulticastFileObserver.Companion(s s0) {
        super();
    }

    public static final l0 access$observe(MulticastFileObserver.Companion multicastFileObserver$Companion0, File file0, l l0) {
        multicastFileObserver$Companion0.getClass();
        String s = file0.getCanonicalFile().getPath();
        Object object0 = B.c;
        __monitor_enter(object0);
        try {
            Map map0 = B.Companion.getFileObservers$datastore_core_release();
            A.checkNotNullExpressionValue(s, "key");
            Object object1 = map0.get(s);
            if(object1 == null) {
                object1 = new B(s, null);
                map0.put(s, object1);
            }
            ((B)object1).b.add(l0);
            if(((B)object1).b.size() == 1) {
                ((B)object1).startWatching();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return new androidx.datastore.core.A(0, s, l0);
    }

    public final Map getFileObservers$datastore_core_release() {
        return B.d;
    }

    public static void getFileObservers$datastore_core_release$annotations() {
    }

    public final h observe(File file0) {
        A.checkNotNullParameter(file0, "file");
        return j.channelFlow(new p(null) {
            final File $file;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$file = file0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.core.MulticastFileObserver.Companion.observe.1(this.$file, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((androidx.datastore.core.MulticastFileObserver.Companion.observe.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y1;
                l0 l00;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        androidx.datastore.core.MulticastFileObserver.Companion.observe.1.flowObserver.1 multicastFileObserver$Companion$observe$1$flowObserver$10 = new l(y0) {
                            final y $$this$channelFlow;
                            final File $file;

                            {
                                this.$file = file0;
                                this.$$this$channelFlow = y0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((String)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(String s) {
                                if(A.areEqual(s, this.$file.getName())) {
                                    t.trySendBlocking(this.$$this$channelFlow, L.INSTANCE);
                                }
                            }
                        };
                        File file0 = this.$file.getParentFile();
                        A.checkNotNull(file0);
                        l00 = MulticastFileObserver.Companion.access$observe(B.Companion, file0, multicastFileObserver$Companion$observe$1$flowObserver$10);
                        this.L$0 = y0;
                        this.L$1 = l00;
                        this.label = 1;
                        if(y0.send(L.INSTANCE, this) == object1) {
                            return object1;
                        }
                        y1 = y0;
                        break;
                    }
                    case 1: {
                        l00 = (l0)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                androidx.datastore.core.MulticastFileObserver.Companion.observe.1.1 multicastFileObserver$Companion$observe$1$10 = new U7.a() {
                    final l0 $disposeListener;

                    {
                        this.$disposeListener = l00;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$disposeListener.dispose();
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                return ProduceKt.awaitClose(y1, multicastFileObserver$Companion$observe$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    public final void removeAllObservers$datastore_core_release() {
        Object object0 = B.c;
        __monitor_enter(object0);
        try {
            for(Object object1: B.Companion.getFileObservers$datastore_core_release().values()) {
                ((B)object1).stopWatching();
            }
            B.Companion.getFileObservers$datastore_core_release().clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

