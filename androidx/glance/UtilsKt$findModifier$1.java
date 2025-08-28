package androidx.glance;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class UtilsKt.findModifier.1 extends Lambda implements p {
    public static final UtilsKt.findModifier.1 INSTANCE;

    static {
        A.needClassReification();
        UtilsKt.findModifier.1.INSTANCE = new UtilsKt.findModifier.1();
    }

    public UtilsKt.findModifier.1() {
        super(2);
    }

    public final Object invoke(Object object0, x x0) {
        A.reifiedOperationMarker(3, "T");
        return x0 != null ? x0 : object0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(object0, ((x)object1));
    }
}

