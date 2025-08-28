package androidx.compose.ui.platform;

import androidx.collection.S;
import androidx.collection.v;
import androidx.collection.y;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.o;
import java.util.List;

public final class n1 {
    public static final int $stable = 8;
    public final o a;
    public final S b;

    public n1(SemanticsNode semanticsNode0, v v0) {
        super();
        this.a = semanticsNode0.getUnmergedConfig$ui_release();
        this.b = y.mutableIntSetOf();
        List list0 = semanticsNode0.getReplacedChildren$ui_release();
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            SemanticsNode semanticsNode1 = (SemanticsNode)list0.get(v2);
            if(v0.contains(semanticsNode1.getId())) {
                this.b.add(semanticsNode1.getId());
            }
        }
    }

    public final S getChildren() {
        return this.b;
    }

    public final o getUnmergedConfig() {
        return this.a;
    }
}

