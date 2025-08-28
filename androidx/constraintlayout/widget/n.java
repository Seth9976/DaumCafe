package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import m0.g;

public final class n {
    public static final SparseIntArray a;
    public int mAnimateCircleAngleTo;
    public int mAnimateRelativeTo;
    public boolean mApply;
    public int mDrawPath;
    public float mMotionStagger;
    public int mPathMotionArc;
    public float mPathRotate;
    public int mPolarRelativeTo;
    public int mQuantizeInterpolatorID;
    public String mQuantizeInterpolatorString;
    public int mQuantizeInterpolatorType;
    public float mQuantizeMotionPhase;
    public int mQuantizeMotionSteps;
    public String mTransitionEasing;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        n.a = sparseIntArray0;
        sparseIntArray0.append(x.Motion_motionPathRotate, 1);
        sparseIntArray0.append(x.Motion_pathMotionArc, 2);
        sparseIntArray0.append(x.Motion_transitionEasing, 3);
        sparseIntArray0.append(x.Motion_drawPath, 4);
        sparseIntArray0.append(x.Motion_animateRelativeTo, 5);
        sparseIntArray0.append(x.Motion_animateCircleAngleTo, 6);
        sparseIntArray0.append(x.Motion_motionStagger, 7);
        sparseIntArray0.append(x.Motion_quantizeMotionSteps, 8);
        sparseIntArray0.append(x.Motion_quantizeMotionPhase, 9);
        sparseIntArray0.append(x.Motion_quantizeMotionInterpolator, 10);
    }

    public n() {
        super();
        this.mApply = false;
        this.mAnimateRelativeTo = -1;
        this.mAnimateCircleAngleTo = 0;
        this.mTransitionEasing = null;
        this.mPathMotionArc = -1;
        this.mDrawPath = 0;
        this.mMotionStagger = NaNf;
        this.mPolarRelativeTo = -1;
        this.mPathRotate = NaNf;
        this.mQuantizeMotionPhase = NaNf;
        this.mQuantizeMotionSteps = -1;
        this.mQuantizeInterpolatorString = null;
        this.mQuantizeInterpolatorType = -3;
        this.mQuantizeInterpolatorID = -1;
    }

    public final void a(Context context0, AttributeSet attributeSet0) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, x.Motion);
        this.mApply = true;
        int v = typedArray0.getIndexCount();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = typedArray0.getIndex(v1);
            switch(n.a.get(v2)) {
                case 1: {
                    this.mPathRotate = typedArray0.getFloat(v2, this.mPathRotate);
                    break;
                }
                case 2: {
                    this.mPathMotionArc = typedArray0.getInt(v2, this.mPathMotionArc);
                    break;
                }
                case 3: {
                    if(typedArray0.peekValue(v2).type == 3) {
                        this.mTransitionEasing = typedArray0.getString(v2);
                    }
                    else {
                        String[] arr_s = g.NAMED_EASING;
                        this.mTransitionEasing = arr_s[typedArray0.getInteger(v2, 0)];
                    }
                    break;
                }
                case 4: {
                    this.mDrawPath = typedArray0.getInt(v2, 0);
                    break;
                }
                case 5: {
                    this.mAnimateRelativeTo = r.g(typedArray0, v2, this.mAnimateRelativeTo);
                    break;
                }
                case 6: {
                    this.mAnimateCircleAngleTo = typedArray0.getInteger(v2, this.mAnimateCircleAngleTo);
                    break;
                }
                case 7: {
                    this.mMotionStagger = typedArray0.getFloat(v2, this.mMotionStagger);
                    break;
                }
                case 8: {
                    this.mQuantizeMotionSteps = typedArray0.getInteger(v2, this.mQuantizeMotionSteps);
                    break;
                }
                case 9: {
                    this.mQuantizeMotionPhase = typedArray0.getFloat(v2, this.mQuantizeMotionPhase);
                    break;
                }
                case 10: {
                    int v3 = typedArray0.peekValue(v2).type;
                    if(v3 == 1) {
                        int v4 = typedArray0.getResourceId(v2, -1);
                        this.mQuantizeInterpolatorID = v4;
                        if(v4 != -1) {
                            this.mQuantizeInterpolatorType = -2;
                        }
                    }
                    else if(v3 == 3) {
                        String s = typedArray0.getString(v2);
                        this.mQuantizeInterpolatorString = s;
                        if(s.indexOf("/") > 0) {
                            this.mQuantizeInterpolatorID = typedArray0.getResourceId(v2, -1);
                            this.mQuantizeInterpolatorType = -2;
                        }
                        else {
                            this.mQuantizeInterpolatorType = -1;
                        }
                    }
                    else {
                        this.mQuantizeInterpolatorType = typedArray0.getInteger(v2, this.mQuantizeInterpolatorID);
                    }
                }
            }
        }
        typedArray0.recycle();
    }

    public void copyFrom(n n0) {
        this.mApply = n0.mApply;
        this.mAnimateRelativeTo = n0.mAnimateRelativeTo;
        this.mTransitionEasing = n0.mTransitionEasing;
        this.mPathMotionArc = n0.mPathMotionArc;
        this.mDrawPath = n0.mDrawPath;
        this.mPathRotate = n0.mPathRotate;
        this.mMotionStagger = n0.mMotionStagger;
        this.mPolarRelativeTo = n0.mPolarRelativeTo;
    }
}

