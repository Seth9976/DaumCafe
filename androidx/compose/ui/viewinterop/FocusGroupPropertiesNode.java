package androidx.compose.ui.viewinterop;

import U7.l;
import W.a;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnGlobalFocusChangeListener;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTransactionsKt;
import androidx.compose.ui.focus.J;
import androidx.compose.ui.focus.e;
import androidx.compose.ui.focus.u;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.m;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public final class FocusGroupPropertiesNode extends v implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalFocusChangeListener, u {
    public View o;

    public FocusGroupPropertiesNode() {
        super();
    }

    @Override  // androidx.compose.ui.focus.u
    public void applyFocusProperties(FocusProperties focusProperties0) {
        focusProperties0.setCanFocus(false);
        focusProperties0.setEnter(new l() {
            {
                super(1, object0, FocusGroupPropertiesNode.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((e)object0).unbox-impl());
            }

            public final FocusRequester invoke-3ESFkO8(int v) {
                return ((FocusGroupPropertiesNode)this.receiver).onEnter-3ESFkO8(v);
            }
        });
        focusProperties0.setExit(new l() {
            {
                super(1, object0, FocusGroupPropertiesNode.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-3ESFkO8(((e)object0).unbox-impl());
            }

            public final FocusRequester invoke-3ESFkO8(int v) {
                return ((FocusGroupPropertiesNode)this.receiver).onExit-3ESFkO8(v);
            }
        });
    }

    public final FocusTargetNode b() {
        if(!this.getNode().isAttached()) {
            a.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        v v0 = this.getNode();
        if((v0.getAggregateChildKindSet$ui_release() & 0x400) != 0) {
            v v1 = v0.getChild$ui_release();
            boolean z = false;
            while(v1 != null) {
                if((v1.getKindSet$ui_release() & 0x400) != 0) {
                    v v2 = v1;
                    androidx.compose.runtime.collection.e e0 = null;
                    while(v2 != null) {
                        if(v2 instanceof FocusTargetNode) {
                            if(z) {
                                return (FocusTargetNode)v2;
                            }
                            z = true;
                        }
                        else if((v2.getKindSet$ui_release() & 0x400) != 0 && v2 instanceof m) {
                            v v3 = ((m)v2).getDelegate$ui_release();
                            int v4 = 0;
                            while(v3 != null) {
                                if((v3.getKindSet$ui_release() & 0x400) != 0) {
                                    ++v4;
                                    if(v4 == 1) {
                                        v2 = v3;
                                    }
                                    else {
                                        if(e0 == null) {
                                            e0 = new androidx.compose.runtime.collection.e(new v[16], 0);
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
                v1 = v1.getChild$ui_release();
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    public final View getFocusedChild() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        super.onAttach();
        f.access$getView(this).addOnAttachStateChangeListener(this);
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        f.access$getView(this).removeOnAttachStateChangeListener(this);
        this.o = null;
        super.onDetach();
    }

    public final FocusRequester onEnter-3ESFkO8(int v) {
        View view0 = f.access$getView(this);
        if(!view0.isFocused() && !view0.hasFocus()) {
            FocusOwner focusOwner0 = ((AndroidComposeView)k.requireOwner(this)).getFocusOwner();
            X0 x00 = k.requireOwner(this);
            A.checkNotNull(x00, "null cannot be cast to non-null type android.view.View");
            return androidx.compose.ui.focus.k.requestInteropFocus(view0, androidx.compose.ui.focus.k.toAndroidFocusDirection-3ESFkO8(v), f.access$getCurrentlyFocusedRect(focusOwner0, ((View)x00), view0)) ? FocusRequester.Companion.getDefault() : FocusRequester.Companion.getCancel();
        }
        return FocusRequester.Companion.getDefault();
    }

    public final FocusRequester onExit-3ESFkO8(int v) {
        View view0 = f.access$getView(this);
        if(!view0.hasFocus()) {
            return FocusRequester.Companion.getDefault();
        }
        FocusOwner focusOwner0 = ((AndroidComposeView)k.requireOwner(this)).getFocusOwner();
        X0 x00 = k.requireOwner(this);
        A.checkNotNull(x00, "null cannot be cast to non-null type android.view.View");
        if(!(view0 instanceof ViewGroup)) {
            if(!((View)x00).requestFocus()) {
                throw new IllegalStateException("host view did not take focus");
            }
            return FocusRequester.Companion.getDefault();
        }
        Rect rect0 = f.access$getCurrentlyFocusedRect(focusOwner0, ((View)x00), view0);
        Integer integer0 = androidx.compose.ui.focus.k.toAndroidFocusDirection-3ESFkO8(v);
        int v1 = integer0 == null ? 130 : ((int)integer0);
        FocusFinder focusFinder0 = FocusFinder.getInstance();
        View view1 = this.o;
        View view2 = view1 == null ? focusFinder0.findNextFocusFromRect(((ViewGroup)(((View)x00))), rect0, v1) : focusFinder0.findNextFocus(((ViewGroup)(((View)x00))), view1, v1);
        if(view2 != null && f.access$containsDescendant(view0, view2)) {
            view2.requestFocus(v1, rect0);
            return FocusRequester.Companion.getCancel();
        }
        if(!((View)x00).requestFocus()) {
            throw new IllegalStateException("host view did not take focus");
        }
        return FocusRequester.Companion.getDefault();
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view0, View view1) {
        if(k.requireLayoutNode(this).getOwner$ui_release() == null) {
            return;
        }
        View view2 = f.access$getView(this);
        FocusOwner focusOwner0 = ((AndroidComposeView)k.requireOwner(this)).getFocusOwner();
        X0 x00 = k.requireOwner(this);
        boolean z = view0 != null && !A.areEqual(view0, x00) && f.access$containsDescendant(view2, view0);
        boolean z1 = view1 != null && !A.areEqual(view1, x00) && f.access$containsDescendant(view2, view1);
        if(z && z1) {
            this.o = view1;
            return;
        }
        if(z1) {
            this.o = view1;
            FocusTargetNode focusTargetNode0 = this.b();
            if(!focusTargetNode0.getFocusState().getHasFocus()) {
                J j0 = ((FocusOwnerImpl)focusOwner0).getFocusTransactionManager();
                try {
                    if(j0.c) {
                        J.access$cancelTransaction(j0);
                    }
                    J.access$beginTransaction(j0);
                    FocusTransactionsKt.performRequestFocus(focusTargetNode0);
                }
                catch(Throwable throwable0) {
                    J.access$commitTransaction(j0);
                    throw throwable0;
                }
                J.access$commitTransaction(j0);
            }
        }
        else if(z) {
            this.o = null;
            if(this.b().getFocusState().isFocused()) {
                ((FocusOwnerImpl)focusOwner0).clearFocus-I7lrPNg(false, true, false, e.Companion.getExit-dhqQ-8s());
            }
        }
        else {
            this.o = null;
        }
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
        view0.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        view0.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    public final void setFocusedChild(View view0) {
        this.o = view0;
    }
}

