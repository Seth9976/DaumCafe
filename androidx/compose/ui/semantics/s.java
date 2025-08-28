package androidx.compose.ui.semantics;

import androidx.compose.runtime.collection.e;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public abstract class s {
    public static final SemanticsNode SemanticsNode(LayoutNode layoutNode0, boolean z) {
        y0 y00 = layoutNode0.getNodes$ui_release();
        Object object0 = null;
        if((y0.access$getAggregateChildKindSet(y00) & 8) != 0) {
            v v0 = y00.getHead$ui_release();
        alab1:
            while(v0 != null) {
                if((v0.getKindSet$ui_release() & 8) != 0) {
                    v v1 = v0;
                    e e0 = null;
                    while(v1 != null) {
                        if(v1 instanceof f1) {
                            object0 = v1;
                            break alab1;
                        }
                        if((v1.getKindSet$ui_release() & 8) != 0 && v1 instanceof m) {
                            v v2 = ((m)v1).getDelegate$ui_release();
                            int v3 = 0;
                            while(v2 != null) {
                                if((v2.getKindSet$ui_release() & 8) != 0) {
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
                                v1 = k.access$pop(e0);
                            }
                        }
                        else {
                            v1 = k.access$pop(e0);
                        }
                    }
                }
                if((v0.getAggregateChildKindSet$ui_release() & 8) == 0) {
                    break;
                }
                v0 = v0.getChild$ui_release();
            }
        }
        A.checkNotNull(object0);
        v v4 = ((v)(((f1)object0))).getNode();
        o o0 = layoutNode0.getCollapsedSemantics$ui_release();
        A.checkNotNull(o0);
        return new SemanticsNode(v4, z, layoutNode0, o0);
    }

    public static final SemanticsNode SemanticsNode(f1 f10, boolean z, LayoutNode layoutNode0) {
        v v0 = ((v)f10).getNode();
        o o0 = layoutNode0.getCollapsedSemantics$ui_release();
        if(o0 == null) {
            o0 = new o();
        }
        return new SemanticsNode(v0, z, layoutNode0, o0);
    }

    public static SemanticsNode SemanticsNode$default(f1 f10, boolean z, LayoutNode layoutNode0, int v, Object object0) {
        if((v & 4) != 0) {
            layoutNode0 = k.requireLayoutNode(f10);
        }
        return s.SemanticsNode(f10, z, layoutNode0);
    }

    public static final int access$contentDescriptionFakeNodeId(SemanticsNode semanticsNode0) {
        return semanticsNode0.getId() + 2000000000;
    }

    public static final l access$getRole(SemanticsNode semanticsNode0) {
        return (l)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u.INSTANCE.getRole());
    }

    public static final int access$roleFakeNodeId(SemanticsNode semanticsNode0) {
        return semanticsNode0.getId() + 1000000000;
    }

    public static final LayoutNode findClosestParentNode(LayoutNode layoutNode0, U7.l l0) {
        for(LayoutNode layoutNode1 = layoutNode0.getParent$ui_release(); layoutNode1 != null; layoutNode1 = layoutNode1.getParent$ui_release()) {
            if(((Boolean)l0.invoke(layoutNode1)).booleanValue()) {
                return layoutNode1;
            }
        }
        return null;
    }

    public static final f1 getOuterMergingSemantics(LayoutNode layoutNode0) {
        y0 y00 = layoutNode0.getNodes$ui_release();
        if((y0.access$getAggregateChildKindSet(y00) & 8) != 0) {
            v v0 = y00.getHead$ui_release();
            while(v0 != null) {
                if((v0.getKindSet$ui_release() & 8) != 0) {
                    v v1 = v0;
                    e e0 = null;
                    while(v1 != null) {
                        if(v1 instanceof f1) {
                            if(((f1)v1).getShouldMergeDescendantSemantics()) {
                                return (f1)v1;
                            }
                        }
                        else if((v1.getKindSet$ui_release() & 8) != 0 && v1 instanceof m) {
                            v v2 = ((m)v1).getDelegate$ui_release();
                            int v3 = 0;
                            while(v2 != null) {
                                if((v2.getKindSet$ui_release() & 8) != 0) {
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
                                goto label_29;
                            }
                            continue;
                        }
                    label_29:
                        v1 = k.access$pop(e0);
                    }
                }
                if((v0.getAggregateChildKindSet$ui_release() & 8) == 0) {
                    break;
                }
                v0 = v0.getChild$ui_release();
            }
        }
        return null;
    }
}

