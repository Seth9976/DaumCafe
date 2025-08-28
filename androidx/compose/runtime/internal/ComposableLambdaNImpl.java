package androidx.compose.runtime.internal;

import U7.p;
import U7.x;
import Z7.B;
import Z7.q;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.e1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.K;

public final class ComposableLambdaNImpl implements c {
    public static final int $stable;
    public final int b;
    public final boolean c;
    public final int d;
    public x e;
    public b1 f;
    public ArrayList g;

    public ComposableLambdaNImpl(int v, boolean z, int v1) {
        super();
        this.b = v;
        this.c = z;
        this.d = v1;
    }

    @Override  // androidx.compose.runtime.internal.c
    public int getArity() {
        return this.d;
    }

    public final int getKey() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.internal.c
    public Object invoke(Object[] arr_object) {
        int v = arr_object.length - 2;
        for(int v1 = 1; v1 * 10 < v; ++v1) {
            --v;
        }
        Object object0 = arr_object[v];
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.Composer");
        Object[] arr_object1 = b0.slice(arr_object, B.until(0, arr_object.length - 1)).toArray(new Object[0]);
        Object object1 = arr_object[arr_object.length - 1];
        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Int");
        int v3 = (int)(((Integer)object1));
        o o0 = ((s)(((o)object0))).startRestartGroup(this.b);
        if(this.c) {
            b1 b10 = ((s)o0).getRecomposeScope();
            if(b10 != null) {
                ((s)o0).recordUsed(b10);
                if(b.replacableWith(this.f, b10)) {
                    this.f = b10;
                }
                else {
                    ArrayList arrayList0 = this.g;
                    if(arrayList0 == null) {
                        ArrayList arrayList1 = new ArrayList();
                        this.g = arrayList1;
                        arrayList1.add(b10);
                    }
                    else {
                        int v4 = arrayList0.size();
                        for(int v2 = 0; true; ++v2) {
                            if(v2 >= v4) {
                                arrayList0.add(b10);
                                break;
                            }
                            if(b.replacableWith(((b1)arrayList0.get(v2)), b10)) {
                                arrayList0.set(v2, b10);
                                break;
                            }
                        }
                    }
                }
            }
        }
        int v5 = ((s)o0).changed(this) ? b.differentBits(v) : b.sameBits(v);
        x x0 = this.e;
        A.checkNotNull(x0, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
        K k0 = new K(2);
        k0.addSpread(arr_object1);
        k0.add(((int)(v3 | v5)));
        Object object2 = ((ComposableLambdaNImpl)x0).invoke(k0.toArray(new Object[k0.size()]));
        u1 u10 = ((s)o0).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, this) {
                final Object[] $args;
                final int $realParams;

                {
                    this.$args = arr_object;
                    this.$realParams = v;
                    ComposableLambdaNImpl.this = composableLambdaNImpl0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    q q0 = B.until(0, this.$realParams);
                    Object[] arr_object = b0.slice(this.$args, q0).toArray(new Object[0]);
                    Object object0 = this.$args[this.$realParams + 1];
                    A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
                    int v2 = e1.updateChangedFlags(((int)(((Integer)object0))));
                    int v3 = this.$args.length - this.$realParams - 2;
                    Object[] arr_object1 = new Object[v3];
                    for(int v1 = 0; v1 < v3; ++v1) {
                        Object object1 = this.$args[this.$realParams + 2 + v1];
                        A.checkNotNull(object1, "null cannot be cast to non-null type kotlin.Int");
                        arr_object1[v1] = e1.updateChangedFlags(((int)(((Integer)object1))));
                    }
                    K k0 = new K(4);
                    k0.addSpread(arr_object);
                    k0.add(o0);
                    k0.add(((int)(v2 | 1)));
                    k0.addSpread(arr_object1);
                    Object[] arr_object2 = k0.toArray(new Object[k0.size()]);
                    ComposableLambdaNImpl.this.invoke(arr_object2);
                }
            });
        }
        return object2;
    }

    public final void update(Object object0) {
        if(!A.areEqual(object0, this.e)) {
            boolean z = this.e == null;
            A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.jvm.functions.FunctionN<*>");
            this.e = (x)object0;
            if(!z && this.c) {
                b1 b10 = this.f;
                if(b10 != null) {
                    ((RecomposeScopeImpl)b10).invalidate();
                    this.f = null;
                }
                ArrayList arrayList0 = this.g;
                if(arrayList0 != null) {
                    int v1 = arrayList0.size();
                    for(int v = 0; v < v1; ++v) {
                        ((RecomposeScopeImpl)(((b1)arrayList0.get(v)))).invalidate();
                    }
                    arrayList0.clear();
                }
            }
        }
    }
}

