package androidx.fragment.app;

import U7.l;
import android.view.View;
import androidx.core.view.G0;
import java.util.Collection;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001A\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\'\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\"\u0010\u0002\u001A\u001E\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u00060\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"<anonymous>", "", "entry", "", "", "kotlin.jvm.PlatformType", "Landroid/view/View;", "invoke", "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DefaultSpecialEffectsController.retainMatchingViews.1 extends Lambda implements l {
    final Collection $names;

    public DefaultSpecialEffectsController.retainMatchingViews.1(Collection collection0) {
        this.$names = collection0;
        super(1);
    }

    public final Boolean invoke(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "entry");
        String s = G0.getTransitionName(((View)map$Entry0.getValue()));
        return Boolean.valueOf(s0.contains(this.$names, s));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Map.Entry)object0));
    }
}

