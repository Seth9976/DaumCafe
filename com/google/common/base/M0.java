package com.google.common.base;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.regex.Pattern;

public abstract class m0 {
    public static String a(String s, Iterable iterable0) {
        StringBuilder stringBuilder0 = new StringBuilder("Predicates.");
        stringBuilder0.append(s);
        stringBuilder0.append('(');
        boolean z = true;
        for(Object object0: iterable0) {
            if(!z) {
                stringBuilder0.append(',');
            }
            stringBuilder0.append(object0);
            z = false;
        }
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public static k0 alwaysFalse() {
        return Predicates.ObjectPredicate.ALWAYS_FALSE;
    }

    public static k0 alwaysTrue() {
        return Predicates.ObjectPredicate.ALWAYS_TRUE;
    }

    public static k0 and(k0 k00, k0 k01) {
        return new Predicates.AndPredicate(Arrays.asList(new k0[]{((k0)j0.checkNotNull(k00)), ((k0)j0.checkNotNull(k01))}), null);
    }

    public static k0 and(Iterable iterable0) {
        return new Predicates.AndPredicate(m0.b(iterable0), null);
    }

    @SafeVarargs
    public static k0 and(k0[] arr_k0) {
        return new Predicates.AndPredicate(m0.b(Arrays.asList(arr_k0)), null);
    }

    public static ArrayList b(Iterable iterable0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            arrayList0.add(j0.checkNotNull(object0));
        }
        return arrayList0;
    }

    public static k0 compose(k0 k00, Q q0) {
        return new Predicates.CompositionPredicate(k00, q0, null);
    }

    public static k0 contains(Pattern pattern0) {
        return new Predicates.ContainsPatternPredicate(new JdkPattern(pattern0));
    }

    public static k0 containsPattern(String s) {
        return new Predicates.ContainsPatternFromStringPredicate(s);
    }

    public static k0 equalTo(Object object0) {
        return object0 == null ? m0.isNull() : new Predicates.IsEqualToPredicate(object0, null).withNarrowedType();
    }

    public static k0 in(Collection collection0) {
        return new Predicates.InPredicate(collection0, null);
    }

    public static k0 instanceOf(Class class0) {
        return new Predicates.InstanceOfPredicate(class0, null);
    }

    public static k0 isNull() {
        return Predicates.ObjectPredicate.IS_NULL;
    }

    public static k0 not(k0 k00) {
        return new Predicates.NotPredicate(k00);
    }

    public static k0 notNull() {
        return Predicates.ObjectPredicate.NOT_NULL;
    }

    public static k0 or(k0 k00, k0 k01) {
        return new Predicates.OrPredicate(Arrays.asList(new k0[]{((k0)j0.checkNotNull(k00)), ((k0)j0.checkNotNull(k01))}), null);
    }

    public static k0 or(Iterable iterable0) {
        return new Predicates.OrPredicate(m0.b(iterable0), null);
    }

    @SafeVarargs
    public static k0 or(k0[] arr_k0) {
        return new Predicates.OrPredicate(m0.b(Arrays.asList(arr_k0)), null);
    }

    public static k0 subtypeOf(Class class0) {
        return new Predicates.SubtypeOfPredicate(class0, null);
    }
}

