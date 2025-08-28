package kotlin;

import V7.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class x implements a, Collection {
    public final byte[] b;

    public x(byte[] arr_b) {
        super();
        this.b = arr_b;
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add-7apg3OU(byte b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static final x box-impl(byte[] arr_b) {
        return new x(arr_b);
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static byte[] constructor-impl(int v) {
        return x.constructor-impl(new byte[v]);
    }

    public static byte[] constructor-impl(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "storage");
        return arr_b;
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof v ? this.contains-7apg3OU(((v)object0).unbox-impl()) : false;
    }

    public static boolean contains-7apg3OU(byte[] arr_b, byte b) {
        return b0.contains(arr_b, b);
    }

    public boolean contains-7apg3OU(byte b) {
        return x.contains-7apg3OU(this.b, b);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return x.containsAll-impl(this.b, collection0);
    }

    public static boolean containsAll-impl(byte[] arr_b, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(!collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!(object0 instanceof v) || !b0.contains(arr_b, ((v)object0).unbox-impl())) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override
    public boolean equals(Object object0) {
        return x.equals-impl(this.b, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(byte[] arr_b, Object object0) {
        return object0 instanceof x ? A.areEqual(arr_b, ((x)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(byte[] arr_b, byte[] arr_b1) {
        return A.areEqual(arr_b, arr_b1);
    }

    public static final byte get-w2LRezQ(byte[] arr_b, int v) {
        return v.constructor-impl(arr_b[v]);
    }

    public int getSize() {
        return x.getSize-impl(this.b);
    }

    public static int getSize-impl(byte[] arr_b) {
        return arr_b.length;
    }

    public static void getStorage$annotations() {
    }

    @Override
    public int hashCode() {
        return x.hashCode-impl(this.b);
    }

    public static int hashCode-impl(byte[] arr_b) {
        return Arrays.hashCode(arr_b);
    }

    @Override
    public boolean isEmpty() {
        return x.isEmpty-impl(this.b);
    }

    public static boolean isEmpty-impl(byte[] arr_b) {
        return arr_b.length == 0;
    }

    @Override
    public Iterator iterator() {
        return x.iterator-impl(this.b);
    }

    public static Iterator iterator-impl(byte[] arr_b) {
        return new w(arr_b);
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
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static final void set-VurrAj0(byte[] arr_b, int v, byte b) {
        arr_b[v] = b;
    }

    @Override
    public int size() {
        return this.getSize();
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

    @Override
    public String toString() {
        return x.toString-impl(this.b);
    }

    public static String toString-impl(byte[] arr_b) {
        return "UByteArray(storage=" + Arrays.toString(arr_b) + ')';
    }

    public final byte[] unbox-impl() {
        return this.b;
    }
}

