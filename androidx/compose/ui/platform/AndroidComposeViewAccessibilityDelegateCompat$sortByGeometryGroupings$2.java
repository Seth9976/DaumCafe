package androidx.compose.ui.platform;

import U7.a;
import U7.p;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u00012\u000E\u0010\u0002\u001A\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000E\u0010\u0005\u001A\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "a", "Landroidx/compose/ui/semantics/SemanticsNode;", "kotlin.jvm.PlatformType", "b", "invoke", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2 extends Lambda implements p {
    public static final AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2 INSTANCE;

    static {
        AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.INSTANCE = new AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2();
    }

    public AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2() {
        super(2);
    }

    public final Integer invoke(SemanticsNode semanticsNode0, SemanticsNode semanticsNode1) {
        return Float.compare(((Number)semanticsNode0.getUnmergedConfig$ui_release().getOrElse(u.INSTANCE.getTraversalIndex(), androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.1.INSTANCE)).floatValue(), ((Number)semanticsNode1.getUnmergedConfig$ui_release().getOrElse(u.INSTANCE.getTraversalIndex(), androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.2.INSTANCE)).floatValue());

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.1 extends Lambda implements a {
            public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.1 INSTANCE;

            static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.1.INSTANCE = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.1();
            }

            public androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.1() {
                super(0);
            }

            public final Float invoke() {
                return 0.0f;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.2 extends Lambda implements a {
            public static final androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.2 INSTANCE;

            static {
                androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.2.INSTANCE = new androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.2();
            }

            public androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.2() {
                super(0);
            }

            public final Float invoke() {
                return 0.0f;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((SemanticsNode)object0), ((SemanticsNode)object1));
    }
}

