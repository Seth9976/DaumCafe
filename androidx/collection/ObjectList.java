package androidx.collection;

import U7.l;
import U7.p;
import Z7.B;
import Z7.q;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class ObjectList {
    public int _size;
    public Object[] content;

    public ObjectList(int v, s s0) {
        super();
        this.content = v == 0 ? s0.access$getEmptyArray$p() : new Object[v];
    }

    public final boolean any() {
        return this.isNotEmpty();
    }

    public final boolean any(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public abstract List asList();

    public final boolean contains(Object object0) {
        return this.indexOf(object0) >= 0;
    }

    public final boolean containsAll(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        Object[] arr_object = objectList0.content;
        int v = objectList0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            if(!this.contains(arr_object[v1])) {
                return false;
            }
        }
        return true;
    }

    public final boolean containsAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        for(Object object0: iterable0) {
            if(!this.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final boolean containsAll(List list0) {
        A.checkNotNullParameter(list0, "elements");
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!this.contains(list0.get(v1))) {
                return false;
            }
        }
        return true;
    }

    public final boolean containsAll(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        for(int v = 0; v < arr_object.length; ++v) {
            if(!this.contains(arr_object[v])) {
                return false;
            }
        }
        return true;
    }

    public final int count() {
        return this._size;
    }

    public final int count(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        int v = this._size;
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                ++v2;
            }
        }
        return v2;
    }

    public final Object elementAt(int v) {
        if(v >= 0 && v < this._size) {
            return this.content[v];
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size - 1);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final Object elementAtOrElse(int v, l l0) {
        A.checkNotNullParameter(l0, "defaultValue");
        return v < 0 || v >= this._size ? l0.invoke(v) : this.content[v];
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 instanceof ObjectList) {
            int v = this._size;
            if(((ObjectList)object0)._size == v) {
                Object[] arr_object = this.content;
                Object[] arr_object1 = ((ObjectList)object0).content;
                q q0 = B.until(0, v);
                int v1 = q0.getFirst();
                int v2 = q0.getLast();
                if(v1 <= v2) {
                    while(true) {
                        if(!A.areEqual(arr_object[v1], arr_object1[v1])) {
                            return false;
                        }
                        if(v1 == v2) {
                            break;
                        }
                        ++v1;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final Object first() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return this.content[0];
    }

    public final Object first(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
        }
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    // 去混淆评级： 低(20)
    public final Object firstOrNull() {
        return this.isEmpty() ? null : this.get(0);
    }

    public final Object firstOrNull(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
        }
        return null;
    }

    public final Object fold(Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            object0 = p0.invoke(object0, arr_object[v1]);
        }
        return object0;
    }

    public final Object foldIndexed(Object object0, U7.q q0) {
        A.checkNotNullParameter(q0, "operation");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            object0 = q0.invoke(v1, object0, arr_object[v1]);
        }
        return object0;
    }

    public final Object foldRight(Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            object0 = p0.invoke(arr_object[v], object0);
        }
        return object0;
    }

    public final Object foldRightIndexed(Object object0, U7.q q0) {
        A.checkNotNullParameter(q0, "operation");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            object0 = q0.invoke(v, arr_object[v], object0);
        }
        return object0;
    }

    public final void forEach(l l0) {
        A.checkNotNullParameter(l0, "block");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            l0.invoke(arr_object[v1]);
        }
    }

    public final void forEachIndexed(p p0) {
        A.checkNotNullParameter(p0, "block");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            p0.invoke(v1, arr_object[v1]);
        }
    }

    public final void forEachReversed(l l0) {
        A.checkNotNullParameter(l0, "block");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            l0.invoke(arr_object[v]);
        }
    }

    public final void forEachReversedIndexed(p p0) {
        A.checkNotNullParameter(p0, "block");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            p0.invoke(v, arr_object[v]);
        }
    }

    public final Object get(int v) {
        if(v >= 0 && v < this._size) {
            return this.content[v];
        }
        StringBuilder stringBuilder0 = d.f(v, "Index ", " must be in 0..");
        stringBuilder0.append(this._size - 1);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static void getContent$annotations() {
    }

    public final q getIndices() {
        return B.until(0, this._size);
    }

    public final int getLastIndex() {
        return this._size - 1;
    }

    public final int getSize() {
        return this._size;
    }

    public static void get_size$annotations() {
    }

    @Override
    public int hashCode() {
        Object[] arr_object = this.content;
        int v = this._size;
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            v2 += (object0 == null ? 0 : object0.hashCode()) * 0x1F;
        }
        return v2;
    }

    public final int indexOf(Object object0) {
        int v = 0;
        if(object0 == null) {
            Object[] arr_object = this.content;
            int v1 = this._size;
            while(v < v1) {
                if(arr_object[v] == null) {
                    return v;
                }
                ++v;
            }
            return -1;
        }
        Object[] arr_object1 = this.content;
        int v2 = this._size;
        while(v < v2) {
            if(object0.equals(arr_object1[v])) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public final int indexOfFirst(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        int v = this._size;
        for(int v1 = 0; v1 < v; ++v1) {
            if(((Boolean)l0.invoke(arr_object[v1])).booleanValue()) {
                return v1;
            }
        }
        return -1;
    }

    public final int indexOfLast(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return v;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this._size == 0;
    }

    public final boolean isNotEmpty() {
        return this._size != 0;
    }

    public final String joinToString() {
        return ObjectList.joinToString$default(this, null, null, null, 0, null, null, 0x3F, null);
    }

    public final String joinToString(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "separator");
        return ObjectList.joinToString$default(this, charSequence0, null, null, 0, null, null, 62, null);
    }

    public final String joinToString(CharSequence charSequence0, CharSequence charSequence1) {
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        return ObjectList.joinToString$default(this, charSequence0, charSequence1, null, 0, null, null, 60, null);
    }

    public final String joinToString(CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2) {
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        return ObjectList.joinToString$default(this, charSequence0, charSequence1, charSequence2, 0, null, null, 56, null);
    }

    public final String joinToString(CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v) {
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        return ObjectList.joinToString$default(this, charSequence0, charSequence1, charSequence2, v, null, null, 0x30, null);
    }

    public final String joinToString(CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3) {
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        return ObjectList.joinToString$default(this, charSequence0, charSequence1, charSequence2, v, charSequence3, null, 0x20, null);
    }

    public final String joinToString(CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0) {
        A.checkNotNullParameter(charSequence0, "separator");
        A.checkNotNullParameter(charSequence1, "prefix");
        A.checkNotNullParameter(charSequence2, "postfix");
        A.checkNotNullParameter(charSequence3, "truncated");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(charSequence1);
        Object[] arr_object = this.content;
        int v1 = this._size;
        for(int v2 = 0; true; ++v2) {
            if(v2 >= v1) {
                stringBuilder0.append(charSequence2);
                break;
            }
            Object object0 = arr_object[v2];
            if(v2 == v) {
                stringBuilder0.append(charSequence3);
                break;
            }
            if(v2 != 0) {
                stringBuilder0.append(charSequence0);
            }
            if(l0 == null) {
                stringBuilder0.append(object0);
            }
            else {
                stringBuilder0.append(((CharSequence)l0.invoke(object0)));
            }
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public static String joinToString$default(ObjectList objectList0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, int v, CharSequence charSequence3, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if((v1 & 1) != 0) {
            charSequence0 = ", ";
        }
        CharSequence charSequence4 = "";
        CharSequence charSequence5 = (v1 & 2) == 0 ? charSequence1 : "";
        if((v1 & 4) == 0) {
            charSequence4 = charSequence2;
        }
        if((v1 & 8) != 0) {
            v = -1;
        }
        if((v1 & 16) != 0) {
            charSequence3 = "...";
        }
        if((v1 & 0x20) != 0) {
            l0 = null;
        }
        return objectList0.joinToString(charSequence0, charSequence5, charSequence4, v, charSequence3, l0);
    }

    public final Object last() {
        if(this.isEmpty()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return this.content[this._size - 1];
    }

    public final Object last(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
        }
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    public final int lastIndexOf(Object object0) {
        if(object0 == null) {
            Object[] arr_object = this.content;
            for(int v = this._size - 1; -1 < v; --v) {
                if(arr_object[v] == null) {
                    return v;
                }
            }
            return -1;
        }
        Object[] arr_object1 = this.content;
        for(int v1 = this._size - 1; -1 < v1; --v1) {
            if(object0.equals(arr_object1[v1])) {
                return v1;
            }
        }
        return -1;
    }

    // 去混淆评级： 低(20)
    public final Object lastOrNull() {
        return this.isEmpty() ? null : this.content[this._size - 1];
    }

    public final Object lastOrNull(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            Object object0 = arr_object[v];
            if(((Boolean)l0.invoke(object0)).booleanValue()) {
                return object0;
            }
        }
        return null;
    }

    public final boolean none() {
        return this.isEmpty();
    }

    public final boolean reversedAny(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.content;
        for(int v = this._size - 1; -1 < v; --v) {
            if(((Boolean)l0.invoke(arr_object[v])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return ObjectList.joinToString$default(this, null, "[", "]", 0, null, new l() {
            {
                ObjectList.this = objectList0;
                super(1);
            }

            public final CharSequence invoke(Object object0) {
                return object0 == ObjectList.this ? "(this)" : String.valueOf(object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }, 25, null);
    }
}

