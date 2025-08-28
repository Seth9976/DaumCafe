package androidx.compose.ui.input.pointer;

import U7.l;
import U7.p;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0007\u001A\u000E\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006\u0012\"\u0010\f\u001A\u001E\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000B0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b¢\u0006\u0004\b\r\u0010\u000EJ\u0013\u0010\u0010\u001A\u00020\u000B*\u00020\u000FH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000F\u0010\u0012\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001A\u00020\u000B2\u0006\u0010\u0014\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001A\u0010\u0019\u001A\u00020\u00182\b\u0010\u0017\u001A\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001AJ\u000F\u0010\u001C\u001A\u00020\u001BH\u0016¢\u0006\u0004\b\u001C\u0010\u001DR\u0019\u0010\u0004\u001A\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001E\u0010\u001F\u001A\u0004\b \u0010!R\u0019\u0010\u0005\u001A\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010\u001F\u001A\u0004\b#\u0010!R#\u0010\u0007\u001A\u000E\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001A\u0004\b&\u0010\'R3\u0010\f\u001A\u001E\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000B0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001A\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendPointerInputElement;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "", "key1", "key2", "", "keys", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/H;", "Lkotlin/coroutines/d;", "Lkotlin/L;", "pointerInputHandler", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;LU7/p;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "create", "()Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "node", "update", "(Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "Ljava/lang/Object;", "getKey1", "()Ljava/lang/Object;", "d", "getKey2", "e", "[Ljava/lang/Object;", "getKeys", "()[Ljava/lang/Object;", "f", "LU7/p;", "getPointerInputHandler", "()LU7/p;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SuspendPointerInputElement extends r0 {
    public static final int $stable;
    public final Object c;
    public final Object d;
    public final Object[] e;
    public final p f;

    public SuspendPointerInputElement(Object object0, Object object1, Object[] arr_object, p p0) {
        super();
        this.c = object0;
        this.d = object1;
        this.e = arr_object;
        this.f = p0;
    }

    public SuspendPointerInputElement(Object object0, Object object1, Object[] arr_object, p p0, int v, s s0) {
        if((v & 1) != 0) {
            object0 = null;
        }
        if((v & 2) != 0) {
            object1 = null;
        }
        if((v & 4) != 0) {
            arr_object = null;
        }
        this(object0, object1, arr_object, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public SuspendingPointerInputModifierNodeImpl create() {
        return new SuspendingPointerInputModifierNodeImpl(this.c, this.d, this.e, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SuspendPointerInputElement)) {
            return false;
        }
        if(!A.areEqual(this.c, ((SuspendPointerInputElement)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((SuspendPointerInputElement)object0).d)) {
            return false;
        }
        Object[] arr_object = this.e;
        if(arr_object != null) {
            Object[] arr_object1 = ((SuspendPointerInputElement)object0).e;
            if(arr_object1 == null) {
                return false;
            }
            return Arrays.equals(arr_object, arr_object1) ? this.f == ((SuspendPointerInputElement)object0).f : false;
        }
        return ((SuspendPointerInputElement)object0).e == null ? this.f == ((SuspendPointerInputElement)object0).f : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final Object getKey1() {
        return this.c;
    }

    public final Object getKey2() {
        return this.d;
    }

    public final Object[] getKeys() {
        return this.e;
    }

    public final p getPointerInputHandler() {
        return this.f;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        int v = 0;
        int v1 = this.c == null ? 0 : this.c.hashCode();
        int v2 = this.d == null ? 0 : this.d.hashCode();
        Object[] arr_object = this.e;
        if(arr_object != null) {
            v = Arrays.hashCode(arr_object);
        }
        return this.f.hashCode() + ((v1 * 0x1F + v2) * 0x1F + v) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
        n00.setName("pointerInput");
        n00.getProperties().set("key1", this.c);
        n00.getProperties().set("key2", this.d);
        n00.getProperties().set("keys", this.e);
        n00.getProperties().set("pointerInputHandler", this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    public void update(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl0) {
        suspendingPointerInputModifierNodeImpl0.update$ui_release(this.c, this.d, this.e, this.f);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((SuspendingPointerInputModifierNodeImpl)v0));
    }
}

