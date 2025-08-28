package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.x;

public abstract class e {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        e.a = sparseIntArray0;
        sparseIntArray0.append(x.KeyAttribute_android_alpha, 1);
        sparseIntArray0.append(x.KeyAttribute_android_elevation, 2);
        sparseIntArray0.append(x.KeyAttribute_android_rotation, 4);
        sparseIntArray0.append(x.KeyAttribute_android_rotationX, 5);
        sparseIntArray0.append(x.KeyAttribute_android_rotationY, 6);
        sparseIntArray0.append(x.KeyAttribute_android_transformPivotX, 19);
        sparseIntArray0.append(x.KeyAttribute_android_transformPivotY, 20);
        sparseIntArray0.append(x.KeyAttribute_android_scaleX, 7);
        sparseIntArray0.append(x.KeyAttribute_transitionPathRotate, 8);
        sparseIntArray0.append(x.KeyAttribute_transitionEasing, 9);
        sparseIntArray0.append(x.KeyAttribute_motionTarget, 10);
        sparseIntArray0.append(x.KeyAttribute_framePosition, 12);
        sparseIntArray0.append(x.KeyAttribute_curveFit, 13);
        sparseIntArray0.append(x.KeyAttribute_android_scaleY, 14);
        sparseIntArray0.append(x.KeyAttribute_android_translationX, 15);
        sparseIntArray0.append(x.KeyAttribute_android_translationY, 16);
        sparseIntArray0.append(x.KeyAttribute_android_translationZ, 17);
        sparseIntArray0.append(x.KeyAttribute_motionProgress, 18);
    }

    public static void read(f f0, TypedArray typedArray0) {
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            SparseIntArray sparseIntArray0 = e.a;
            switch(sparseIntArray0.get(v2)) {
                case 1: {
                    f0.g = typedArray0.getFloat(v2, f0.g);
                    break;
                }
                case 2: {
                    f0.h = typedArray0.getDimension(v2, f0.h);
                    break;
                }
                case 4: {
                    f0.i = typedArray0.getFloat(v2, f0.i);
                    break;
                }
                case 5: {
                    f0.j = typedArray0.getFloat(v2, f0.j);
                    break;
                }
                case 6: {
                    f0.k = typedArray0.getFloat(v2, f0.k);
                    break;
                }
                case 7: {
                    f0.o = typedArray0.getFloat(v2, f0.o);
                    break;
                }
                case 8: {
                    f0.n = typedArray0.getFloat(v2, f0.n);
                    break;
                }
                case 9: {
                    typedArray0.getString(v2);
                    f0.getClass();
                    break;
                }
                case 10: {
                    if(H.IS_IN_EDIT_MODE) {
                        int v3 = typedArray0.getResourceId(v2, f0.b);
                        f0.b = v3;
                        if(v3 == -1) {
                            f0.c = typedArray0.getString(v2);
                        }
                    }
                    else if(typedArray0.peekValue(v2).type == 3) {
                        f0.c = typedArray0.getString(v2);
                    }
                    else {
                        f0.b = typedArray0.getResourceId(v2, f0.b);
                    }
                    break;
                }
                case 12: {
                    f0.a = typedArray0.getInt(v2, f0.a);
                    break;
                }
                case 13: {
                    f0.f = typedArray0.getInteger(v2, f0.f);
                    break;
                }
                case 14: {
                    f0.p = typedArray0.getFloat(v2, f0.p);
                    break;
                }
                case 15: {
                    f0.q = typedArray0.getDimension(v2, f0.q);
                    break;
                }
                case 16: {
                    f0.r = typedArray0.getDimension(v2, f0.r);
                    break;
                }
                case 17: {
                    f0.s = typedArray0.getDimension(v2, f0.s);
                    break;
                }
                case 18: {
                    f0.t = typedArray0.getFloat(v2, f0.t);
                    break;
                }
                case 19: {
                    f0.l = typedArray0.getDimension(v2, f0.l);
                    break;
                }
                case 20: {
                    f0.m = typedArray0.getDimension(v2, f0.m);
                    break;
                }
                default: {
                    Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
    }
}

