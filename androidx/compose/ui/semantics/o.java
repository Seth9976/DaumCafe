package androidx.compose.ui.semantics;

import V7.a;
import androidx.compose.animation.j0;
import androidx.compose.ui.platform.Q0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import kotlin.h;
import kotlin.jvm.internal.A;

public final class o implements a, w, Iterable {
    public static final int $stable = 8;
    public final LinkedHashMap b;
    public boolean c;
    public boolean d;

    public o() {
        super();
        this.b = new LinkedHashMap();
    }

    public final void collapsePeer$ui_release(o o0) {
        if(o0.c) {
            this.c = true;
        }
        if(o0.d) {
            this.d = true;
        }
        for(Object object0: o0.b.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey0 = (SemanticsPropertyKey)((Map.Entry)object0).getKey();
            Object object1 = ((Map.Entry)object0).getValue();
            LinkedHashMap linkedHashMap0 = this.b;
            if(!linkedHashMap0.containsKey(semanticsPropertyKey0)) {
                linkedHashMap0.put(semanticsPropertyKey0, object1);
            }
            else if(object1 instanceof androidx.compose.ui.semantics.a) {
                Object object2 = linkedHashMap0.get(semanticsPropertyKey0);
                A.checkNotNull(object2, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                String s = ((androidx.compose.ui.semantics.a)object2).getLabel();
                if(s == null) {
                    s = ((androidx.compose.ui.semantics.a)object1).getLabel();
                }
                h h0 = ((androidx.compose.ui.semantics.a)object2).getAction();
                if(h0 == null) {
                    h0 = ((androidx.compose.ui.semantics.a)object1).getAction();
                }
                linkedHashMap0.put(semanticsPropertyKey0, new androidx.compose.ui.semantics.a(s, h0));
            }
        }
    }

    public final boolean contains(SemanticsPropertyKey semanticsPropertyKey0) {
        return this.b.containsKey(semanticsPropertyKey0);
    }

    public final boolean containsImportantForAccessibility$ui_release() {
        Iterable iterable0 = this.b.keySet();
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(((SemanticsPropertyKey)object0).isImportantForAccessibility$ui_release()) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final o copy() {
        o o0 = new o();
        o0.c = this.c;
        o0.d = this.d;
        o0.b.putAll(this.b);
        return o0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(!A.areEqual(this.b, ((o)object0).b)) {
            return false;
        }
        return this.c == ((o)object0).c ? this.d == ((o)object0).d : false;
    }

    public final Object get(SemanticsPropertyKey semanticsPropertyKey0) {
        Object object0 = this.b.get(semanticsPropertyKey0);
        if(object0 == null) {
            throw new IllegalStateException("Key not present: " + semanticsPropertyKey0 + " - consider getOrElse or getOrNull");
        }
        return object0;
    }

    public final Object getOrElse(SemanticsPropertyKey semanticsPropertyKey0, U7.a a0) {
        Object object0 = this.b.get(semanticsPropertyKey0);
        return object0 == null ? a0.invoke() : object0;
    }

    public final Object getOrElseNullable(SemanticsPropertyKey semanticsPropertyKey0, U7.a a0) {
        Object object0 = this.b.get(semanticsPropertyKey0);
        return object0 == null ? a0.invoke() : object0;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.f(this.b.hashCode() * 0x1F, 0x1F, this.c);
    }

    public final boolean isClearingSemantics() {
        return this.d;
    }

    public final boolean isMergingSemanticsOfDescendants() {
        return this.c;
    }

    @Override
    public Iterator iterator() {
        return this.b.entrySet().iterator();
    }

    public final void mergeChild$ui_release(o o0) {
        for(Object object0: o0.b.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey0 = (SemanticsPropertyKey)((Map.Entry)object0).getKey();
            Object object1 = ((Map.Entry)object0).getValue();
            LinkedHashMap linkedHashMap0 = this.b;
            Object object2 = linkedHashMap0.get(semanticsPropertyKey0);
            A.checkNotNull(semanticsPropertyKey0, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
            Object object3 = semanticsPropertyKey0.merge(object2, object1);
            if(object3 != null) {
                linkedHashMap0.put(semanticsPropertyKey0, object3);
            }
        }
    }

    @Override  // androidx.compose.ui.semantics.w
    public void set(SemanticsPropertyKey semanticsPropertyKey0, Object object0) {
        LinkedHashMap linkedHashMap0 = this.b;
        if(object0 instanceof androidx.compose.ui.semantics.a && this.contains(semanticsPropertyKey0)) {
            Object object1 = linkedHashMap0.get(semanticsPropertyKey0);
            A.checkNotNull(object1, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
            String s = ((androidx.compose.ui.semantics.a)object0).getLabel();
            if(s == null) {
                s = ((androidx.compose.ui.semantics.a)object1).getLabel();
            }
            h h0 = ((androidx.compose.ui.semantics.a)object0).getAction();
            if(h0 == null) {
                h0 = ((androidx.compose.ui.semantics.a)object1).getAction();
            }
            linkedHashMap0.put(semanticsPropertyKey0, new androidx.compose.ui.semantics.a(s, h0));
            return;
        }
        linkedHashMap0.put(semanticsPropertyKey0, object0);
    }

    public final void setClearingSemantics(boolean z) {
        this.d = z;
    }

    public final void setMergingSemanticsOfDescendants(boolean z) {
        this.c = z;
    }

    @Override
    public String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.c) {
            stringBuilder0.append("mergeDescendants=true");
            s = ", ";
        }
        else {
            s = "";
        }
        if(this.d) {
            stringBuilder0.append(s);
            stringBuilder0.append("isClearingSemantics=true");
            s = ", ";
        }
        for(Object object0: this.b.entrySet()) {
            SemanticsPropertyKey semanticsPropertyKey0 = (SemanticsPropertyKey)((Map.Entry)object0).getKey();
            Object object1 = ((Map.Entry)object0).getValue();
            stringBuilder0.append(s);
            stringBuilder0.append(semanticsPropertyKey0.getName());
            stringBuilder0.append(" : ");
            stringBuilder0.append(object1);
            s = ", ";
        }
        return Q0.simpleIdentityToString(this, null) + "{ " + stringBuilder0 + " }";
    }
}

