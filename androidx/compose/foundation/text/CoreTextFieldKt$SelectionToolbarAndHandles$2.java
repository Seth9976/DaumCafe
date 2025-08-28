package androidx.compose.foundation.text;

import U7.p;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class CoreTextFieldKt.SelectionToolbarAndHandles.2 extends Lambda implements p {
    final int $$changed;
    final TextFieldSelectionManager $manager;
    final boolean $show;

    public CoreTextFieldKt.SelectionToolbarAndHandles.2(TextFieldSelectionManager textFieldSelectionManager0, boolean z, int v) {
        this.$manager = textFieldSelectionManager0;
        this.$show = z;
        this.$$changed = v;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        CoreTextFieldKt.access$SelectionToolbarAndHandles(this.$manager, this.$show, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
    }
}

