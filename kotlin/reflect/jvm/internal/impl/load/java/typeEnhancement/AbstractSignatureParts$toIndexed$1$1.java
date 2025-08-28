package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import x8.e;
import x8.g;
import x8.h;
import x8.k;
import x8.m;
import x8.o;

final class AbstractSignatureParts.toIndexed.1.1 extends Lambda implements l {
    final o $this_with;

    public AbstractSignatureParts.toIndexed.1.1(AbstractSignatureParts abstractSignatureParts0, o o0) {
        AbstractSignatureParts.this = abstractSignatureParts0;
        this.$this_with = o0;
        super(1);
    }

    public final Iterable invoke(a a0) {
        a a1;
        h h0;
        A.checkNotNullParameter(a0, "it");
        if(AbstractSignatureParts.this.getSkipRawTypeArguments()) {
            g g0 = a0.getType();
            if(g0 == null) {
                h0 = null;
            }
            else {
                e e0 = this.$this_with.asFlexibleType(g0);
                h0 = e0 == null ? null : this.$this_with.asRawType(e0);
            }
            if(h0 != null) {
                return null;
            }
        }
        g g1 = a0.getType();
        if(g1 != null) {
            x8.l l0 = this.$this_with.typeConstructor(g1);
            if(l0 != null) {
                List list0 = this.$this_with.getParameters(l0);
                if(list0 != null) {
                    Iterable iterable0 = this.$this_with.getArguments(a0.getType());
                    o o0 = this.$this_with;
                    AbstractSignatureParts abstractSignatureParts0 = AbstractSignatureParts.this;
                    Iterator iterator0 = list0.iterator();
                    Iterator iterator1 = iterable0.iterator();
                    ArrayList arrayList0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(list0, 10), i0.collectionSizeOrDefault(iterable0, 10)));
                    while(iterator0.hasNext() && iterator1.hasNext()) {
                        Object object0 = iterator0.next();
                        Object object1 = iterator1.next();
                        k k0 = (k)object1;
                        m m0 = (m)object0;
                        if(o0.isStarProjection(k0)) {
                            a1 = new a(null, a0.getDefaultQualifiers(), m0);
                        }
                        else {
                            g g2 = o0.getType(k0);
                            a1 = new a(g2, AbstractSignatureParts.access$extractAndMergeDefaultQualifiers(abstractSignatureParts0, g2, a0.getDefaultQualifiers()), m0);
                        }
                        arrayList0.add(a1);
                    }
                    return arrayList0;
                }
            }
        }
        return null;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a)object0));
    }
}

