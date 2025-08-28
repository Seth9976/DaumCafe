package androidx.compose.ui.focus;

import U7.a;
import androidx.compose.foundation.lazy.layout.W;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.saveable.h;
import androidx.compose.ui.layout.J0;
import androidx.compose.ui.layout.K0;
import androidx.compose.ui.layout.L0;
import androidx.compose.ui.node.i;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.v;
import androidx.compose.ui.w;

public abstract class FocusRestorerKt {
    public static final w focusRestorer(w w0, a a0) {
        return w0.then(new FocusRestorerElement(a0));
    }

    public static w focusRestorer$default(w w0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        return FocusRestorerKt.focusRestorer(w0, a0);
    }

    public static final J0 pinFocusedChild(FocusTargetNode focusTargetNode0) {
        FocusTargetNode focusTargetNode1 = M.findActiveFocusNode(focusTargetNode0);
        if(focusTargetNode1 != null) {
            K0 k00 = (K0)i.currentValueOf(focusTargetNode1, L0.getLocalPinnableContainer());
            return k00 == null ? null : ((W)k00).pin();
        }
        return null;
    }

    public static final boolean restoreFocusedChild(FocusTargetNode focusTargetNode0) {
        if(focusTargetNode0.getPreviouslyFocusedChildHash() == 0) {
            e e0 = (e)i.currentValueOf(focusTargetNode0, h.getLocalSaveableStateRegistry());
            if(e0 != null) {
                Object object0 = e0.consumeRestored("previouslyFocusedChildHash");
                if(object0 != null) {
                    focusTargetNode0.setPreviouslyFocusedChildHash(((int)(((Integer)object0))));
                }
            }
        }
        if(focusTargetNode0.getPreviouslyFocusedChildHash() == 0) {
            return false;
        }
        if(!focusTargetNode0.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.e e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
        v v0 = focusTargetNode0.getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e1, focusTargetNode0.getNode());
        }
        else {
            e1.add(v0);
        }
        while(e1.isNotEmpty()) {
            v v1 = (v)androidx.compose.ui.contentcapture.a.g(e1, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e1, v1);
            }
            else {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        androidx.compose.runtime.collection.e e2 = null;
                        while(v1 != null) {
                            if(v1 instanceof FocusTargetNode) {
                                if(((FocusTargetNode)v1).isAttached() && k.requireLayoutNode(((FocusTargetNode)v1)).getCompositeKeyHash() == focusTargetNode0.getPreviouslyFocusedChildHash()) {
                                    return FocusRestorerKt.restoreFocusedChild(((FocusTargetNode)v1)) || FocusTransactionsKt.requestFocus(((FocusTargetNode)v1));
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x400) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e2 == null) {
                                                e2 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e2.add(v1);
                                                v1 = null;
                                            }
                                            e2.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_47;
                                }
                                continue;
                            }
                        label_47:
                            v1 = k.access$pop(e2);
                        }
                        break;
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
        }
        return false;
    }

    public static final boolean saveFocusedChild(FocusTargetNode focusTargetNode0) {
        if(!focusTargetNode0.getFocusState().getHasFocus()) {
            return false;
        }
        if(!focusTargetNode0.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.e e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
        v v0 = focusTargetNode0.getNode().getChild$ui_release();
        if(v0 == null) {
            k.access$addLayoutNodeChildren(e0, focusTargetNode0.getNode());
        }
        else {
            e0.add(v0);
        }
        while(e0.isNotEmpty()) {
            v v1 = (v)androidx.compose.ui.contentcapture.a.g(e0, 1);
            if((v1.getAggregateChildKindSet$ui_release() & 0x400) == 0) {
                k.access$addLayoutNodeChildren(e0, v1);
            }
            else {
                while(v1 != null) {
                    if((v1.getKindSet$ui_release() & 0x400) != 0) {
                        androidx.compose.runtime.collection.e e1 = null;
                        while(v1 != null) {
                            if(v1 instanceof FocusTargetNode) {
                                if(((FocusTargetNode)v1).getFocusState().getHasFocus()) {
                                    focusTargetNode0.setPreviouslyFocusedChildHash(k.requireLayoutNode(((FocusTargetNode)v1)).getCompositeKeyHash());
                                    e e2 = (e)i.currentValueOf(focusTargetNode0, h.getLocalSaveableStateRegistry());
                                    if(e2 != null) {
                                        e2.registerProvider("previouslyFocusedChildHash", new a(focusTargetNode0) {
                                            final FocusTargetNode $this_saveFocusedChild;

                                            {
                                                this.$this_saveFocusedChild = focusTargetNode0;
                                                super(0);
                                            }

                                            @Override  // U7.a
                                            public final Object invoke() {
                                                return this.$this_saveFocusedChild.getPreviouslyFocusedChildHash();
                                            }
                                        });
                                    }
                                    return true;
                                }
                            }
                            else if((v1.getKindSet$ui_release() & 0x400) != 0 && v1 instanceof m) {
                                v v2 = ((m)v1).getDelegate$ui_release();
                                int v3 = 0;
                                while(v2 != null) {
                                    if((v2.getKindSet$ui_release() & 0x400) != 0) {
                                        ++v3;
                                        if(v3 == 1) {
                                            v1 = v2;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new androidx.compose.runtime.collection.e(new v[16], 0);
                                            }
                                            if(v1 != null) {
                                                e1.add(v1);
                                                v1 = null;
                                            }
                                            e1.add(v2);
                                        }
                                    }
                                    v2 = v2.getChild$ui_release();
                                }
                                if(v3 != 1) {
                                    goto label_45;
                                }
                                continue;
                            }
                        label_45:
                            v1 = k.access$pop(e1);
                        }
                        break;
                    }
                    v1 = v1.getChild$ui_release();
                }
            }
        }
        return false;
    }
}

