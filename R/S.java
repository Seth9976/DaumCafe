package r;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.b;
import k.a;
import q.B;
import q.p;

public final class s extends B {
    public final b m;

    public s(b b0, Context context0, p p0, View view0, boolean z) {
        this.m = b0;
        super(context0, p0, view0, z, a.actionOverflowMenuStyle);
        this.setGravity(0x800005);
        this.setPresenterCallback(b0.C);
    }

    @Override  // q.B
    public final void a() {
        b b0 = this.m;
        p p0 = b0.d;
        if(p0 != null) {
            p0.close();
        }
        b0.y = null;
        super.a();
    }
}

