package androidx.compose.material3;

import G.f0;
import U7.p;
import U7.q;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.k0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "it", "invoke", "(LU7/p;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.TimePickerTextField.1.1.2 extends Lambda implements q {
    final o $interactionSource;
    final TextFieldColors $textFieldColors;
    final Y $value;

    public TimePickerKt.TimePickerTextField.1.1.2(Y y0, o o0, TextFieldColors textFieldColors0) {
        this.$value = y0;
        this.$interactionSource = o0;
        this.$textFieldColors = textFieldColors0;
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((p)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(p p0, androidx.compose.runtime.o o0, int v) {
        int v1 = (v & 6) == 0 ? v | (((s)o0).changedInstance(p0) ? 4 : 2) : v;
        if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        String s = this.$value.getText();
        O0 o00 = PaddingKt.PaddingValues-0680j_4(0.0f);
        a a0 = b.rememberComposableLambda(-833003881, true, new p(this.$textFieldColors) {
            final o $interactionSource;
            final TextFieldColors $textFieldColors;

            {
                this.$interactionSource = o0;
                this.$textFieldColors = textFieldColors0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.compose.runtime.o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                w1 w10 = f2.getValue(f0.INSTANCE.getTimeFieldContainerShape(), o0, 6);
                OutlinedTextFieldDefaults.INSTANCE.Container-4EFweAY(true, false, this.$interactionSource, null, this.$textFieldColors, w10, 0.0f, 0.0f, o0, 0x60001B6, 200);
            }
        }, o0, 54);
        OutlinedTextFieldDefaults.INSTANCE.DecorationBox(s, p0, true, true, k0.Companion.getNone(), this.$interactionSource, false, null, null, null, null, null, null, null, this.$textFieldColors, o00, a0, o0, v1 << 3 & 0x70 | 0x36D80, 0xDB0000, 0x3FC0);
    }
}

