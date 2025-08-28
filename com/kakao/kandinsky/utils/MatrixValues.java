package com.kakao.kandinsky.utils;

import D8.a;
import D8.e;
import D8.l;
import android.graphics.Matrix;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u001E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087@\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001>B\u0017\u0012\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\n\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0002H\u0096\u0003\u00A2\u0006\u0004\b\b\u0010\tJ\u001E\u0010\u000F\u001A\u00020\u00072\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00020\u000BH\u0096\u0001\u00A2\u0006\u0004\b\r\u0010\u000EJ\u0018\u0010\u0014\u001A\u00020\u00022\u0006\u0010\u0011\u001A\u00020\u0010H\u0096\u0003\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001A\u00020\u00102\u0006\u0010\u0006\u001A\u00020\u0002H\u0096\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u001A\u001A\u00020\u0007H\u0096\u0001\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00020\u001BH\u0096\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0018\u0010 \u001A\u00020\u00102\u0006\u0010\u0006\u001A\u00020\u0002H\u0096\u0001\u00A2\u0006\u0004\b\u001F\u0010\u0016J\u0016\u0010$\u001A\b\u0012\u0004\u0012\u00020\u00020!H\u0096\u0001\u00A2\u0006\u0004\b\"\u0010#J\u001E\u0010$\u001A\b\u0012\u0004\u0012\u00020\u00020!2\u0006\u0010\u0011\u001A\u00020\u0010H\u0096\u0001\u00A2\u0006\u0004\b\"\u0010%J&\u0010*\u001A\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010&\u001A\u00020\u00102\u0006\u0010\'\u001A\u00020\u0010H\u0096\u0001\u00A2\u0006\u0004\b(\u0010)J\r\u0010.\u001A\u00020+\u00A2\u0006\u0004\b,\u0010-J\u0010\u00102\u001A\u00020/H\u00D6\u0001\u00A2\u0006\u0004\b0\u00101J\u0010\u00105\u001A\u00020\u0010H\u00D6\u0001\u00A2\u0006\u0004\b3\u00104J\u001A\u0010:\u001A\u00020\u00072\b\u00107\u001A\u0004\u0018\u000106H\u00D6\u0003\u00A2\u0006\u0004\b8\u00109R\u001A\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010=\u001A\u00020\u00108\u0016X\u0096\u0005\u00A2\u0006\u0006\u001A\u0004\b<\u00104\u0088\u0001\u0003\u0092\u0001\b\u0012\u0004\u0012\u00020\u00020\u0001\u00A8\u0006?"}, d2 = {"Lcom/kakao/kandinsky/utils/MatrixValues;", "LD8/e;", "", "values", "constructor-impl", "(LD8/e;)LD8/e;", "element", "", "contains-impl", "(LD8/e;F)Z", "contains", "", "elements", "containsAll-impl", "(LD8/e;Ljava/util/Collection;)Z", "containsAll", "", "index", "get-impl", "(LD8/e;I)Ljava/lang/Float;", "get", "indexOf-impl", "(LD8/e;F)I", "indexOf", "isEmpty-impl", "(LD8/e;)Z", "isEmpty", "", "iterator-impl", "(LD8/e;)Ljava/util/Iterator;", "iterator", "lastIndexOf-impl", "lastIndexOf", "", "listIterator-impl", "(LD8/e;)Ljava/util/ListIterator;", "listIterator", "(LD8/e;I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList-impl", "(LD8/e;II)LD8/e;", "subList", "Landroid/graphics/Matrix;", "toMatrix-impl", "(LD8/e;)Landroid/graphics/Matrix;", "toMatrix", "", "toString-impl", "(LD8/e;)Ljava/lang/String;", "toString", "hashCode-impl", "(LD8/e;)I", "hashCode", "", "other", "equals-impl", "(LD8/e;Ljava/lang/Object;)Z", "equals", "LD8/e;", "getSize-impl", "size", "Companion", "utils_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MatrixValues implements e {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001D\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001A\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/kakao/kandinsky/utils/MatrixValues$Companion;", "", "<init>", "()V", "LD8/l;", "", "IDENTITY_MATRIX_VALUES", "LD8/l;", "getIDENTITY_MATRIX_VALUES", "()LD8/l;", "utils_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final l getIDENTITY_MATRIX_VALUES() {
            return MatrixValues.IDENTITY_MATRIX_VALUES;
        }
    }

    public static final Companion Companion;
    private static final l IDENTITY_MATRIX_VALUES;
    private final e values;

    static {
        MatrixValues.Companion = new Companion(null);
        Matrix matrix0 = new Matrix();
        float[] arr_f = new float[9];
        matrix0.getValues(arr_f);
        MatrixValues.IDENTITY_MATRIX_VALUES = a.toPersistentList(b0.toList(arr_f));
    }

    private MatrixValues(e e0) {
        super();
        this.values = e0;
    }

    public void add(int v, float f) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(float f) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static final MatrixValues box-impl(e e0) {
        return new MatrixValues(e0);
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static e constructor-impl(e e0) {
        A.checkNotNullParameter(e0, "values");
        if(e0.size() != 9) {
            throw new IllegalArgumentException("MatrixValues must have 9 elements");
        }
        return e0;
    }

    public static e constructor-impl$default(e e0, int v, s s0) {
        if((v & 1) != 0) {
            e0 = MatrixValues.IDENTITY_MATRIX_VALUES;
        }
        return MatrixValues.constructor-impl(e0);
    }

    public boolean contains(float f) {
        return MatrixValues.contains-impl(this.values, f);
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof Float ? this.contains(((Number)object0).floatValue()) : false;
    }

    public static boolean contains-impl(e e0, float f) {
        return e0.contains(f);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return MatrixValues.containsAll-impl(this.values, collection0);
    }

    public static boolean containsAll-impl(e e0, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return e0.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        return MatrixValues.equals-impl(this.values, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(e e0, Object object0) {
        return object0 instanceof MatrixValues ? A.areEqual(e0, ((MatrixValues)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(e e0, e e1) {
        return A.areEqual(e0, e1);
    }

    public Float get(int v) {
        return MatrixValues.get-impl(this.values, v);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public static Float get-impl(e e0, int v) {
        return (Float)e0.get(v);
    }

    public int getSize() {
        return MatrixValues.getSize-impl(this.values);
    }

    public static int getSize-impl(e e0) {
        return e0.size();
    }

    @Override
    public int hashCode() {
        return MatrixValues.hashCode-impl(this.values);
    }

    public static int hashCode-impl(e e0) {
        return e0.hashCode();
    }

    public int indexOf(float f) {
        return MatrixValues.indexOf-impl(this.values, f);
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof Float ? this.indexOf(((Number)object0).floatValue()) : -1;
    }

    public static int indexOf-impl(e e0, float f) {
        return e0.indexOf(f);
    }

    @Override
    public boolean isEmpty() {
        return MatrixValues.isEmpty-impl(this.values);
    }

    public static boolean isEmpty-impl(e e0) {
        return e0.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return MatrixValues.iterator-impl(this.values);
    }

    public static Iterator iterator-impl(e e0) {
        return e0.iterator();
    }

    public int lastIndexOf(float f) {
        return MatrixValues.lastIndexOf-impl(this.values, f);
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof Float ? this.lastIndexOf(((Number)object0).floatValue()) : -1;
    }

    public static int lastIndexOf-impl(e e0, float f) {
        return e0.lastIndexOf(f);
    }

    @Override
    public ListIterator listIterator() {
        return MatrixValues.listIterator-impl(this.values);
    }

    @Override
    public ListIterator listIterator(int v) {
        return MatrixValues.listIterator-impl(this.values, v);
    }

    public static ListIterator listIterator-impl(e e0) {
        return e0.listIterator();
    }

    public static ListIterator listIterator-impl(e e0, int v) {
        return e0.listIterator(v);
    }

    public float remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void replaceAll(UnaryOperator unaryOperator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Float set(int v, float f) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object set(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public int size() {
        return this.getSize();
    }

    @Override
    public void sort(Comparator comparator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override  // D8.e
    public e subList(int v, int v1) {
        return MatrixValues.subList-impl(this.values, v, v1);
    }

    @Override
    public List subList(int v, int v1) {
        return this.subList(v, v1);
    }

    public static e subList-impl(e e0, int v, int v1) {
        return e0.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return r.toArray(this, arr_object);
    }

    public static final Matrix toMatrix-impl(e e0) {
        Matrix matrix0 = new Matrix();
        matrix0.setValues(s0.toFloatArray(MatrixValues.box-impl(e0)));
        return matrix0;
    }

    @Override
    public String toString() {
        return "MatrixValues(values=" + this.values + ")";
    }

    public static String toString-impl(e e0) [...] // Inlined contents

    public final e unbox-impl() {
        return this.values;
    }
}

