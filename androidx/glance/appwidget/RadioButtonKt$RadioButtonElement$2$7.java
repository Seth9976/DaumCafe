package androidx.glance.appwidget;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/I;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/I;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class RadioButtonKt.RadioButtonElement.2.7 extends Lambda implements p {
    public static final RadioButtonKt.RadioButtonElement.2.7 INSTANCE;

    static {
        RadioButtonKt.RadioButtonElement.2.7.INSTANCE = new RadioButtonKt.RadioButtonElement.2.7();
    }

    public RadioButtonKt.RadioButtonElement.2.7() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((I)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(I i0, int v) {
        i0.setMaxLines(v);
    }
}

