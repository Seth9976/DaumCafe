package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.g;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class BoxScopeInstance implements C {
    public static final int $stable;
    public static final BoxScopeInstance INSTANCE;

    static {
        BoxScopeInstance.INSTANCE = new BoxScopeInstance();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.foundation.layout.C
    public w align(w w0, g g0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new BoxChildDataElement(g0, false, new l() {
            final g $alignment$inlined;

            {
                this.$alignment$inlined = g0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("align");
                n00.setValue(this.$alignment$inlined);
            }
        })) : w0.then(new BoxChildDataElement(g0, false, InspectableValueKt.getNoInspectorInfo()));
    }

    @Override  // androidx.compose.foundation.layout.C
    public w matchParentSize(w w0) {
        g g0 = g.Companion.getCenter();
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? w0.then(new BoxChildDataElement(g0, true, new androidx.compose.foundation.layout.BoxScopeInstance.matchParentSize..inlined.debugInspectorInfo.1())) : w0.then(new BoxChildDataElement(g0, true, InspectableValueKt.getNoInspectorInfo()));

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/N0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/platform/N0;)V", "androidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.compose.foundation.layout.BoxScopeInstance.matchParentSize..inlined.debugInspectorInfo.1 extends Lambda implements l {
            public androidx.compose.foundation.layout.BoxScopeInstance.matchParentSize..inlined.debugInspectorInfo.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("matchParentSize");
            }
        }

    }
}

