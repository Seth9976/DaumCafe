package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.x;

public abstract class o {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        o.a = sparseIntArray0;
        sparseIntArray0.append(x.KeyTrigger_framePosition, 8);
        sparseIntArray0.append(x.KeyTrigger_onCross, 4);
        sparseIntArray0.append(x.KeyTrigger_onNegativeCross, 1);
        sparseIntArray0.append(x.KeyTrigger_onPositiveCross, 2);
        sparseIntArray0.append(x.KeyTrigger_motionTarget, 7);
        sparseIntArray0.append(x.KeyTrigger_triggerId, 6);
        sparseIntArray0.append(x.KeyTrigger_triggerSlack, 5);
        sparseIntArray0.append(x.KeyTrigger_motion_triggerOnCollision, 9);
        sparseIntArray0.append(x.KeyTrigger_motion_postLayoutCollision, 10);
        sparseIntArray0.append(x.KeyTrigger_triggerReceiver, 11);
        sparseIntArray0.append(x.KeyTrigger_viewTransitionOnCross, 12);
        sparseIntArray0.append(x.KeyTrigger_viewTransitionOnNegativeCross, 13);
        sparseIntArray0.append(x.KeyTrigger_viewTransitionOnPositiveCross, 14);
    }

    public static void read(p p0, TypedArray typedArray0, Context context0) {
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            SparseIntArray sparseIntArray0 = o.a;
            switch(sparseIntArray0.get(v2)) {
                case 1: {
                    p0.o = typedArray0.getString(v2);
                    break;
                }
                case 2: {
                    p0.p = typedArray0.getString(v2);
                    break;
                }
                case 4: {
                    p0.m = typedArray0.getString(v2);
                    break;
                }
                case 5: {
                    p0.f = typedArray0.getFloat(v2, p0.f);
                    break;
                }
                case 6: {
                    p0.q = typedArray0.getResourceId(v2, p0.q);
                    break;
                }
                case 7: {
                    if(H.IS_IN_EDIT_MODE) {
                        int v3 = typedArray0.getResourceId(v2, p0.b);
                        p0.b = v3;
                        if(v3 == -1) {
                            p0.c = typedArray0.getString(v2);
                        }
                    }
                    else if(typedArray0.peekValue(v2).type == 3) {
                        p0.c = typedArray0.getString(v2);
                    }
                    else {
                        p0.b = typedArray0.getResourceId(v2, p0.b);
                    }
                    break;
                }
                case 8: {
                    int v4 = typedArray0.getInteger(v2, p0.a);
                    p0.a = v4;
                    p0.w = (((float)v4) + 0.5f) / 100.0f;
                    break;
                }
                case 9: {
                    p0.r = typedArray0.getResourceId(v2, p0.r);
                    break;
                }
                case 10: {
                    p0.y = typedArray0.getBoolean(v2, p0.y);
                    break;
                }
                case 11: {
                    p0.n = typedArray0.getResourceId(v2, p0.n);
                    break;
                }
                case 12: {
                    p0.i = typedArray0.getResourceId(v2, p0.i);
                    break;
                }
                case 13: {
                    p0.g = typedArray0.getResourceId(v2, p0.g);
                    break;
                }
                case 14: {
                    p0.h = typedArray0.getResourceId(v2, p0.h);
                    break;
                }
                default: {
                    Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(v2) + "   " + sparseIntArray0.get(v2));
                }
            }
        }
    }
}

