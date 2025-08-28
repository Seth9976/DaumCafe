package androidx.compose.foundation.text.input.internal;

import O.j;
import U7.l;
import U7.p;
import android.view.DragEvent;
import androidx.compose.ui.draganddrop.b;
import androidx.compose.ui.draganddrop.g;
import androidx.compose.ui.draganddrop.i;
import androidx.compose.ui.platform.r;
import androidx.compose.ui.platform.v0;
import androidx.compose.ui.platform.w0;

public final class q0 implements g {
    public final l b;
    public final p c;
    public final l d;
    public final l e;
    public final l f;
    public final l g;
    public final l h;
    public final l i;

    public q0(l l0, p p0, l l1, l l2, l l3, l l4, l l5, l l6) {
        super();
        this.b = l0;
        this.c = p0;
        this.d = l1;
        this.e = l2;
        this.f = l3;
        this.g = l4;
        this.h = l5;
        this.i = l6;
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onChanged(b b0) {
        l l0 = this.h;
        if(l0 != null) {
            l0.invoke(b0);
        }
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public boolean onDrop(b b0) {
        this.b.invoke(b0);
        v0 v00 = r.toClipEntry(i.toAndroidDragEvent(b0).getClipData());
        w0 w00 = r.toClipMetadata(i.toAndroidDragEvent(b0).getClipDescription());
        return ((Boolean)this.c.invoke(v00, w00)).booleanValue();
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onEnded(b b0) {
        l l0 = this.i;
        if(l0 != null) {
            l0.invoke(b0);
        }
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onEntered(b b0) {
        l l0 = this.e;
        if(l0 != null) {
            l0.invoke(b0);
        }
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onExited(b b0) {
        l l0 = this.g;
        if(l0 != null) {
            l0.invoke(b0);
        }
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onMoved(b b0) {
        DragEvent dragEvent0 = i.toAndroidDragEvent(b0);
        l l0 = this.f;
        if(l0 != null) {
            l0.invoke(O.i.box-impl(j.Offset(dragEvent0.getX(), dragEvent0.getY())));
        }
    }

    @Override  // androidx.compose.ui.draganddrop.g
    public void onStarted(b b0) {
        l l0 = this.d;
        if(l0 != null) {
            l0.invoke(b0);
        }
    }
}

