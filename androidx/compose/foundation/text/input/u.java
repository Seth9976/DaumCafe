package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.F;
import androidx.compose.foundation.text.input.internal.m;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class u {
    public static final int $stable;
    public final A a;
    public F b;
    public final D0 c;
    public final D0 d;
    public final C e;
    public final e f;

    public u(String s, long v, int v1, s s1) {
        if((v1 & 1) != 0) {
            s = "";
        }
        if((v1 & 2) != 0) {
            v = i0.TextRange(s.length());
        }
        this(s, v, null);
    }

    public u(String s, long v, A a0, s s1) {
        super();
        this.a = a0;
        this.b = new F(s, i0.coerceIn-8ffj60Q(v, 0, s.length()), null);
        this.c = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.d = S1.mutableStateOf$default(new l(s, v, null, null, 12, null), null, 2, null);
        this.e = new C(this);
        this.f = new e(new androidx.compose.foundation.text.input.s[16], 0);
    }

    public u(String s, long v, s s1) {
        this(s, v, new A(null, null, 3, null), null);
    }

    public final void a(l l0, l l1, j j0, TextFieldEditUndoBehavior textFieldEditUndoBehavior0) {
        A a0 = this.a;
        switch(t.$EnumSwitchMapping$0[textFieldEditUndoBehavior0.ordinal()]) {
            case 1: {
                a0.clearHistory();
                return;
            }
            case 2: {
                B.recordChanges(a0, l0, l1, j0, true);
                return;
            }
            case 3: {
                B.recordChanges(a0, l0, l1, j0, false);
            }
        }
    }

    public static final void access$commitEditAsUser(u u0, d d0, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior0) {
        k k1;
        l l0 = u0.getValue$foundation_release();
        if(u0.b.getChangeTracker().getChangeCount() != 0 || !h0.equals-impl0(l0.getSelection-d9O1mEE(), u0.b.getSelection-d9O1mEE())) {
            l l1 = new l(u0.b.toString(), u0.b.getSelection-d9O1mEE(), u0.b.getComposition-MzsxiRA(), u0.b.getHighlight(), null);
            if(d0 == null) {
                u0.b(l0, l1, z);
                u0.a(l0, l1, u0.b.getChangeTracker(), textFieldEditUndoBehavior0);
                return;
            }
            k k0 = new k(l1, u0.b.getChangeTracker(), l0, null, 8, null);
            d0.transformInput(k0);
            boolean z1 = N.contentEquals(k0.asCharSequence(), l1);
            boolean z2 = h0.equals-impl0(k0.getSelection-d9O1mEE(), l1.getSelection-d9O1mEE());
            if(z1 && z2) {
                k1 = k0;
                u0.b(l0, k.toTextFieldCharSequence-udt6zUU$foundation_release$default(k0, 0L, l1.getComposition-MzsxiRA(), 1, null), z);
            }
            else {
                k1 = k0;
                u0.syncMainBufferToTemporaryBuffer-TS3Rm5k$foundation_release(k1, null, !z1, !z2);
            }
            u0.a(l0, u0.getValue$foundation_release(), k1.getChanges(), textFieldEditUndoBehavior0);
        }
        else if(!kotlin.jvm.internal.A.areEqual(l0.getComposition-MzsxiRA(), u0.b.getComposition-MzsxiRA()) || !kotlin.jvm.internal.A.areEqual(l0.getHighlight(), u0.b.getHighlight())) {
            u0.b(u0.getValue$foundation_release(), new l(u0.b.toString(), u0.b.getSelection-d9O1mEE(), u0.b.getComposition-MzsxiRA(), u0.b.getHighlight(), null), z);
        }
    }

    public final void addNotifyImeListener$foundation_release(androidx.compose.foundation.text.input.s s0) {
        this.f.add(s0);
    }

    public final void b(l l0, l l1, boolean z) {
        this.d.setValue(l1);
        this.finishEditing();
        e e0 = this.f;
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                ((androidx.compose.foundation.text.input.internal.d)(((androidx.compose.foundation.text.input.s)arr_object[v1]))).onChange(l0, l1, z);
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public final void commitEdit(k k0) {
        boolean z = ((m)k0.getChanges()).getChangeCount() > 0;
        boolean z1 = h0.equals-impl0(k0.getSelection-d9O1mEE(), this.b.getSelection-d9O1mEE());
        if(z) {
            this.a.clearHistory();
        }
        this.syncMainBufferToTemporaryBuffer-TS3Rm5k$foundation_release(k0, null, z, ((boolean)(true ^ z1)));
    }

    public final void edit(U7.l l0) {
        k k0 = this.startEdit();
        try {
            l0.invoke(k0);
            this.commitEdit(k0);
        }
        catch(Throwable throwable0) {
            this.finishEditing();
            throw throwable0;
        }
        this.finishEditing();
    }

    public final void editAsUser$foundation_release(d d0, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior0, U7.l l0) {
        this.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        l0.invoke(this.getMainBuffer$foundation_release());
        u.access$commitEditAsUser(this, d0, z, textFieldEditUndoBehavior0);
    }

    public static void editAsUser$foundation_release$default(u u0, d d0, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior0, U7.l l0, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        if((v & 4) != 0) {
            textFieldEditUndoBehavior0 = TextFieldEditUndoBehavior.MergeIfPossible;
        }
        u0.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        l0.invoke(u0.getMainBuffer$foundation_release());
        u.access$commitEditAsUser(u0, d0, z, textFieldEditUndoBehavior0);
    }

    public final void editWithNoSideEffects$foundation_release(U7.l l0) {
        this.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
        l0.invoke(this.getMainBuffer$foundation_release());
        l l1 = new l(this.getMainBuffer$foundation_release().toString(), this.getMainBuffer$foundation_release().getSelection-d9O1mEE(), this.getMainBuffer$foundation_release().getComposition-MzsxiRA(), null, 8, null);
        this.b(this.getValue$foundation_release(), l1, true);
    }

    public final void finishEditing() {
        this.c.setValue(Boolean.FALSE);
    }

    public final h0 getComposition-MzsxiRA() {
        return this.getValue$foundation_release().getComposition-MzsxiRA();
    }

    public final F getMainBuffer$foundation_release() {
        return this.b;
    }

    public static void getMainBuffer$foundation_release$annotations() {
    }

    public final long getSelection-d9O1mEE() {
        return this.getValue$foundation_release().getSelection-d9O1mEE();
    }

    public final CharSequence getText() {
        return this.getValue$foundation_release().getText();
    }

    public final A getTextUndoManager$foundation_release() {
        return this.a;
    }

    public final C getUndoState() {
        return this.e;
    }

    public static void getUndoState$annotations() {
    }

    public final l getValue$foundation_release() {
        return (l)this.d.getValue();
    }

    public final void removeNotifyImeListener$foundation_release(androidx.compose.foundation.text.input.s s0) {
        this.f.remove(s0);
    }

    public final void setMainBuffer$foundation_release(F f0) {
        this.b = f0;
    }

    public final k startEdit() {
        D0 d00 = this.c;
        androidx.compose.runtime.snapshots.k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        U7.l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            boolean z = ((Boolean)d00.getValue()).booleanValue();
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
        if(z) {
            throw new IllegalStateException("TextFieldState does not support concurrent or nested editing.");
        }
        d00.setValue(Boolean.TRUE);
        return new k(this.getValue$foundation_release(), null, null, null, 14, null);
    }

    public final void syncMainBufferToTemporaryBuffer-TS3Rm5k$foundation_release(k k0, h0 h00, boolean z, boolean z1) {
        String s = this.b.toString();
        l l0 = new l(s, this.b.getSelection-d9O1mEE(), this.b.getComposition-MzsxiRA(), null, 8, null);
        boolean z2 = kotlin.jvm.internal.A.areEqual(h00, this.b.getComposition-MzsxiRA());
        if(z) {
            this.b = new F(k0.toString(), k0.getSelection-d9O1mEE(), null);
        }
        else if(z1) {
            this.b.setSelection(h0.getStart-impl(k0.getSelection-d9O1mEE()), h0.getEnd-impl(k0.getSelection-d9O1mEE()));
        }
        if(h00 == null || h0.getCollapsed-impl(h00.unbox-impl())) {
            this.b.commitComposition();
        }
        else {
            this.b.setComposition(h0.getMin-impl(h00.unbox-impl()), h0.getMax-impl(h00.unbox-impl()));
        }
        if(z || !z1 && !z2) {
            this.b.commitComposition();
        }
        if(z) {
            s = k0.toString();
        }
        this.b(l0, new l(s, this.b.getSelection-d9O1mEE(), this.b.getComposition-MzsxiRA(), null, 8, null), true);
    }

    @Override
    public String toString() {
        String s;
        androidx.compose.runtime.snapshots.k k0 = androidx.compose.runtime.snapshots.l.Companion;
        androidx.compose.runtime.snapshots.l l0 = k0.getCurrentThreadSnapshot();
        U7.l l1 = l0 == null ? null : l0.getReadObserver();
        androidx.compose.runtime.snapshots.l l2 = k0.makeCurrentNonObservable(l0);
        try {
            s = "TextFieldState(selection=" + h0.toString-impl(this.getSelection-d9O1mEE()) + ", text=\"" + this.getText() + "\")";
        }
        catch(Throwable throwable0) {
            k0.restoreNonObservable(l0, l2, l1);
            throw throwable0;
        }
        k0.restoreNonObservable(l0, l2, l1);
        return s;
    }
}

