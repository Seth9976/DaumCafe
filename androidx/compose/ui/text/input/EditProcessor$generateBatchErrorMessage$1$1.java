package androidx.compose.ui.text.input;

import U7.l;
import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/i;", "it", "", "invoke", "(Landroidx/compose/ui/text/input/i;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class EditProcessor.generateBatchErrorMessage.1.1 extends Lambda implements l {
    final i $failedCommand;

    public EditProcessor.generateBatchErrorMessage.1.1(i i0, k k0) {
        this.$failedCommand = i0;
        k.this = k0;
        super(1);
    }

    public final CharSequence invoke(i i0) {
        StringBuilder stringBuilder0 = j0.s((this.$failedCommand == i0 ? " > " : "   "));
        stringBuilder0.append(k.access$toStringForLog(k.this, i0));
        return stringBuilder0.toString();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }
}

