package androidx.glance.appwidget.lazy;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/appwidget/lazy/f;", "Landroidx/glance/layout/f;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/appwidget/lazy/f;Landroidx/glance/layout/f;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class LazyVerticalGridKt.LazyVerticalGridItem.2.2 extends Lambda implements p {
    public static final LazyVerticalGridKt.LazyVerticalGridItem.2.2 INSTANCE;

    static {
        LazyVerticalGridKt.LazyVerticalGridItem.2.2.INSTANCE = new LazyVerticalGridKt.LazyVerticalGridItem.2.2();
    }

    public LazyVerticalGridKt.LazyVerticalGridItem.2.2() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((f)object0), ((androidx.glance.layout.f)object1));
        return L.INSTANCE;
    }

    public final void invoke(f f0, androidx.glance.layout.f f1) {
        f0.setAlignment(f1);
    }
}

