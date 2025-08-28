package androidx.compose.material3;

import D.b;
import F.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.vector.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/X0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/X0;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.YearPickerMenuButton.1 extends Lambda implements q {
    final p $content;
    final boolean $expanded;

    public DatePickerKt.YearPickerMenuButton.1(p p0, boolean z) {
        this.$content = p0;
        this.$expanded = z;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(X0 x00, o o0, int v) {
        String s;
        if((v & 17) == 16 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        this.$content.invoke(o0, 0);
        t t0 = w.Companion;
        i1.Spacer(SizeKt.size-3ABfNKs(t0, androidx.compose.material3.o.INSTANCE.getIconSpacing-D9Ej5fM()), o0, 6);
        f f0 = a.getArrowDropDown(b.INSTANCE);
        if(this.$expanded) {
            ((s)o0).startReplaceGroup(0xAEEF6F0B);
            s = P.getString-2EP1pXo(G1.m3c_date_picker_switch_to_day_selection, ((s)o0), 0);
        }
        else {
            ((s)o0).startReplaceGroup(0xAEF0DF4A);
            s = P.getString-2EP1pXo(G1.m3c_date_picker_switch_to_year_selection, ((s)o0), 0);
        }
        ((s)o0).endReplaceGroup();
        IconKt.Icon-ww6aTOc(f0, s, n.rotate(t0, (this.$expanded ? 180.0f : 0.0f)), 0L, o0, 0, 8);
    }
}

