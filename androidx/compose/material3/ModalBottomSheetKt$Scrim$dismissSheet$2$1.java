package androidx.compose.material3;

import U7.a;
import U7.l;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ModalBottomSheetKt.Scrim.dismissSheet.2.1 extends Lambda implements l {
    final String $closeSheet;
    final a $onDismissRequest;

    public ModalBottomSheetKt.Scrim.dismissSheet.2.1(String s, a a0) {
        this.$closeSheet = s;
        this.$onDismissRequest = a0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        SemanticsPropertiesKt.setTraversalIndex(w0, 1.0f);
        SemanticsPropertiesKt.setContentDescription(w0, this.$closeSheet);
        SemanticsPropertiesKt.onClick$default(w0, null, new a() {
            final a $onDismissRequest;

            {
                this.$onDismissRequest = a0;
                super(0);
            }

            public final Boolean invoke() {
                this.$onDismissRequest.invoke();
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
    }
}

