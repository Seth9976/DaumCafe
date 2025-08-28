package androidx.compose.ui.platform;

import G0.u;
import U7.l;
import android.view.View;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.s;
import androidx.core.view.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class AndroidComposeView.addAndroidView.1 extends b {
    public final AndroidComposeView d;
    public final LayoutNode e;
    public final AndroidComposeView f;

    public AndroidComposeView.addAndroidView.1(AndroidComposeView androidComposeView0, LayoutNode layoutNode0, AndroidComposeView androidComposeView1) {
        this.d = androidComposeView0;
        this.e = layoutNode0;
        this.f = androidComposeView1;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        AndroidComposeView androidComposeView0 = this.d;
        if(AndroidComposeView.access$getComposeAccessibilityDelegate$p(androidComposeView0).isEnabled$ui_release()) {
            u0.setVisibleToUser(false);
        }
        LayoutNode layoutNode0 = this.e;
        LayoutNode layoutNode1 = s.findClosestParentNode(layoutNode0, androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1.onInitializeAccessibilityNodeInfo.parentId.1.INSTANCE);
        Integer integer0 = layoutNode1 == null ? null : layoutNode1.getSemanticsId();
        if(integer0 == null || ((int)integer0) == androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode().getId()) {
            integer0 = -1;
        }
        AndroidComposeView androidComposeView1 = this.f;
        u0.setParent(androidComposeView1, ((int)integer0));
        int v = layoutNode0.getSemanticsId();
        int v1 = AndroidComposeView.access$getComposeAccessibilityDelegate$p(androidComposeView0).getIdToBeforeMap$ui_release().getOrDefault(v, -1);
        if(v1 != -1) {
            View view1 = p1.semanticsIdToView(androidComposeView0.getAndroidViewsHandler$ui_release(), v1);
            if(view1 == null) {
                u0.setTraversalBefore(androidComposeView1, v1);
            }
            else {
                u0.setTraversalBefore(view1);
            }
            AndroidComposeView.access$addExtraDataToAccessibilityNodeInfoHelper(androidComposeView0, v, u0.unwrap(), AndroidComposeView.access$getComposeAccessibilityDelegate$p(androidComposeView0).getExtraDataTestTraversalBeforeVal$ui_release());
        }
        int v2 = AndroidComposeView.access$getComposeAccessibilityDelegate$p(androidComposeView0).getIdToAfterMap$ui_release().getOrDefault(v, -1);
        if(v2 != -1) {
            View view2 = p1.semanticsIdToView(androidComposeView0.getAndroidViewsHandler$ui_release(), v2);
            if(view2 == null) {
                u0.setTraversalAfter(androidComposeView1, v2);
            }
            else {
                u0.setTraversalAfter(view2);
            }
            AndroidComposeView.access$addExtraDataToAccessibilityNodeInfoHelper(androidComposeView0, v, u0.unwrap(), AndroidComposeView.access$getComposeAccessibilityDelegate$p(androidComposeView0).getExtraDataTestTraversalAfterVal$ui_release());
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/ui/node/LayoutNode;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1.onInitializeAccessibilityNodeInfo.parentId.1 extends Lambda implements l {
            public static final androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1.onInitializeAccessibilityNodeInfo.parentId.1 INSTANCE;

            static {
                androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1.onInitializeAccessibilityNodeInfo.parentId.1.INSTANCE = new androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1.onInitializeAccessibilityNodeInfo.parentId.1();
            }

            public androidx.compose.ui.platform.AndroidComposeView.addAndroidView.1.onInitializeAccessibilityNodeInfo.parentId.1() {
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

    }
}

