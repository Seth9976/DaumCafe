package androidx.compose.ui.platform;

import U7.l;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/LayoutNode;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AndroidComposeViewAccessibilityDelegateCompat_androidKt.excludeLineAndPageGranularities.ancestor.1 extends Lambda implements l {
    public static final AndroidComposeViewAccessibilityDelegateCompat_androidKt.excludeLineAndPageGranularities.ancestor.1 INSTANCE;

    static {
        AndroidComposeViewAccessibilityDelegateCompat_androidKt.excludeLineAndPageGranularities.ancestor.1.INSTANCE = new AndroidComposeViewAccessibilityDelegateCompat_androidKt.excludeLineAndPageGranularities.ancestor.1();
    }

    public AndroidComposeViewAccessibilityDelegateCompat_androidKt.excludeLineAndPageGranularities.ancestor.1() {
        super(1);
    }

    public final Boolean invoke(LayoutNode layoutNode0) {
        boolean z = true;
        o o0 = layoutNode0.getCollapsedSemantics$ui_release();
        if(o0 == null || !o0.isMergingSemanticsOfDescendants() || !o0.contains(u.INSTANCE.getEditableText())) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((LayoutNode)object0));
    }
}

