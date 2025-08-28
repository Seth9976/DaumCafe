package androidx.compose.material3;

import U7.a;
import U7.p;
import android.view.View;
import androidx.compose.runtime.o;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class ExposedDropdownMenu_androidKt.SoftKeyboardListener.2 extends Lambda implements p {
    final int $$changed;
    final e $density;
    final a $onKeyboardVisibilityChange;
    final View $view;

    public ExposedDropdownMenu_androidKt.SoftKeyboardListener.2(View view0, e e0, a a0, int v) {
        this.$view = view0;
        this.$density = e0;
        this.$onKeyboardVisibilityChange = a0;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        ExposedDropdownMenu_androidKt.access$SoftKeyboardListener(this.$view, this.$density, this.$onKeyboardVisibilityChange, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

