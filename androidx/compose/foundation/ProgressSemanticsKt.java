package androidx.compose.foundation;

import U7.l;
import Z7.A;
import Z7.B;
import Z7.h;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.j;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class ProgressSemanticsKt {
    public static final w progressSemantics(w w0) {
        return q.semantics(w0, true, androidx.compose.foundation.ProgressSemanticsKt.progressSemantics.2.INSTANCE);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.ProgressSemanticsKt.progressSemantics.2 extends Lambda implements l {
            public static final androidx.compose.foundation.ProgressSemanticsKt.progressSemantics.2 INSTANCE;

            static {
                androidx.compose.foundation.ProgressSemanticsKt.progressSemantics.2.INSTANCE = new androidx.compose.foundation.ProgressSemanticsKt.progressSemantics.2();
            }

            public androidx.compose.foundation.ProgressSemanticsKt.progressSemantics.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setProgressBarRangeInfo(w0, j.Companion.getIndeterminate());
            }
        }

    }

    public static final w progressSemantics(w w0, float f, h h0, int v) {
        return q.semantics(w0, true, new l(f, h0, v) {
            final int $steps;
            final float $value;
            final h $valueRange;

            {
                this.$value = f;
                this.$valueRange = h0;
                this.$steps = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((androidx.compose.ui.semantics.w)object0));
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.w w0) {
                SemanticsPropertiesKt.setProgressBarRangeInfo(w0, new j(((Number)B.coerceIn(this.$value, this.$valueRange)).floatValue(), this.$valueRange, this.$steps));
            }
        });
    }

    public static w progressSemantics$default(w w0, float f, h h0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            h0 = A.rangeTo(0.0f, 1.0f);
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return ProgressSemanticsKt.progressSemantics(w0, f, h0, v);
    }
}

