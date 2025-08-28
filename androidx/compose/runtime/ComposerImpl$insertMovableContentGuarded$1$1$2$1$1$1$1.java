package androidx.compose.runtime;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposerImpl.insertMovableContentGuarded.1.1.2.1.1.1.1 extends Lambda implements a {
    final x0 $to;

    public ComposerImpl.insertMovableContentGuarded.1.1.2.1.1.1.1(s s0, x0 x00) {
        s.this = s0;
        this.$to = x00;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        s.access$invokeMovableContentLambda(s.this, this.$to.getContent$runtime_release(), this.$to.getLocals$runtime_release(), this.$to.getParameter$runtime_release(), true);
    }
}

