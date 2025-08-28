package androidx.compose.ui.semantics;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0005\u001A\u0004\u0018\u00010\u00002\b\u0010\u0001\u001A\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/L;", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(Lkotlin/L;Lkotlin/L;)Lkotlin/L;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SemanticsProperties.IsDialog.1 extends Lambda implements p {
    public static final SemanticsProperties.IsDialog.1 INSTANCE;

    static {
        SemanticsProperties.IsDialog.1.INSTANCE = new SemanticsProperties.IsDialog.1();
    }

    public SemanticsProperties.IsDialog.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((L)object1));
    }

    public final L invoke(L l0, L l1) {
        throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
    }
}

