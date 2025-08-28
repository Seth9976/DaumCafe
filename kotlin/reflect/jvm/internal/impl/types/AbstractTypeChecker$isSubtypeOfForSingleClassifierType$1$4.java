package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import x8.i;
import x8.j;
import x8.o;

final class AbstractTypeChecker.isSubtypeOfForSingleClassifierType.1.4 extends Lambda implements l {
    final w0 $state;
    final i $superType;
    final List $supertypesWithSameConstructor;
    final o $this_with;

    public AbstractTypeChecker.isSubtypeOfForSingleClassifierType.1.4(List list0, w0 w00, o o0, i i0) {
        this.$supertypesWithSameConstructor = list0;
        this.$state = w00;
        this.$this_with = o0;
        this.$superType = i0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((q0)object0));
        return L.INSTANCE;
    }

    public final void invoke(q0 q00) {
        A.checkNotNullParameter(q00, "$this$runForkingPoint");
        for(Object object0: this.$supertypesWithSameConstructor) {
            ((p0)q00).fork(new a(this.$this_with, ((i)object0), this.$superType) {
                final w0 $state;
                final i $subTypeArguments;
                final i $superType;
                final o $this_with;

                {
                    this.$state = w00;
                    this.$this_with = o0;
                    this.$subTypeArguments = i0;
                    this.$superType = i1;
                    super(0);
                }

                public final Boolean invoke() {
                    j j0 = this.$this_with.asArgumentList(this.$subTypeArguments);
                    return Boolean.valueOf(h.INSTANCE.isSubtypeForSameConstructor(this.$state, j0, this.$superType));
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
        }
    }
}

