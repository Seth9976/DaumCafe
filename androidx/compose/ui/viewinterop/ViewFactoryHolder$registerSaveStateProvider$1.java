package androidx.compose.ui.viewinterop;

import U7.a;
import android.util.SparseArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "T", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ViewFactoryHolder.registerSaveStateProvider.1 extends Lambda implements a {
    public ViewFactoryHolder.registerSaveStateProvider.1(ViewFactoryHolder viewFactoryHolder0) {
        ViewFactoryHolder.this = viewFactoryHolder0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = new SparseArray();
        ViewFactoryHolder.access$getTypedView$p(ViewFactoryHolder.this).saveHierarchyState(((SparseArray)object0));
        return object0;
    }
}

