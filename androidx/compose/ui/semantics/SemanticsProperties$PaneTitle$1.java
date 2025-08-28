package androidx.compose.ui.semantics;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class SemanticsProperties.PaneTitle.1 extends Lambda implements p {
    public static final SemanticsProperties.PaneTitle.1 INSTANCE;

    static {
        SemanticsProperties.PaneTitle.1.INSTANCE = new SemanticsProperties.PaneTitle.1();
    }

    public SemanticsProperties.PaneTitle.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((String)object0), ((String)object1));
    }

    public final String invoke(String s, String s1) {
        throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
    }
}

