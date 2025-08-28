package com.daimajia.swipe;

public abstract class b {
    public static final int[] a;

    static {
        int[] arr_v = new int[DragEdge.values().length];
        b.a = arr_v;
        try {
            arr_v[DragEdge.Top.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[DragEdge.Bottom.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[DragEdge.Left.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[DragEdge.Right.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

