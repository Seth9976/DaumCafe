package androidx.compose.material3;

import U7.a;
import U7.l;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ExposedDropdownMenu_androidKt.expandable.2 extends Lambda implements l {
    final String $anchorType;
    final String $collapsedDescription;
    final boolean $expanded;
    final String $expandedDescription;
    final r1 $keyboardController;
    final a $onExpandedChange;
    final String $toggleDescription;

    public ExposedDropdownMenu_androidKt.expandable.2(String s, boolean z, String s1, String s2, String s3, a a0, r1 r10) {
        this.$anchorType = s;
        this.$expanded = z;
        this.$expandedDescription = s1;
        this.$collapsedDescription = s2;
        this.$toggleDescription = s3;
        this.$onExpandedChange = a0;
        this.$keyboardController = r10;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        String s = Y0.Companion.getSecondaryEditable-Mg6Rgbw();
        if(Y0.equals-impl0(this.$anchorType, s)) {
            SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getButton-o7Vup1c());
            SemanticsPropertiesKt.setStateDescription(w0, (this.$expanded ? this.$expandedDescription : this.$collapsedDescription));
            SemanticsPropertiesKt.setContentDescription(w0, this.$toggleDescription);
        }
        else {
            SemanticsPropertiesKt.setRole-kuIjeqM(w0, androidx.compose.ui.semantics.l.Companion.getDropdownList-o7Vup1c());
        }
        SemanticsPropertiesKt.onClick$default(w0, null, new a(this.$anchorType, this.$keyboardController) {
            final String $anchorType;
            final r1 $keyboardController;
            final a $onExpandedChange;

            {
                this.$onExpandedChange = a0;
                this.$anchorType = s;
                this.$keyboardController = r10;
                super(0);
            }

            public final Boolean invoke() {
                this.$onExpandedChange.invoke();
                String s = Y0.Companion.getPrimaryEditable-Mg6Rgbw();
                if(Y0.equals-impl0(this.$anchorType, s)) {
                    r1 r10 = this.$keyboardController;
                    if(r10 != null) {
                        ((A0)r10).show();
                    }
                }
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
    }
}

