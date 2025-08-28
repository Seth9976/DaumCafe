package androidx.constraintlayout.motion.widget;

import android.util.SparseIntArray;
import androidx.constraintlayout.widget.x;

public abstract class j {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray0 = new SparseIntArray();
        j.a = sparseIntArray0;
        sparseIntArray0.append(x.KeyPosition_motionTarget, 1);
        sparseIntArray0.append(x.KeyPosition_framePosition, 2);
        sparseIntArray0.append(x.KeyPosition_transitionEasing, 3);
        sparseIntArray0.append(x.KeyPosition_curveFit, 4);
        sparseIntArray0.append(x.KeyPosition_drawPath, 5);
        sparseIntArray0.append(x.KeyPosition_percentX, 6);
        sparseIntArray0.append(x.KeyPosition_percentY, 7);
        sparseIntArray0.append(x.KeyPosition_keyPositionType, 9);
        sparseIntArray0.append(x.KeyPosition_sizePercent, 8);
        sparseIntArray0.append(x.KeyPosition_percentWidth, 11);
        sparseIntArray0.append(x.KeyPosition_percentHeight, 12);
        sparseIntArray0.append(x.KeyPosition_pathMotionArc, 10);
    }
}

