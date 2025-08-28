package androidx.compose.material3;

import U7.a;
import U7.l;
import android.view.View;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/a0;", "Landroidx/compose/runtime/Y;", "invoke", "(Landroidx/compose/runtime/a0;)Landroidx/compose/runtime/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ExposedDropdownMenu_androidKt.SoftKeyboardListener.1.1 extends Lambda implements l {
    final a $onKeyboardVisibilityChange;
    final View $view;

    public ExposedDropdownMenu_androidKt.SoftKeyboardListener.1.1(View view0, a a0) {
        this.$view = view0;
        this.$onKeyboardVisibilityChange = a0;
        super(1);
    }

    public final Y invoke(a0 a00) {
        return new w0(new x0(this.$view, this.$onKeyboardVisibilityChange));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }
}

