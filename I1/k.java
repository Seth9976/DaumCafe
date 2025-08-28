package I1;

import android.animation.TypeEvaluator;
import x0.l;

public final class k implements TypeEvaluator {
    public x0.k[] a;

    @Override  // android.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
        return this.evaluate(f, ((x0.k[])object0), ((x0.k[])object1));
    }

    public x0.k[] evaluate(float f, x0.k[] arr_k, x0.k[] arr_k1) {
        if(!l.canMorph(arr_k, arr_k1)) {
            throw new IllegalArgumentException("Can\'t interpolate between two incompatible pathData");
        }
        if(!l.canMorph(this.a, arr_k)) {
            this.a = l.deepCopyNodes(arr_k);
        }
        for(int v = 0; v < arr_k.length; ++v) {
            this.a[v].interpolatePathDataNode(arr_k[v], arr_k1[v], f);
        }
        return this.a;
    }
}

