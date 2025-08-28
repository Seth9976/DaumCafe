package androidx.compose.runtime;

import U7.l;
import androidx.collection.o0;
import androidx.compose.runtime.collection.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.r;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "frameTime", "Lkotlinx/coroutines/r;", "Lkotlin/L;", "invoke", "(J)Lkotlinx/coroutines/r;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class Recomposer.runFrameLoop.2 extends Lambda implements l {
    final X0 $frameSignal;
    final List $toApply;
    final List $toRecompose;

    public Recomposer.runFrameLoop.2(Recomposer recomposer0, List list0, List list1, X0 x00) {
        Recomposer.this = recomposer0;
        this.$toRecompose = list0;
        this.$toApply = list1;
        this.$frameSignal = x00;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).longValue());
    }

    public final r invoke(long v) {
        r r0;
        Object object3;
        o0 o00;
        int v2;
        Object object2;
        if(Recomposer.access$getHasBroadcastFrameClockAwaiters(Recomposer.this)) {
            e2 e20 = e2.INSTANCE;
            Object object0 = e20.beginSection("Recomposer:animation");
            try {
                Recomposer.access$getBroadcastFrameClock$p(Recomposer.this).sendFrame(v);
                androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
            }
            catch(Throwable throwable0) {
                e2.INSTANCE.endSection(object0);
                throw throwable0;
            }
            e20.endSection(object0);
        }
        Recomposer recomposer0 = Recomposer.this;
        List list0 = this.$toRecompose;
        List list1 = this.$toApply;
        X0 x00 = this.$frameSignal;
        Object object1 = e2.INSTANCE.beginSection("Recomposer:recompose");
        try {
            Recomposer.access$recordComposerModifications(recomposer0);
            object2 = Recomposer.access$getStateLock$p(recomposer0);
            __monitor_enter(object2);
        }
        catch(Throwable throwable1) {
            e2.INSTANCE.endSection(object1);
            throw throwable1;
        }
        try {
            List list2 = Recomposer.access$getCompositionsAwaitingApply$p(recomposer0);
            int v1 = list2.size();
            v2 = 0;
            for(int v3 = 0; v3 < v1; ++v3) {
                list1.add(((N)list2.get(v3)));
            }
            Recomposer.access$getCompositionsAwaitingApply$p(recomposer0).clear();
            e e0 = Recomposer.access$getCompositionInvalidations$p(recomposer0);
            int v4 = e0.getSize();
            if(v4 > 0) {
                Object[] arr_object = e0.getContent();
                int v5 = 0;
                while(true) {
                    list0.add(((N)arr_object[v5]));
                    ++v5;
                    if(v5 >= v4) {
                        break;
                    }
                }
            }
            Recomposer.access$getCompositionInvalidations$p(recomposer0).clear();
            x00.takeFrameRequestLocked();
            goto label_41;
        }
        catch(Throwable throwable2) {
        }
        try {
            __monitor_exit(object2);
            throw throwable2;
        label_41:
            __monitor_exit(object2);
            o00 = new o0(0, 1, null);
        }
        catch(Throwable throwable1) {
            e2.INSTANCE.endSection(object1);
            throw throwable1;
        }
        try {
            int v6 = list0.size();
            int v7 = 0;
            while(true) {
                if(v7 >= v6) {
                    goto label_54;
                }
                N n0 = Recomposer.access$performRecompose(recomposer0, ((N)list0.get(v7)), o00);
                if(n0 != null) {
                    list1.add(n0);
                }
                ++v7;
            }
        }
        catch(Throwable throwable3) {
            try {
                list0.clear();
                throw throwable3;
            label_54:
                list0.clear();
                if(!list1.isEmpty()) {
                    Recomposer.access$setChangeCount$p(recomposer0, recomposer0.getChangeCount() + 1L);
                }
            }
            catch(Throwable throwable1) {
                e2.INSTANCE.endSection(object1);
                throw throwable1;
            }
        }
        try {
            int v8 = list1.size();
            while(true) {
                if(v2 >= v8) {
                    goto label_65;
                }
                ((z)(((N)list1.get(v2)))).applyChanges();
                ++v2;
            }
        }
        catch(Throwable throwable4) {
            try {
                list1.clear();
                throw throwable4;
            label_65:
                list1.clear();
                object3 = Recomposer.access$getStateLock$p(recomposer0);
                __monitor_enter(object3);
            }
            catch(Throwable throwable1) {
                e2.INSTANCE.endSection(object1);
                throw throwable1;
            }
        }
        try {
            r0 = Recomposer.access$deriveStateLocked(recomposer0);
            goto label_73;
        }
        catch(Throwable throwable5) {
            try {
                __monitor_exit(object3);
                throw throwable5;
            label_73:
                __monitor_exit(object3);
                goto label_78;
            }
            catch(Throwable throwable1) {
            }
        }
        e2.INSTANCE.endSection(object1);
        throw throwable1;
    label_78:
        e2.INSTANCE.endSection(object1);
        return r0;
    }
}

