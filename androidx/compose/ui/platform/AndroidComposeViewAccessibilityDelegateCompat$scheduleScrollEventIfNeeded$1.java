package androidx.compose.ui.platform;

import G0.u;
import U7.a;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.m;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeeded.1 extends Lambda implements a {
    final m1 $scrollObservationScope;

    public AndroidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeeded.1(m1 m10, AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0) {
        this.$scrollObservationScope = m10;
        AndroidComposeViewAccessibilityDelegateCompat.this = androidComposeViewAccessibilityDelegateCompat0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        m m0 = this.$scrollObservationScope.getHorizontalScrollAxisRange();
        m m1 = this.$scrollObservationScope.getVerticalScrollAxisRange();
        Float float0 = this.$scrollObservationScope.getOldXValue();
        Float float1 = this.$scrollObservationScope.getOldYValue();
        if((m0 == null || float0 == null ? 0.0f : ((Number)m0.getValue().invoke()).floatValue() - ((float)float0)) != 0.0f || (m1 == null || float1 == null ? 0.0f : ((Number)m1.getValue().invoke()).floatValue() - ((float)float1)) != 0.0f) {
            int v = AndroidComposeViewAccessibilityDelegateCompat.access$semanticsNodeIdToAccessibilityVirtualNodeId(AndroidComposeViewAccessibilityDelegateCompat.this, this.$scrollObservationScope.getSemanticsNodeId());
            o1 o10 = (o1)AndroidComposeViewAccessibilityDelegateCompat.access$getCurrentSemanticsNodes(AndroidComposeViewAccessibilityDelegateCompat.this).get(AndroidComposeViewAccessibilityDelegateCompat.access$getFocusedVirtualViewId$p(AndroidComposeViewAccessibilityDelegateCompat.this));
            if(o10 != null) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0 = AndroidComposeViewAccessibilityDelegateCompat.this;
                u u0 = AndroidComposeViewAccessibilityDelegateCompat.access$getCurrentlyFocusedANI$p(androidComposeViewAccessibilityDelegateCompat0);
                if(u0 != null) {
                    try {
                        u0.setBoundsInScreen(AndroidComposeViewAccessibilityDelegateCompat.access$boundsInScreen(androidComposeViewAccessibilityDelegateCompat0, o10));
                    }
                    catch(IllegalStateException unused_ex) {
                    }
                }
            }
            AndroidComposeViewAccessibilityDelegateCompat.this.getView().invalidate();
            o1 o11 = (o1)AndroidComposeViewAccessibilityDelegateCompat.access$getCurrentSemanticsNodes(AndroidComposeViewAccessibilityDelegateCompat.this).get(v);
            if(o11 != null) {
                SemanticsNode semanticsNode0 = o11.getSemanticsNode();
                if(semanticsNode0 != null) {
                    LayoutNode layoutNode0 = semanticsNode0.getLayoutNode$ui_release();
                    if(layoutNode0 != null) {
                        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat1 = AndroidComposeViewAccessibilityDelegateCompat.this;
                        if(m0 != null) {
                            AndroidComposeViewAccessibilityDelegateCompat.access$getPendingHorizontalScrollEvents$p(androidComposeViewAccessibilityDelegateCompat1).set(v, m0);
                        }
                        if(m1 != null) {
                            AndroidComposeViewAccessibilityDelegateCompat.access$getPendingVerticalScrollEvents$p(androidComposeViewAccessibilityDelegateCompat1).set(v, m1);
                        }
                        AndroidComposeViewAccessibilityDelegateCompat.access$notifySubtreeAccessibilityStateChangedIfNeeded(androidComposeViewAccessibilityDelegateCompat1, layoutNode0);
                    }
                }
            }
        }
        if(m0 != null) {
            Float float2 = (Float)m0.getValue().invoke();
            this.$scrollObservationScope.setOldXValue(float2);
        }
        if(m1 != null) {
            Float float3 = (Float)m1.getValue().invoke();
            this.$scrollObservationScope.setOldYValue(float3);
        }
    }
}

