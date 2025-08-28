package androidx.compose.foundation.selection;

import U7.l;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class SelectableGroupKt {
    public static final w selectableGroup(w w0) {
        return q.semantics$default(w0, false, androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup.1.INSTANCE, 1, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup.1 extends Lambda implements l {
            public static final androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup.1 INSTANCE;

            static {
                androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup.1.INSTANCE = new androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup.1();
            }

            public androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.selectableGroup(w0);
            }
        }

    }
}

