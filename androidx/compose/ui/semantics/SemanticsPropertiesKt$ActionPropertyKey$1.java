package androidx.compose.ui.semantics;

import U7.p;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\b\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\u000E\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u000E\u0010\u0004\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/h;", "", "T", "Landroidx/compose/ui/semantics/a;", "parentValue", "childValue", "invoke", "(Landroidx/compose/ui/semantics/a;Landroidx/compose/ui/semantics/a;)Landroidx/compose/ui/semantics/a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class SemanticsPropertiesKt.ActionPropertyKey.1 extends Lambda implements p {
    public static final SemanticsPropertiesKt.ActionPropertyKey.1 INSTANCE;

    static {
        SemanticsPropertiesKt.ActionPropertyKey.1.INSTANCE = new SemanticsPropertiesKt.ActionPropertyKey.1();
    }

    public SemanticsPropertiesKt.ActionPropertyKey.1() {
        super(2);
    }

    public final a invoke(a a0, a a1) {
        String s;
        if(a0 == null) {
            s = a1.getLabel();
        }
        else {
            s = a0.getLabel();
            if(s == null) {
                s = a1.getLabel();
            }
        }
        if(a0 != null) {
            h h0 = a0.getAction();
            return h0 == null ? new a(s, a1.getAction()) : new a(s, h0);
        }
        return new a(s, a1.getAction());
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((a)object0), ((a)object1));
    }
}

