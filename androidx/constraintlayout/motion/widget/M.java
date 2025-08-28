package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.x;

public abstract class m {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        m.a = sparseIntArray0;
        sparseIntArray0.append(x.KeyTimeCycle_android_alpha, 1);
        sparseIntArray0.append(x.KeyTimeCycle_android_elevation, 2);
        sparseIntArray0.append(x.KeyTimeCycle_android_rotation, 4);
        sparseIntArray0.append(x.KeyTimeCycle_android_rotationX, 5);
        sparseIntArray0.append(x.KeyTimeCycle_android_rotationY, 6);
        sparseIntArray0.append(x.KeyTimeCycle_android_scaleX, 7);
        sparseIntArray0.append(x.KeyTimeCycle_transitionPathRotate, 8);
        sparseIntArray0.append(x.KeyTimeCycle_transitionEasing, 9);
        sparseIntArray0.append(x.KeyTimeCycle_motionTarget, 10);
        sparseIntArray0.append(x.KeyTimeCycle_framePosition, 12);
        sparseIntArray0.append(x.KeyTimeCycle_curveFit, 13);
        sparseIntArray0.append(x.KeyTimeCycle_android_scaleY, 14);
        sparseIntArray0.append(x.KeyTimeCycle_android_translationX, 15);
        sparseIntArray0.append(x.KeyTimeCycle_android_translationY, 16);
        sparseIntArray0.append(x.KeyTimeCycle_android_translationZ, 17);
        sparseIntArray0.append(x.KeyTimeCycle_motionProgress, 18);
        sparseIntArray0.append(x.KeyTimeCycle_wavePeriod, 20);
        sparseIntArray0.append(x.KeyTimeCycle_waveOffset, 21);
        sparseIntArray0.append(x.KeyTimeCycle_waveShape, 19);
    }

    public static void read(n n0, TypedArray typedArray0) {
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            SparseIntArray sparseIntArray0 = m.a;
            switch(sparseIntArray0.get(v2)) {
                case 1: {
                    n0.g = typedArray0.getFloat(v2, n0.g);
                    break;
                }
                case 2: {
                    n0.h = typedArray0.getDimension(v2, n0.h);
                    break;
                }
                case 4: {
                    n0.i = typedArray0.getFloat(v2, n0.i);
                    break;
                }
                case 5: {
                    n0.j = typedArray0.getFloat(v2, n0.j);
                    break;
                }
                case 6: {
                    n0.k = typedArray0.getFloat(v2, n0.k);
                    break;
                }
                case 7: {
                    n0.m = typedArray0.getFloat(v2, n0.m);
                    break;
                }
                case 8: {
                    n0.l = typedArray0.getFloat(v2, n0.l);
                    break;
                }
                case 9: {
                    typedArray0.getString(v2);
                    n0.getClass();
                    break;
                }
                case 10: {
                    if(H.IS_IN_EDIT_MODE) {
                        int v3 = typedArray0.getResourceId(v2, n0.b);
                        n0.b = v3;
                        if(v3 == -1) {
                            n0.c = typedArray0.getString(v2);
                        }
                    }
                    else if(typedArray0.peekValue(v2).type == 3) {
                        n0.c = typedArray0.getString(v2);
                    }
                    else {
                        n0.b = typedArray0.getResourceId(v2, n0.b);
                    }
                    break;
                }
                case 12: {
                    n0.a = typedArray0.getInt(v2, n0.a);
                    break;
                }
                case 13: {
                    n0.f = typedArray0.getInteger(v2, n0.f);
                    break;
                }
                case 14: {
                    n0.n = typedArray0.getFloat(v2, n0.n);
                    break;
                }
                case 15: {
                    n0.o = typedArray0.getDimension(v2, n0.o);
                    break;
                }
                case 16: {
                    n0.p = typedArray0.getDimension(v2, n0.p);
                    break;
                }
                case 17: {
                    n0.q = typedArray0.getDimension(v2, n0.q);
                    break;
                }
                case 18: {
                    n0.r = typedArray0.getFloat(v2, n0.r);
                    break;
                }
                case 19: {
                    if(typedArray0.peekValue(v2).type == 3) {
                        typedArray0.getString(v2);
                        n0.getClass();
                        n0.s = 7;
                    }
                    else {
                        n0.s = typedArray0.getInt(v2, n0.s);
                    }
                    break;
                }
                case 20: {
                    n0.t = typedArray0.getFloat(v2, n0.t);
                    break;
                }
                case 21: {
                    n0.u = typedArray0.peekValue(v2).type == 5 ? typedArray0.getDimension(v2, n0.u) : typedArray0.getFloat(v2, n0.u);
                    break;
                }
                default: {
                    Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
    }
}

