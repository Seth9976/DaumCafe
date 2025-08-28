package androidx.glance.appwidget;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/E;", "Landroidx/glance/appwidget/p;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/E;Landroidx/glance/appwidget/p;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CheckBoxKt.CheckBoxElement.2.5 extends Lambda implements p {
    public static final CheckBoxKt.CheckBoxElement.2.5 INSTANCE;

    static {
        CheckBoxKt.CheckBoxElement.2.5.INSTANCE = new CheckBoxKt.CheckBoxElement.2.5();
    }

    public CheckBoxKt.CheckBoxElement.2.5() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((E)object0), ((androidx.glance.appwidget.p)object1));
        return L.INSTANCE;
    }

    public final void invoke(E e0, androidx.glance.appwidget.p p0) {
        e0.setColors(p0);
    }
}

