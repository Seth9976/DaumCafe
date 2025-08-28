package androidx.compose.runtime;

import U7.a;
import androidx.compose.runtime.changelist.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposerImpl.insertMovableContentGuarded.1.1.1.1 extends Lambda implements a {
    final androidx.compose.runtime.changelist.a $offsetChanges;
    final w1 $reader;
    final x0 $to;

    public ComposerImpl.insertMovableContentGuarded.1.1.1.1(s s0, androidx.compose.runtime.changelist.a a0, w1 w10, x0 x00) {
        s.this = s0;
        this.$offsetChanges = a0;
        this.$reader = w10;
        this.$to = x00;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        c c0 = s.access$getChangeListWriter$p(s.this);
        s s0 = s.this;
        w1 w10 = this.$reader;
        x0 x00 = this.$to;
        androidx.compose.runtime.changelist.a a0 = c0.getChangeList();
        try {
            c0.setChangeList(this.$offsetChanges);
            w1 w11 = s0.getReader$runtime_release();
            int[] arr_v = s.access$getNodeCountOverrides$p(s0);
            androidx.compose.runtime.collection.a a1 = s.access$getProviderUpdates$p(s0);
            s.access$setNodeCountOverrides$p(s0, null);
            s.access$setProviderUpdates$p(s0, null);
            try {
                s0.setReader$runtime_release(w10);
                c c1 = s.access$getChangeListWriter$p(s0);
                boolean z = c1.getImplicitRootStart();
                try {
                    c1.setImplicitRootStart(false);
                    s.access$invokeMovableContentLambda(s0, x00.getContent$runtime_release(), x00.getLocals$runtime_release(), x00.getParameter$runtime_release(), true);
                }
                catch(Throwable throwable2) {
                    c1.setImplicitRootStart(z);
                    throw throwable2;
                }
                c1.setImplicitRootStart(z);
            }
            catch(Throwable throwable1) {
                s0.setReader$runtime_release(w11);
                s.access$setNodeCountOverrides$p(s0, arr_v);
                s.access$setProviderUpdates$p(s0, a1);
                throw throwable1;
            }
            s0.setReader$runtime_release(w11);
            s.access$setNodeCountOverrides$p(s0, arr_v);
            s.access$setProviderUpdates$p(s0, a1);
        }
        catch(Throwable throwable0) {
            c0.setChangeList(a0);
            throw throwable0;
        }
        c0.setChangeList(a0);
    }
}

