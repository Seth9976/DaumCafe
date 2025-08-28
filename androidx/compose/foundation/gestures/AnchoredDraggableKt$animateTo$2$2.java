package androidx.compose.foundation.gestures;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.FloatRef;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "value", "velocity", "Lkotlin/L;", "invoke", "(FF)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnchoredDraggableKt.animateTo.2.2 extends Lambda implements p {
    final Ref.FloatRef $prev;
    final a $this_with;

    public AnchoredDraggableKt.animateTo.2.2(a a0, Ref.FloatRef ref$FloatRef0) {
        this.$this_with = a0;
        this.$prev = ref$FloatRef0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
        return L.INSTANCE;
    }

    public final void invoke(float f, float f1) {
        ((b)this.$this_with).dragTo(f, f1);
        this.$prev.element = f;
    }
}

