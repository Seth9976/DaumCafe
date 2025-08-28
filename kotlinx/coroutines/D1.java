package kotlinx.coroutines;

import B.e;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.u;

public final class d1 extends u implements F0 {
    public d1() {
        super();
    }

    @Override  // kotlinx.coroutines.F0
    public d1 getList() {
        return this;
    }

    public final String getString(String s) {
        StringBuilder stringBuilder0 = e.y("List{", s, "}[");
        Object object0 = this.getNext();
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        LockFreeLinkedListNode lockFreeLinkedListNode0 = (LockFreeLinkedListNode)object0;
        boolean z = true;
        while(!A.areEqual(lockFreeLinkedListNode0, this)) {
            if(lockFreeLinkedListNode0 instanceof S0) {
                if(z) {
                    z = false;
                }
                else {
                    stringBuilder0.append(", ");
                }
                stringBuilder0.append(((S0)lockFreeLinkedListNode0));
            }
            lockFreeLinkedListNode0 = lockFreeLinkedListNode0.getNextNode();
        }
        stringBuilder0.append("]");
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        return s1;
    }

    @Override  // kotlinx.coroutines.F0
    public boolean isActive() {
        return true;
    }

    @Override  // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return super.toString();
    }
}

