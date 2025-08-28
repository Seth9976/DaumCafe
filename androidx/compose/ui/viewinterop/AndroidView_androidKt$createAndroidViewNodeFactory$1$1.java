package androidx.compose.ui.viewinterop;

import U7.a;
import U7.l;
import android.content.Context;
import android.view.View;
import androidx.compose.runtime.saveable.e;
import androidx.compose.runtime.v;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.X0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/compose/ui/node/LayoutNode;", "T", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class AndroidView_androidKt.createAndroidViewNodeFactory.1.1 extends Lambda implements a {
    final int $compositeKeyHash;
    final Context $context;
    final l $factory;
    final View $ownerView;
    final v $parentReference;
    final e $stateRegistry;

    public AndroidView_androidKt.createAndroidViewNodeFactory.1.1(Context context0, l l0, v v0, e e0, int v1, View view0) {
        this.$context = context0;
        this.$factory = l0;
        this.$parentReference = v0;
        this.$stateRegistry = e0;
        this.$compositeKeyHash = v1;
        this.$ownerView = view0;
        super(0);
    }

    public final LayoutNode invoke() {
        A.checkNotNull(this.$ownerView, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
        return new ViewFactoryHolder(this.$context, this.$factory, this.$parentReference, this.$stateRegistry, this.$compositeKeyHash, ((X0)this.$ownerView)).getLayoutNode();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

