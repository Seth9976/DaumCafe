package kotlinx.coroutines.debug.internal;

import U7.l;
import U7.p;
import kotlin.Metadata;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0003\u001A\u0006\u0012\u0002\b\u00030\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "R", "Lkotlinx/coroutines/debug/internal/i;", "owner", "invoke", "(Lkotlinx/coroutines/debug/internal/i;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class DebugProbesImpl.dumpCoroutinesInfoImpl.3 extends Lambda implements l {
    final p $create;

    public DebugProbesImpl.dumpCoroutinesInfoImpl.3(p p0) {
        this.$create = p0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }

    public final Object invoke(i i0) {
        if(!DebugProbesImpl.access$isFinished(DebugProbesImpl.INSTANCE, i0)) {
            m m0 = i0.info.getContext();
            return m0 == null ? null : this.$create.invoke(i0, m0);
        }
        return null;
    }
}

