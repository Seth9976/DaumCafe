package androidx.glance.appwidget;

import U7.p;
import android.content.BroadcastReceiver.PendingResult;
import android.content.BroadcastReceiver;
import android.util.Log;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;

public abstract class CoroutineBroadcastReceiverKt {
    public static final void goAsync(BroadcastReceiver broadcastReceiver0, m m0, p p0) {
        V v0 = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(m0));
        l.launch$default(v0, null, null, new p(p0, v0, broadcastReceiver0.goAsync(), null) {
            final p $block;
            final V $coroutineScope;
            final BroadcastReceiver.PendingResult $pendingResult;
            private Object L$0;
            int label;

            {
                this.$block = p0;
                this.$coroutineScope = v0;
                this.$pendingResult = broadcastReceiver$PendingResult0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.appwidget.CoroutineBroadcastReceiverKt.goAsync.1(this.$block, this.$coroutineScope, this.$pendingResult, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.appwidget.CoroutineBroadcastReceiverKt.goAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        try {
                            this.label = 1;
                            if(this.$block.invoke(v0, this) == object1) {
                                return object1;
                            label_8:
                                r.throwOnFailure(object0);
                            }
                            goto label_18;
                        }
                        catch(CancellationException cancellationException0) {
                            throw cancellationException0;
                        }
                        catch(Throwable throwable0) {
                            goto label_13;
                        }
                    }
                    case 1: {
                        goto label_8;
                        try {
                            throw cancellationException0;
                        label_13:
                            Log.e("GlanceAppWidget", "BroadcastReceiver execution failed", throwable0);
                            goto label_18;
                        }
                        catch(Throwable throwable1) {
                            try {
                                W.cancel$default(this.$coroutineScope, null, 1, null);
                                throw throwable1;
                            label_18:
                                W.cancel$default(this.$coroutineScope, null, 1, null);
                                goto label_26;
                            }
                            catch(Throwable throwable2) {
                            }
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                try {
                    this.$pendingResult.finish();
                }
                catch(IllegalStateException illegalStateException0) {
                    Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", illegalStateException0);
                }
                throw throwable2;
                try {
                label_26:
                    this.$pendingResult.finish();
                }
                catch(IllegalStateException illegalStateException1) {
                    Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", illegalStateException1);
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }

    public static void goAsync$default(BroadcastReceiver broadcastReceiver0, m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getDefault();
        }
        CoroutineBroadcastReceiverKt.goAsync(broadcastReceiver0, m0, p0);
    }
}

