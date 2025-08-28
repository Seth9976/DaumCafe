package androidx.compose.ui.platform;

import O.r;
import U7.l;
import U7.p;
import U7.q;
import android.view.DragEvent;
import android.view.View.OnDragListener;
import android.view.View;
import androidx.collection.h;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.draganddrop.c;
import androidx.compose.ui.draganddrop.d;
import androidx.compose.ui.draganddrop.g;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class DragAndDropModifierOnDragListener implements View.OnDragListener, c {
    public final q b;
    public final DragAndDropNode c;
    public final h d;
    public final androidx.compose.ui.platform.DragAndDropModifierOnDragListener.modifier.1 e;

    public DragAndDropModifierOnDragListener(q q0) {
        super();
        this.b = q0;
        this.c = new DragAndDropNode(androidx.compose.ui.platform.DragAndDropModifierOnDragListener.rootDragAndDropNode.1.INSTANCE);
        this.d = new h(0, 1, null);
        this.e = new r0() {
            public final DragAndDropModifierOnDragListener c;

            {
                this.c = dragAndDropModifierOnDragListener0;
                super();
            }

            @Override  // androidx.compose.ui.node.r0
            public boolean all(l l0) {
                return super.all(l0);
            }

            @Override  // androidx.compose.ui.node.r0
            public boolean any(l l0) {
                return super.any(l0);
            }

            public DragAndDropNode create() {
                return DragAndDropModifierOnDragListener.access$getRootDragAndDropNode$p(this.c);
            }

            @Override  // androidx.compose.ui.node.r0
            public v create() {
                return this.create();
            }

            @Override  // androidx.compose.ui.node.r0
            public boolean equals(Object object0) {
                return object0 == this;
            }

            @Override  // androidx.compose.ui.node.r0
            public Object foldIn(Object object0, p p0) {
                return super.foldIn(object0, p0);
            }

            @Override  // androidx.compose.ui.node.r0
            public Object foldOut(Object object0, p p0) {
                return super.foldOut(object0, p0);
            }

            @Override  // androidx.compose.ui.node.r0
            public int hashCode() {
                return DragAndDropModifierOnDragListener.access$getRootDragAndDropNode$p(this.c).hashCode();
            }

            @Override  // androidx.compose.ui.node.r0
            public void inspectableProperties(N0 n00) {
                n00.setName("RootDragAndDropNode");
            }

            @Override  // androidx.compose.ui.node.r0
            public w then(w w0) {
                return super.then(w0);
            }

            public void update(DragAndDropNode dragAndDropNode0) {
            }

            @Override  // androidx.compose.ui.node.r0
            public void update(v v0) {
                this.update(((DragAndDropNode)v0));
            }
        };

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/b;", "it", "Landroidx/compose/ui/draganddrop/g;", "invoke", "(Landroidx/compose/ui/draganddrop/b;)Landroidx/compose/ui/draganddrop/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.platform.DragAndDropModifierOnDragListener.rootDragAndDropNode.1 extends Lambda implements l {
            public static final androidx.compose.ui.platform.DragAndDropModifierOnDragListener.rootDragAndDropNode.1 INSTANCE;

            static {
                androidx.compose.ui.platform.DragAndDropModifierOnDragListener.rootDragAndDropNode.1.INSTANCE = new androidx.compose.ui.platform.DragAndDropModifierOnDragListener.rootDragAndDropNode.1();
            }

            public androidx.compose.ui.platform.DragAndDropModifierOnDragListener.rootDragAndDropNode.1() {
                super(1);
            }

            public final g invoke(b b0) {
                return null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }
        }

    }

    public static final DragAndDropNode access$getRootDragAndDropNode$p(DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener0) {
        return dragAndDropModifierOnDragListener0.c;
    }

    @Override  // androidx.compose.ui.draganddrop.c
    public boolean drag-12SF9DM(androidx.compose.ui.draganddrop.h h0, long v, l l0) {
        r r0 = r.box-impl(v);
        return ((Boolean)this.b.invoke(h0, r0, l0)).booleanValue();
    }

    @Override  // androidx.compose.ui.draganddrop.c
    public w getModifier() {
        return this.e;
    }

    @Override  // androidx.compose.ui.draganddrop.c
    public boolean isInterestedNode(d d0) {
        return this.d.contains(d0);
    }

    @Override  // android.view.View$OnDragListener
    public boolean onDrag(View view0, DragEvent dragEvent0) {
        b b0 = new b(dragEvent0);
        int v = dragEvent0.getAction();
        DragAndDropNode dragAndDropNode0 = this.c;
        switch(v) {
            case 1: {
                boolean z = dragAndDropNode0.acceptDragAndDropTransfer(b0);
                for(Object object0: this.d) {
                    ((DragAndDropNode)(((d)object0))).onStarted(b0);
                }
                return z;
            }
            case 2: {
                dragAndDropNode0.onMoved(b0);
                return false;
            }
            case 3: {
                return dragAndDropNode0.onDrop(b0);
            }
            case 4: {
                dragAndDropNode0.onEnded(b0);
                return false;
            }
            case 5: {
                dragAndDropNode0.onEntered(b0);
                return false;
            }
            case 6: {
                dragAndDropNode0.onExited(b0);
                return false;
            }
            default: {
                return false;
            }
        }
    }

    @Override  // androidx.compose.ui.draganddrop.c
    public void registerNodeInterest(d d0) {
        this.d.add(d0);
    }
}

