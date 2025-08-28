package androidx.compose.foundation.text;

import U7.p;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u00012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Lkotlin/L;", "innerTextField", "invoke", "(LU7/p;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.BasicTextFieldKt.lambda-4.1 extends Lambda implements q {
    public static final ComposableSingletons.BasicTextFieldKt.lambda-4.1 INSTANCE;

    static {
        ComposableSingletons.BasicTextFieldKt.lambda-4.1.INSTANCE = new ComposableSingletons.BasicTextFieldKt.lambda-4.1();
    }

    public ComposableSingletons.BasicTextFieldKt.lambda-4.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((p)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(p p0, o o0, int v) {
        if((v & 6) == 0) {
            v |= (((s)o0).changedInstance(p0) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        boolean z = !z.A(p0, o0, v & 14);
    }
}

