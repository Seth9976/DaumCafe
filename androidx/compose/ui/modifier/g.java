package androidx.compose.ui.modifier;

import W.a;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.v;

public interface g extends j, androidx.compose.ui.node.j {
    @Override  // androidx.compose.ui.modifier.j
    default Object getCurrent(c c0) {
        if(!((v)this).getNode().isAttached()) {
            a.throwIllegalArgumentException("ModifierLocal accessed from an unattached node");
        }
        if(!((v)this).getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v0 = ((v)this).getNode().getParent$ui_release();
        LayoutNode layoutNode0 = k.requireLayoutNode(this);
        while(layoutNode0 != null) {
            if((androidx.compose.ui.contentcapture.a.e(layoutNode0) & 0x20) != 0) {
                while(v0 != null) {
                    if((v0.getKindSet$ui_release() & 0x20) != 0) {
                        v v1 = v0;
                        e e0 = null;
                        while(v1 != null) {
                            if(v1 instanceof g) {
                                if(((g)v1).getProvidedValues().contains$ui_release(c0)) {
                                    return ((g)v1).getProvidedValues().get$ui_release(c0);
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x20) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x20) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e0 == null) {
                                                e0 = new e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e0.add(v1);
                                                v1 = null;
                                            }
                                            e0.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_33;
                                }
                                continue;
                            }
                        label_33:
                            v1 = k.access$pop(e0);
                        }
                    }
                    v0 = v0.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v0 = y00.getTail$ui_release();
                    continue;
                }
            }
            v0 = null;
        }
        return c0.getDefaultFactory$ui_release().invoke();
    }

    @Override  // androidx.compose.ui.node.j
    v getNode();

    default f getProvidedValues() {
        return b.INSTANCE;
    }

    default void provide(c c0, Object object0) {
        if(this.getProvidedValues() == b.INSTANCE) {
            a.throwIllegalArgumentException("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if(!this.getProvidedValues().contains$ui_release(c0)) {
            a.throwIllegalArgumentException(("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + c0 + " was not found."));
        }
        this.getProvidedValues().set$ui_release(c0, object0);
    }
}

