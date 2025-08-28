package androidx.compose.ui.modifier;

import W.a;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.node.BackwardsCompatNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;
import java.util.HashSet;
import kotlin.L;

public final class ModifierLocalManager {
    public static final int $stable = 8;
    public final X0 a;
    public final e b;
    public final e c;
    public final e d;
    public final e e;
    public boolean f;

    public ModifierLocalManager(X0 x00) {
        super();
        this.a = x00;
        this.b = new e(new BackwardsCompatNode[16], 0);
        this.c = new e(new c[16], 0);
        this.d = new e(new LayoutNode[16], 0);
        this.e = new e(new c[16], 0);
    }

    public static void a(v v0, c c0, HashSet hashSet0) {
        if(!v0.getNode().isAttached()) {
            a.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        e e0 = new e(new v[16], 0);
        v v1 = v0.getNode().getChild$ui_release();
        if(v1 == null) {
            k.access$addLayoutNodeChildren(e0, v0.getNode());
        }
        else {
            e0.add(v1);
        }
    label_8:
        while(e0.isNotEmpty()) {
            v v2 = (v)androidx.compose.ui.contentcapture.a.g(e0, 1);
            if((v2.getAggregateChildKindSet$ui_release() & 0x20) != 0) {
                v v3 = v2;
                while(v3 != null) {
                    if((v3.getKindSet$ui_release() & 0x20) != 0) {
                        v v4 = v3;
                        e e1 = null;
                        while(v4 != null) {
                            if(v4 instanceof g) {
                                if(((g)v4) instanceof BackwardsCompatNode && ((BackwardsCompatNode)(((g)v4))).getElement() instanceof d && ((BackwardsCompatNode)(((g)v4))).getReadValues().contains(c0)) {
                                    hashSet0.add(((g)v4));
                                }
                                if(((g)v4).getProvidedValues().contains$ui_release(c0)) {
                                    continue label_8;
                                }
                            }
                            else if((v4.getKindSet$ui_release() & 0x20) != 0 && v4 instanceof m) {
                                v v5 = ((m)v4).getDelegate$ui_release();
                                int v6 = 0;
                                while(v5 != null) {
                                    if((v5.getKindSet$ui_release() & 0x20) != 0) {
                                        ++v6;
                                        if(v6 == 1) {
                                            v4 = v5;
                                        }
                                        else {
                                            if(e1 == null) {
                                                e1 = new e(new v[16], 0);
                                            }
                                            if(v4 != null) {
                                                e1.add(v4);
                                                v4 = null;
                                            }
                                            e1.add(v5);
                                        }
                                    }
                                    v5 = v5.getChild$ui_release();
                                }
                                if(v6 != 1) {
                                    goto label_40;
                                }
                                continue;
                            }
                        label_40:
                            v4 = k.access$pop(e1);
                        }
                    }
                    v3 = v3.getChild$ui_release();
                }
            }
            k.access$addLayoutNodeChildren(e0, v2);
        }
    }

    public final X0 getOwner() {
        return this.a;
    }

    public final void insertedProvider(BackwardsCompatNode backwardsCompatNode0, c c0) {
        this.b.add(backwardsCompatNode0);
        this.c.add(c0);
        this.invalidate();
    }

    public final void invalidate() {
        if(!this.f) {
            this.f = true;
            androidx.compose.ui.modifier.ModifierLocalManager.invalidate.1 modifierLocalManager$invalidate$10 = new U7.a() {
                {
                    ModifierLocalManager.this = modifierLocalManager0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    ModifierLocalManager.this.triggerUpdates();
                }
            };
            ((AndroidComposeView)this.a).registerOnEndApplyChangesListener(modifierLocalManager$invalidate$10);
        }
    }

    public final void removedProvider(BackwardsCompatNode backwardsCompatNode0, c c0) {
        LayoutNode layoutNode0 = k.requireLayoutNode(backwardsCompatNode0);
        this.d.add(layoutNode0);
        this.e.add(c0);
        this.invalidate();
    }

    public final void triggerUpdates() {
        int v = 0;
        this.f = false;
        HashSet hashSet0 = new HashSet();
        e e0 = this.d;
        int v1 = e0.getSize();
        e e1 = this.e;
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            int v2 = 0;
            while(true) {
                LayoutNode layoutNode0 = (LayoutNode)arr_object[v2];
                c c0 = (c)e1.getContent()[v2];
                if(layoutNode0.getNodes$ui_release().getHead$ui_release().isAttached()) {
                    ModifierLocalManager.a(layoutNode0.getNodes$ui_release().getHead$ui_release(), c0, hashSet0);
                }
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
        e0.clear();
        e1.clear();
        e e2 = this.b;
        int v3 = e2.getSize();
        e e3 = this.c;
        if(v3 > 0) {
            Object[] arr_object1 = e2.getContent();
            while(true) {
                BackwardsCompatNode backwardsCompatNode0 = (BackwardsCompatNode)arr_object1[v];
                c c1 = (c)e3.getContent()[v];
                if(backwardsCompatNode0.isAttached()) {
                    ModifierLocalManager.a(backwardsCompatNode0, c1, hashSet0);
                }
                ++v;
                if(v >= v3) {
                    break;
                }
            }
        }
        e2.clear();
        e3.clear();
        for(Object object0: hashSet0) {
            ((BackwardsCompatNode)object0).updateModifierLocalConsumer();
        }
    }

    public final void updatedProvider(BackwardsCompatNode backwardsCompatNode0, c c0) {
        this.b.add(backwardsCompatNode0);
        this.c.add(c0);
        this.invalidate();
    }
}

