package androidx.compose.ui.draganddrop;

import U7.l;
import W.a;
import androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.DragAndDropModifierOnDragListener;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class DragAndDropNode extends v implements d, k1 {
    public static final int $stable;
    public static final f Companion;
    public final l o;
    public final e p;
    public d q;
    public g r;

    static {
        DragAndDropNode.Companion = new f(null);
        DragAndDropNode.$stable = 8;
    }

    public DragAndDropNode(l l0) {
        super();
        this.o = l0;
        this.p = e.INSTANCE;
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public boolean acceptDragAndDropTransfer(b b0) {
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        DragAndDropNodeKt.access$traverseSelfAndDescendants(this, new l(this, ref$BooleanRef0) {
            final Ref.BooleanRef $handled;
            final b $startEvent;

            {
                this.$startEvent = b0;
                DragAndDropNode.this = dragAndDropNode0;
                this.$handled = ref$BooleanRef0;
                super(1);
            }

            public final TraversableNode.Companion.TraverseDescendantsAction invoke(DragAndDropNode dragAndDropNode0) {
                boolean z = false;
                if(!dragAndDropNode0.isAttached()) {
                    return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
                }
                if(dragAndDropNode0.r != null) {
                    a.throwIllegalStateException("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                dragAndDropNode0.r = (g)dragAndDropNode0.o.invoke(this.$startEvent);
                boolean z1 = dragAndDropNode0.r != null;
                if(z1) {
                    ((DragAndDropModifierOnDragListener)((AndroidComposeView)k.requireOwner(DragAndDropNode.this)).getDragAndDropManager()).registerNodeInterest(dragAndDropNode0);
                }
                Ref.BooleanRef ref$BooleanRef0 = this.$handled;
                if(ref$BooleanRef0.element || z1) {
                    z = true;
                }
                ref$BooleanRef0.element = z;
                return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DragAndDropNode)object0));
            }
        });
        return ref$BooleanRef0.element;
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void drag-12SF9DM(h h0, long v, l l0) {
        ((DragAndDropModifierOnDragListener)((AndroidComposeView)k.requireOwner(this)).getDragAndDropManager()).drag-12SF9DM(h0, v, l0);
    }

    @Override  // androidx.compose.ui.node.k1
    public Object getTraverseKey() {
        return this.p;
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void onChanged(b b0) {
        g g0 = this.r;
        if(g0 == null) {
            d d0 = this.q;
            if(d0 != null) {
                ((DragAndDropNode)d0).onChanged(b0);
            }
        }
        else {
            g0.onChanged(b0);
        }
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.r = null;
        this.q = null;
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public boolean onDrop(b b0) {
        d d0 = this.q;
        if(d0 == null) {
            return this.r == null ? false : this.r.onDrop(b0);
        }
        return ((DragAndDropNode)d0).onDrop(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void onEnded(b b0) {
        DragAndDropNodeKt.access$traverseSelfAndDescendants(this, new l() {
            final b $event;

            {
                this.$event = b0;
                super(1);
            }

            public final TraversableNode.Companion.TraverseDescendantsAction invoke(DragAndDropNode dragAndDropNode0) {
                if(!dragAndDropNode0.getNode().isAttached()) {
                    return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
                }
                g g0 = dragAndDropNode0.r;
                if(g0 != null) {
                    g0.onEnded(this.$event);
                }
                dragAndDropNode0.r = null;
                dragAndDropNode0.q = null;
                return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((DragAndDropNode)object0));
            }
        });
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void onEntered(b b0) {
        g g0 = this.r;
        if(g0 == null) {
            d d0 = this.q;
            if(d0 != null) {
                ((DragAndDropNode)d0).onEntered(b0);
            }
        }
        else {
            g0.onEntered(b0);
        }
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void onExited(b b0) {
        g g0 = this.r;
        if(g0 != null) {
            g0.onExited(b0);
        }
        d d0 = this.q;
        if(d0 != null) {
            ((DragAndDropNode)d0).onExited(b0);
        }
        this.q = null;
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void onMoved(b b0) {
        d d1;
        k1 k10;
        d d0 = this.q;
        if(d0 == null || !DragAndDropNodeKt.access$contains-Uv8p0NA(d0, i.getPositionInRoot(b0))) {
            if(this.getNode().isAttached()) {
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                l1.traverseDescendants(this, new l(this, b0) {
                    final b $event$inlined;
                    final Ref.ObjectRef $match;

                    {
                        this.$match = ref$ObjectRef0;
                        DragAndDropNode.this = dragAndDropNode0;
                        this.$event$inlined = b0;
                        super(1);
                    }

                    public final TraversableNode.Companion.TraverseDescendantsAction invoke(k1 k10) {
                        if(((DragAndDropModifierOnDragListener)((AndroidComposeView)k.requireOwner(DragAndDropNode.this)).getDragAndDropManager()).isInterestedNode(((DragAndDropNode)k10)) && DragAndDropNodeKt.access$contains-Uv8p0NA(((DragAndDropNode)k10), i.getPositionInRoot(this.$event$inlined))) {
                            this.$match.element = k10;
                            return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
                        }
                        return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((k1)object0));
                    }
                });
                k10 = (k1)ref$ObjectRef0.element;
            }
            else {
                k10 = null;
            }
            d1 = (d)k10;
        }
        else {
            d1 = d0;
        }
        if(d1 != null && d0 == null) {
            DragAndDropNodeKt.access$dispatchEntered(d1, b0);
            g g0 = this.r;
            if(g0 != null) {
                g0.onExited(b0);
            }
        }
        else if(d1 == null && d0 != null) {
            g g1 = this.r;
            if(g1 != null) {
                DragAndDropNodeKt.access$dispatchEntered(g1, b0);
            }
            ((DragAndDropNode)d0).onExited(b0);
        }
        else if(!A.areEqual(d1, d0)) {
            if(d1 != null) {
                DragAndDropNodeKt.access$dispatchEntered(d1, b0);
            }
            if(d0 != null) {
                ((DragAndDropNode)d0).onExited(b0);
            }
        }
        else if(d1 == null) {
            g g2 = this.r;
            if(g2 != null) {
                g2.onMoved(b0);
            }
        }
        else {
            ((DragAndDropNode)d1).onMoved(b0);
        }
        this.q = d1;
    }

    @Override  // androidx.compose.ui.draganddrop.d
    public void onStarted(b b0) {
        g g0 = this.r;
        if(g0 == null) {
            d d0 = this.q;
            if(d0 != null) {
                ((DragAndDropNode)d0).onStarted(b0);
            }
        }
        else {
            g0.onStarted(b0);
        }
    }
}

