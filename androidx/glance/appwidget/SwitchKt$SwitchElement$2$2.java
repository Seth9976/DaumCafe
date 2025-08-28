package androidx.glance.appwidget;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/K;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/K;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SwitchKt.SwitchElement.2.2 extends Lambda implements p {
    public static final SwitchKt.SwitchElement.2.2 INSTANCE;

    static {
        SwitchKt.SwitchElement.2.2.INSTANCE = new SwitchKt.SwitchElement.2.2();
    }

    public SwitchKt.SwitchElement.2.2() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((K)object0), ((String)object1));
        return L.INSTANCE;
    }

    public final void invoke(K k0, String s) {
        k0.setText(s);
    }
}

