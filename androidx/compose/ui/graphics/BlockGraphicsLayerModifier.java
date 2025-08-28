package androidx.compose.ui.graphics;

import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.k;
import androidx.compose.ui.v;
import kotlin.L;

public final class BlockGraphicsLayerModifier extends v implements K {
    public static final int $stable = 8;
    public l o;

    public BlockGraphicsLayerModifier(l l0) {
        super();
        this.o = l0;
    }

    public final l getLayerBlock() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void invalidateLayerBlock() {
        NodeCoordinator nodeCoordinator0 = k.requireCoordinator-64DMado(this, 2).getWrapped$ui_release();
        if(nodeCoordinator0 != null) {
            nodeCoordinator0.updateLayerBlock(this.o, true);
        }
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l(this) {
            final N0 $placeable;

            {
                this.$placeable = n00;
                BlockGraphicsLayerModifier.this = blockGraphicsLayerModifier0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                l l0 = BlockGraphicsLayerModifier.this.getLayerBlock();
                M0.placeWithLayer$default(m00, this.$placeable, 0, 0, 0.0f, l0, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setLayerBlock(l l0) {
        this.o = l0;
    }

    @Override
    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.o + ')';
    }
}

