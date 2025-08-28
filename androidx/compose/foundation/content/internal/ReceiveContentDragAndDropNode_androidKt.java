package androidx.compose.foundation.content.internal;

import U7.l;
import android.view.DragEvent;
import androidx.compose.foundation.content.f;
import androidx.compose.foundation.content.g;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.draganddrop.d;
import androidx.compose.ui.draganddrop.i;
import androidx.compose.ui.platform.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class ReceiveContentDragAndDropNode_androidKt {
    public static final d ReceiveContentDragAndDropNode(e e0, l l0) {
        h h0 = new h(e0, l0);
        return DragAndDropNodeKt.DragAndDropModifierNode(androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode.1.INSTANCE, h0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/b;", "it", "", "invoke", "(Landroidx/compose/ui/draganddrop/b;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode.1 extends Lambda implements l {
            public static final androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode.1 INSTANCE;

            static {
                androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode.1.INSTANCE = new androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode.1();
            }

            public androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode.1() {
                super(1);
            }

            public final Boolean invoke(b b0) {
                return true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }
        }

    }

    public static final g toTransferableContent(b b0) {
        DragEvent dragEvent0 = i.toAndroidDragEvent(b0);
        return new g(r.toClipEntry(dragEvent0.getClipData()), r.toClipMetadata(dragEvent0.getClipDescription()), f.Companion.getDragAndDrop-kB6V9T0(), null, 8, null);
    }
}

