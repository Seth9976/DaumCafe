package androidx.compose.foundation.text.input.internal;

import U7.l;
import androidx.compose.runtime.collection.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/F;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/text/input/internal/F;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class StatelessInputConnection.endBatchEditInternal.1 extends Lambda implements l {
    public StatelessInputConnection.endBatchEditInternal.1(StatelessInputConnection statelessInputConnection0) {
        StatelessInputConnection.this = statelessInputConnection0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((F)object0));
        return L.INSTANCE;
    }

    public final void invoke(F f0) {
        e e0 = StatelessInputConnection.access$getEditCommands$p(StatelessInputConnection.this);
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                ((l)arr_object[v1]).invoke(f0);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }
}

