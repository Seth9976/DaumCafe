package com.google.common.primitives;

import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public abstract class c {
    public static final int BYTES = 2;

    public static int a(char[] arr_c, char c, int v, int v1) {
        while(v < v1) {
            if(arr_c[v] == c) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static List asList(char[] arr_c) {
        return arr_c.length == 0 ? Collections.emptyList() : new Chars.CharArrayAsList(arr_c);
    }

    public static char checkedCast(long v) {
        j0.checkArgument(((long)(((char)(((int)v))))) == v, "Out of range: %s", v);
        return (char)(((int)v));
    }

    public static int compare(char c, char c1) {
        return c - c1;
    }

    public static char[] concat(char[][] arr2_c) {
        int v1 = 0;
        for(int v = 0; v < arr2_c.length; ++v) {
            v1 += arr2_c[v].length;
        }
        char[] arr_c = new char[v1];
        int v3 = 0;
        for(int v2 = 0; v2 < arr2_c.length; ++v2) {
            char[] arr_c1 = arr2_c[v2];
            System.arraycopy(arr_c1, 0, arr_c, v3, arr_c1.length);
            v3 += arr_c1.length;
        }
        return arr_c;
    }

    public static char constrainToRange(char c, char c1, char c2) {
        j0.checkArgument(c1 <= c2, "min (%s) must be less than or equal to max (%s)", c1, c2);
        if(c < c1) {
            return c1;
        }
        return c < c2 ? c : c2;
    }

    public static boolean contains(char[] arr_c, char c) {
        for(int v = 0; v < arr_c.length; ++v) {
            if(arr_c[v] == c) {
                return true;
            }
        }
        return false;
    }

    public static char[] ensureCapacity(char[] arr_c, int v, int v1) {
        boolean z = false;
        j0.checkArgument(v >= 0, "Invalid minLength: %s", v);
        if(v1 >= 0) {
            z = true;
        }
        j0.checkArgument(z, "Invalid padding: %s", v1);
        return arr_c.length >= v ? arr_c : Arrays.copyOf(arr_c, v + v1);
    }

    public static char fromByteArray(byte[] arr_b) {
        j0.checkArgument(arr_b.length >= 2, "array too small: %s < %s", arr_b.length, 2);
        return c.fromBytes(arr_b[0], arr_b[1]);
    }

    public static char fromBytes(byte b, byte b1) {
        return (char)(b << 8 | b1 & 0xFF);
    }

    public static int hashCode(char c) {
        return c;
    }

    public static int indexOf(char[] arr_c, char c) {
        return c.a(arr_c, c, 0, arr_c.length);
    }

    public static int indexOf(char[] arr_c, char[] arr_c1) {
        j0.checkNotNull(arr_c, "array");
        j0.checkNotNull(arr_c1, "target");
        if(arr_c1.length == 0) {
            return 0;
        }
        int v = 0;
    label_5:
        while(v < arr_c.length - arr_c1.length + 1) {
            int v1 = 0;
            while(v1 < arr_c1.length) {
                if(arr_c[v + v1] == arr_c1[v1]) {
                    ++v1;
                    continue;
                }
                ++v;
                continue label_5;
            }
            return v;
        }
        return -1;
    }

    public static String join(String s, char[] arr_c) {
        j0.checkNotNull(s);
        if(arr_c.length == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder((arr_c.length - 1) * s.length() + arr_c.length);
        stringBuilder0.append(arr_c[0]);
        for(int v = 1; v < arr_c.length; ++v) {
            stringBuilder0.append(s);
            stringBuilder0.append(arr_c[v]);
        }
        return stringBuilder0.toString();
    }

    public static int lastIndexOf(char[] arr_c, char c) {
        int v = arr_c.length - 1;
        while(v >= 0) {
            if(arr_c[v] != c) {
                --v;
                continue;
            }
            return v;
        }
        return -1;
    }

    public static Comparator lexicographicalComparator() {
        return Chars.LexicographicalComparator.INSTANCE;
    }

    public static char max(char[] arr_c) {
        j0.checkArgument(arr_c.length > 0);
        char c = arr_c[0];
        for(int v = 1; v < arr_c.length; ++v) {
            char c1 = arr_c[v];
            if(c1 > c) {
                c = c1;
            }
        }
        return c;
    }

    public static char min(char[] arr_c) {
        j0.checkArgument(arr_c.length > 0);
        char c = arr_c[0];
        for(int v = 1; v < arr_c.length; ++v) {
            char c1 = arr_c[v];
            if(c1 < c) {
                c = c1;
            }
        }
        return c;
    }

    public static void reverse(char[] arr_c) {
        j0.checkNotNull(arr_c);
        c.reverse(arr_c, 0, arr_c.length);
    }

    public static void reverse(char[] arr_c, int v, int v1) {
        j0.checkNotNull(arr_c);
        j0.checkPositionIndexes(v, v1, arr_c.length);
        for(int v2 = v1 - 1; v < v2; --v2) {
            char c = arr_c[v];
            arr_c[v] = arr_c[v2];
            arr_c[v2] = c;
            ++v;
        }
    }

    public static char saturatedCast(long v) {
        if(v > 0xFFFFL) {
            return '\uFFFF';
        }
        return v >= 0L ? ((char)(((int)v))) : '\u0000';
    }

    public static void sortDescending(char[] arr_c) {
        j0.checkNotNull(arr_c);
        c.sortDescending(arr_c, 0, arr_c.length);
    }

    public static void sortDescending(char[] arr_c, int v, int v1) {
        j0.checkNotNull(arr_c);
        j0.checkPositionIndexes(v, v1, arr_c.length);
        Arrays.sort(arr_c, v, v1);
        c.reverse(arr_c, v, v1);
    }

    public static char[] toArray(Collection collection0) {
        if(collection0 instanceof Chars.CharArrayAsList) {
            return ((Chars.CharArrayAsList)collection0).toCharArray();
        }
        Object[] arr_object = collection0.toArray();
        char[] arr_c = new char[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_c[v] = ((Character)j0.checkNotNull(arr_object[v])).charValue();
        }
        return arr_c;
    }

    public static byte[] toByteArray(char c) {
        return new byte[]{((byte)(c >> 8)), ((byte)c)};
    }
}

