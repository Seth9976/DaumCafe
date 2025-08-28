package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class h7 {
    public final int a;
    public final Comparator b;
    public final Object[] c;
    public int d;
    public Object e;

    public h7(Comparator comparator0, int v) {
        super();
        this.b = (Comparator)j0.checkNotNull(comparator0, "comparator");
        this.a = v;
        boolean z = true;
        j0.checkArgument(v >= 0, "k (%s) must be >= 0", v);
        if(v > 0x3FFFFFFF) {
            z = false;
        }
        j0.checkArgument(z, "k (%s) must be <= Integer.MAX_VALUE / 2", v);
        this.c = new Object[d.checkedMultiply(v, 2)];
        this.d = 0;
        this.e = null;
    }

    public static h7 greatest(int v) {
        return h7.greatest(v, H5.natural());
    }

    public static h7 greatest(int v, Comparator comparator0) {
        return new h7(H5.from(comparator0).reverse(), v);
    }

    public static h7 least(int v) {
        return h7.least(v, H5.natural());
    }

    public static h7 least(int v, Comparator comparator0) {
        return new h7(comparator0, v);
    }

    public void offer(Object object0) {
        int v = this.a;
        if(v == 0) {
            return;
        }
        int v1 = this.d;
        int v2 = 0;
        Object[] arr_object = this.c;
        if(v1 == 0) {
            arr_object[0] = object0;
            this.e = object0;
            this.d = 1;
            return;
        }
        Comparator comparator0 = this.b;
        if(v1 < v) {
            this.d = v1 + 1;
            arr_object[v1] = object0;
            if(comparator0.compare(object0, this.e) > 0) {
                this.e = object0;
            }
        }
        else if(comparator0.compare(object0, this.e) < 0) {
            int v3 = this.d;
            this.d = v3 + 1;
            arr_object[v3] = object0;
            if(v3 + 1 == v * 2) {
                int v4 = v * 2 - 1;
                int v5 = d.log2(v4, RoundingMode.CEILING);
                int v6 = 0;
                int v7 = 0;
                while(v2 < v4) {
                    int v8 = v2 + v4 + 1 >>> 1;
                    Object object1 = arr_object[v8];
                    arr_object[v8] = arr_object[v4];
                    int v9 = v2;
                    int v10 = v9;
                    while(v9 < v4) {
                        if(comparator0.compare(arr_object[v9], object1) < 0) {
                            Object object2 = arr_object[v10];
                            arr_object[v10] = arr_object[v9];
                            arr_object[v9] = object2;
                            ++v10;
                        }
                        ++v9;
                    }
                    arr_object[v4] = arr_object[v10];
                    arr_object[v10] = object1;
                    if(v10 > v) {
                        v4 = v10 - 1;
                        goto label_49;
                    }
                    else if(v10 < v) {
                        v2 = Math.max(v10, v2 + 1);
                        v7 = v10;
                    label_49:
                        ++v6;
                        if(v6 >= v5 * 3) {
                            Arrays.sort(arr_object, v2, v4 + 1, comparator0);
                            break;
                        }
                        else {
                            if(false) {
                                break;
                            }
                            continue;
                        }
                    }
                    else {
                        break;
                    }
                    goto label_57;
                }
                this.d = v;
                this.e = arr_object[v7];
                int v11 = v7 + 1;
            label_57:
                while(v11 < v) {
                    if(comparator0.compare(arr_object[v11], this.e) > 0) {
                        this.e = arr_object[v11];
                    }
                    ++v11;
                }
            }
        }
    }

    public void offerAll(Iterable iterable0) {
        this.offerAll(iterable0.iterator());
    }

    public void offerAll(Iterator iterator0) {
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.offer(object0);
        }
    }

    public List topK() {
        Object[] arr_object = this.c;
        Arrays.sort(arr_object, 0, this.d, this.b);
        int v = this.a;
        if(this.d > v) {
            Arrays.fill(arr_object, v, arr_object.length, null);
            this.d = v;
            this.e = arr_object[v - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(arr_object, this.d)));
    }
}

