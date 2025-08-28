package androidx.compose.ui.platform;

import U7.l;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/LayoutNode;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.semanticsNode.1 extends Lambda implements l {
    public static final AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.semanticsNode.1 INSTANCE;

    static {
        AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.semanticsNode.1.INSTANCE = new AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.semanticsNode.1();
    }

    public AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.semanticsNode.1() {
        super(1);
    }

    public final Boolean invoke(LayoutNode layoutNode0) {
        return Boolean.valueOf(layoutNode0.getNodes$ui_release().has-H91voCI$ui_release(8));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((LayoutNode)object0));
    }
}

