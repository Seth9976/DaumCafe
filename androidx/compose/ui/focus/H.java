package androidx.compose.ui.focus;

import androidx.compose.runtime.collection.e;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;

public abstract class h {
    public static final D getFocusState(f f0) {
        v v0 = ((v)f0).getNode();
        e e0 = null;
        while(v0 != null) {
            if(v0 instanceof FocusTargetNode) {
                D d0 = ((FocusTargetNode)v0).getFocusState();
                switch(g.$EnumSwitchMapping$0[((Enum)d0).ordinal()]) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return d0;
                    }
                }
            }
            else if((v0.getKindSet$ui_release() & 0x400) != 0 && v0 instanceof m) {
                v v1 = ((m)v0).getDelegate$ui_release();
                int v2 = 0;
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        ++v2;
                        if(v2 == 1) {
                            v0 = v1;
                        }
                        else {
                            if(e0 == null) {
                                e0 = new e(new v[16], 0);
                            }
                            if(v0 != null) {
                                e0.add(v0);
                                v0 = null;
                            }
                            e0.add(v1);
                        }
                    }
                    v1 = v1.getChild$ui_release();
                }
                if(v2 != 1) {
                    goto label_26;
                }
                continue;
            }
        label_26:
            v0 = k.access$pop(e0);
        }
        if(!((v)f0).getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        e e1 = new e(new v[16], 0);
        v v3 = ((v)f0).getNode().getChild$ui_release();
        if(v3 == null) {
            k.access$addLayoutNodeChildren(e1, ((v)f0).getNode());
        }
        else {
            e1.add(v3);
        }
        while(e1.isNotEmpty()) {
            v v4 = (v)a.g(e1, 1);
            if((v4.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v4);
            }
            else {
                while(v4 != null) {
                    if((v4.getKindSet$ui_release() & 0x400) != 0) {
                        e e2 = null;
                        while(v4 != null) {
                            if(v4 instanceof FocusTargetNode) {
                                D d1 = ((FocusTargetNode)v4).getFocusState();
                                switch(g.$EnumSwitchMapping$0[((Enum)d1).ordinal()]) {
                                    case 1: 
                                    case 2: 
                                    case 3: {
                                        return d1;
                                    }
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x400) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e2.add(v4);
                                                v4 = null;
                                            }
                                            e2.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_69;
                                }
                                continue;
                            }
                        label_69:
                            v4 = k.access$pop(e2);
                        }
                        break;
                    }
                    v4 = v4.getChild$ui_release();
                }
            }
        }
        return FocusStateImpl.Inactive;
    }

    public static final void invalidateFocusEvent(f f0) {
        ((FocusOwnerImpl)((AndroidComposeView)k.requireOwner(f0)).getFocusOwner()).scheduleInvalidation(f0);
    }

    public static final void refreshFocusEventNodes(FocusTargetNode focusTargetNode0) {
        v v0 = focusTargetNode0.getNode();
        if(!focusTargetNode0.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        v v1 = focusTargetNode0.getNode();
        LayoutNode layoutNode0 = k.requireLayoutNode(focusTargetNode0);
    label_4:
        while(layoutNode0 != null) {
            if((a.e(layoutNode0) & 0x1400) != 0) {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x1400) != 0) {
                        if(v1 != v0 && (v1.getKindSet$ui_release() & 0x400) != 0) {
                            break label_4;
                        }
                        if((v1.getKindSet$ui_release() & 0x1000) != 0) {
                            v v2 = v1;
                            e e0 = null;
                            while(v2 != null) {
                                if(v2 instanceof f) {
                                    ((f)v2).onFocusEvent(h.getFocusState(((f)v2)));
                                }
                                else if((v2.getKindSet$ui_release() & 0x1000) != 0 && v2 instanceof m) {
                                    v v3 = ((m)v2).getDelegate$ui_release();
                                    int v4 = 0;
                                    while(v3 != null) {
                                        if((v3.getKindSet$ui_release() & 0x1000) != 0) {
                                            ++v4;
                                            if(v4 == 1) {
                                                v2 = v3;
                                            }
                                            else {
                                                if(e0 == null) {
                                                    e0 = new e(new v[16], 0);
                                                }
                                                if(v2 != null) {
                                                    e0.add(v2);
                                                    v2 = null;
                                                }
                                                e0.add(v3);
                                            }
                                        }
                                        v3 = v3.getChild$ui_release();
                                    }
                                    if(v4 != 1) {
                                        goto label_34;
                                    }
                                    continue;
                                }
                            label_34:
                                v2 = k.access$pop(e0);
                            }
                        }
                    }
                    v1 = v1.getParent$ui_release();
                }
            }
            layoutNode0 = layoutNode0.getParent$ui_release();
            if(layoutNode0 != null) {
                y0 y00 = layoutNode0.getNodes$ui_release();
                if(y00 != null) {
                    v1 = y00.getTail$ui_release();
                    continue;
                }
            }
            v1 = null;
        }
    }
}

