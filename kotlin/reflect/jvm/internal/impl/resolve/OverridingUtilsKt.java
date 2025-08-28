package kotlin.reflect.jvm.internal.impl.resolve;

import U7.l;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.utils.t;

public abstract class OverridingUtilsKt {
    public static final Collection selectMostSpecificInEachOverridableGroup(Collection collection0, l l0) {
        A.checkNotNullParameter(collection0, "<this>");
        A.checkNotNullParameter(l0, "descriptorByHandle");
        if(collection0.size() <= 1) {
            return collection0;
        }
        LinkedList linkedList0 = new LinkedList(collection0);
        Collection collection1 = t.Companion.create();
        while(!linkedList0.isEmpty()) {
            Object object0 = s0.first(linkedList0);
            t t0 = t.Companion.create();
            Collection collection2 = u.extractMembersOverridableInBothWays(object0, linkedList0, l0, new l(t0) {
                final t $conflictedHandles;

                {
                    this.$conflictedHandles = t0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(object0);
                    return L.INSTANCE;
                }

                public final void invoke(Object object0) {
                    A.checkNotNullExpressionValue(object0, "it");
                    this.$conflictedHandles.add(object0);
                }
            });
            A.checkNotNullExpressionValue(collection2, "conflictedHandles = Smar…nflictedHandles.add(it) }");
            if(collection2.size() == 1 && t0.isEmpty()) {
                Object object1 = s0.single(collection2);
                A.checkNotNullExpressionValue(object1, "overridableGroup.single()");
                ((t)collection1).add(object1);
            }
            else {
                Object object2 = u.selectMostSpecificMember(collection2, l0);
                A.checkNotNullExpressionValue(object2, "selectMostSpecificMember…roup, descriptorByHandle)");
                b b0 = (b)l0.invoke(object2);
                for(Object object3: collection2) {
                    A.checkNotNullExpressionValue(object3, "it");
                    if(!u.isMoreSpecific(b0, ((b)l0.invoke(object3)))) {
                        t0.add(object3);
                    }
                }
                if(!t0.isEmpty()) {
                    ((AbstractCollection)collection1).addAll(t0);
                }
                ((t)collection1).add(object2);
            }
        }
        return collection1;
    }
}

