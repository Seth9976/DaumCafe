package g4;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import l4.c;

public final class b implements SensorEventListener {
    public final float[] a;
    public final float[] b;
    public final float[] c;
    public final float[] d;
    public final Display e;
    public final a[] f;
    public boolean g;

    public b(Display display0, a[] arr_a) {
        super();
        this.a = new float[16];
        this.b = new float[16];
        this.c = new float[16];
        this.d = new float[3];
        this.e = display0;
        this.f = arr_a;
    }

    @Override  // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor0, int v) {
    }

    @Override  // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent0) {
        int v = 130;
        int v1 = 0x81;
        float[] arr_f = this.a;
        SensorManager.getRotationMatrixFromVector(arr_f, sensorEvent0.values);
        int v2 = this.e.getRotation();
        float[] arr_f1 = this.b;
        if(v2 != 0) {
            switch(v2) {
                case 1: {
                    v = 0x81;
                    v1 = 2;
                    break;
                }
                case 2: {
                    break;
                }
                case 3: {
                    v1 = 130;
                    v = 1;
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            System.arraycopy(arr_f, 0, arr_f1, 0, arr_f1.length);
            SensorManager.remapCoordinateSystem(arr_f1, v1, v, arr_f);
        }
        SensorManager.remapCoordinateSystem(arr_f, 1, 0x83, arr_f1);
        SensorManager.getOrientation(arr_f1, this.d);
        float f = this.d[2];
        Matrix.rotateM(arr_f, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] arr_f2 = this.c;
        if(!this.g) {
            c.computeRecenterMatrix(arr_f2, arr_f);
            this.g = true;
        }
        System.arraycopy(arr_f, 0, arr_f1, 0, arr_f1.length);
        Matrix.multiplyMM(arr_f, 0, arr_f1, 0, arr_f2, 0);
        a[] arr_a = this.f;
        for(int v3 = 0; v3 < arr_a.length; ++v3) {
            arr_a[v3].onOrientationChange(arr_f, f);
        }
    }
}

