package androidx.compose.ui.viewinterop;

import U7.l;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.compose.runtime.saveable.d;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.saveable.f;
import androidx.compose.runtime.v;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.platform.N1;
import androidx.compose.ui.platform.a;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class ViewFactoryHolder extends AndroidViewHolder implements N1 {
    public static final int $stable = 8;
    public d A;
    public l B;
    public l C;
    public l D;
    public final View y;
    public final NestedScrollDispatcher z;

    public ViewFactoryHolder(Context context0, l l0, v v0, e e0, int v1, X0 x00) {
        View view0 = (View)l0.invoke(context0);
        NestedScrollDispatcher nestedScrollDispatcher0 = new NestedScrollDispatcher();
        super(context0, v0, v1, nestedScrollDispatcher0, view0, x00);
        this.y = view0;
        this.z = nestedScrollDispatcher0;
        this.setClipChildren(false);
        String s = String.valueOf(v1);
        SparseArray sparseArray0 = null;
        Object object0 = e0 == null ? null : e0.consumeRestored(s);
        if(object0 instanceof SparseArray) {
            sparseArray0 = (SparseArray)object0;
        }
        if(sparseArray0 != null) {
            view0.restoreHierarchyState(sparseArray0);
        }
        if(e0 != null) {
            this.setSavableRegistryEntry(e0.registerProvider(s, new ViewFactoryHolder.registerSaveStateProvider.1(this)));
        }
        this.B = AndroidView_androidKt.getNoOpUpdate();
        this.C = AndroidView_androidKt.getNoOpUpdate();
        this.D = AndroidView_androidKt.getNoOpUpdate();
    }

    public ViewFactoryHolder(Context context0, l l0, v v0, e e0, int v1, X0 x00, int v2, s s0) {
        if((v2 & 4) != 0) {
            v0 = null;
        }
        this(context0, l0, v0, e0, v1, x00);
    }

    public static final void access$unregisterSaveStateProvider(ViewFactoryHolder viewFactoryHolder0) {
        viewFactoryHolder0.setSavableRegistryEntry(null);
    }

    public final NestedScrollDispatcher getDispatcher() {
        return this.z;
    }

    public final l getReleaseBlock() {
        return this.D;
    }

    public final l getResetBlock() {
        return this.C;
    }

    @Override  // androidx.compose.ui.platform.N1
    public a getSubCompositionView() {
        return N1.super.getSubCompositionView();
    }

    public final l getUpdateBlock() {
        return this.B;
    }

    @Override  // androidx.compose.ui.platform.N1
    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(l l0) {
        this.D = l0;
        this.setRelease(new U7.a() {
            {
                ViewFactoryHolder.this = viewFactoryHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ViewFactoryHolder.this.getReleaseBlock().invoke(ViewFactoryHolder.this.y);
                ViewFactoryHolder.access$unregisterSaveStateProvider(ViewFactoryHolder.this);
            }
        });
    }

    public final void setResetBlock(l l0) {
        this.C = l0;
        this.setReset(new U7.a() {
            {
                ViewFactoryHolder.this = viewFactoryHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ViewFactoryHolder.this.getResetBlock().invoke(ViewFactoryHolder.this.y);
            }
        });
    }

    private final void setSavableRegistryEntry(d d0) {
        d d1 = this.A;
        if(d1 != null) {
            ((f)d1).unregister();
        }
        this.A = d0;
    }

    public final void setUpdateBlock(l l0) {
        this.B = l0;
        this.setUpdate(new U7.a() {
            {
                ViewFactoryHolder.this = viewFactoryHolder0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                ViewFactoryHolder.this.getUpdateBlock().invoke(ViewFactoryHolder.this.y);
            }
        });
    }
}

