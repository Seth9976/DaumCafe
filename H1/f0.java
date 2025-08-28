package H1;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class f0 {
    public float[] a;
    public static Method b;
    public static boolean c;
    public static Field d;
    public static boolean e;

    public void clearNonTransitionAlpha(View view0) {
        if(view0.getVisibility() == 0) {
            view0.setTag(y.save_non_transition_alpha, null);
        }
    }

    public float getTransitionAlpha(View view0) {
        Float float0 = (Float)view0.getTag(y.save_non_transition_alpha);
        return float0 == null ? view0.getAlpha() : view0.getAlpha() / ((float)float0);
    }

    public void saveNonTransitionAlpha(View view0) {
        if(view0.getTag(y.save_non_transition_alpha) == null) {
            view0.setTag(y.save_non_transition_alpha, view0.getAlpha());
        }
    }

    public void setAnimationMatrix(View view0, Matrix matrix0) {
        if(matrix0 != null && !matrix0.isIdentity()) {
            float[] arr_f = this.a;
            if(arr_f == null) {
                arr_f = new float[9];
                this.a = arr_f;
            }
            matrix0.getValues(arr_f);
            float f = arr_f[3];
            float f1 = ((float)Math.sqrt(1.0f - f * f)) * ((float)(arr_f[0] < 0.0f ? -1 : 1));
            float f2 = arr_f[0] / f1;
            float f3 = arr_f[4] / f1;
            float f4 = arr_f[2];
            float f5 = arr_f[5];
            view0.setPivotX(0.0f);
            view0.setPivotY(0.0f);
            view0.setTranslationX(f4);
            view0.setTranslationY(f5);
            view0.setRotation(((float)Math.toDegrees(Math.atan2(f, f1))));
            view0.setScaleX(f2);
            view0.setScaleY(f3);
            return;
        }
        view0.setPivotX(((float)(view0.getWidth() / 2)));
        view0.setPivotY(((float)(view0.getHeight() / 2)));
        view0.setTranslationX(0.0f);
        view0.setTranslationY(0.0f);
        view0.setScaleX(1.0f);
        view0.setScaleY(1.0f);
        view0.setRotation(0.0f);
    }

    public void setLeftTopRightBottom(View view0, int v, int v1, int v2, int v3) {
        if(!f0.c) {
            try {
                Method method0 = View.class.getDeclaredMethod("setFrame", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
                f0.b = method0;
                method0.setAccessible(true);
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", noSuchMethodException0);
            }
            f0.c = true;
        }
        Method method1 = f0.b;
        if(method1 != null) {
            try {
                method1.invoke(view0, v, v1, v2, v3);
                return;
            }
            catch(IllegalAccessException invocationTargetException0) {
            }
            catch(InvocationTargetException unused_ex) {
                return;
            }
            throw new RuntimeException(invocationTargetException0.getCause());
        }
    }

    public void setTransitionAlpha(View view0, float f) {
        Float float0 = (Float)view0.getTag(y.save_non_transition_alpha);
        if(float0 != null) {
            view0.setAlpha(((float)float0) * f);
            return;
        }
        view0.setAlpha(f);
    }

    public void setTransitionVisibility(View view0, int v) {
        if(!f0.e) {
            try {
                Field field0 = View.class.getDeclaredField("mViewFlags");
                f0.d = field0;
                field0.setAccessible(true);
            }
            catch(NoSuchFieldException unused_ex) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f0.e = true;
        }
        Field field1 = f0.d;
        if(field1 != null) {
            try {
                int v1 = field1.getInt(view0);
                f0.d.setInt(view0, v | v1 & -13);
            }
            catch(IllegalAccessException unused_ex) {
            }
        }
    }

    public void transformMatrixToGlobal(View view0, Matrix matrix0) {
        ViewParent viewParent0 = view0.getParent();
        if(viewParent0 instanceof View) {
            this.transformMatrixToGlobal(((View)viewParent0), matrix0);
            matrix0.preTranslate(((float)(-((View)viewParent0).getScrollX())), ((float)(-((View)viewParent0).getScrollY())));
        }
        matrix0.preTranslate(((float)view0.getLeft()), ((float)view0.getTop()));
        Matrix matrix1 = view0.getMatrix();
        if(!matrix1.isIdentity()) {
            matrix0.preConcat(matrix1);
        }
    }

    public void transformMatrixToLocal(View view0, Matrix matrix0) {
        ViewParent viewParent0 = view0.getParent();
        if(viewParent0 instanceof View) {
            this.transformMatrixToLocal(((View)viewParent0), matrix0);
            matrix0.postTranslate(((float)((View)viewParent0).getScrollX()), ((float)((View)viewParent0).getScrollY()));
        }
        matrix0.postTranslate(((float)(-view0.getLeft())), ((float)(-view0.getTop())));
        Matrix matrix1 = view0.getMatrix();
        if(!matrix1.isIdentity()) {
            Matrix matrix2 = new Matrix();
            if(matrix1.invert(matrix2)) {
                matrix0.postConcat(matrix2);
            }
        }
    }
}

