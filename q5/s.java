package q5;

import android.graphics.Matrix;
import android.graphics.Path.Direction;
import android.graphics.Path.Op;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

public final class s {
    public final D[] a;
    public final Matrix[] b;
    public final Matrix[] c;
    public final PointF d;
    public final Path e;
    public final Path f;
    public final D g;
    public final float[] h;
    public final float[] i;
    public final Path j;
    public final Path k;
    public boolean l;

    public s() {
        super();
        this.a = new D[4];
        this.b = new Matrix[4];
        this.c = new Matrix[4];
        this.d = new PointF();
        this.e = new Path();
        this.f = new Path();
        this.g = new D();
        this.h = new float[2];
        this.i = new float[2];
        this.j = new Path();
        this.k = new Path();
        this.l = true;
        for(int v = 0; v < 4; ++v) {
            this.a[v] = new D();
            this.b[v] = new Matrix();
            this.c[v] = new Matrix();
        }
    }

    public final boolean a(Path path0, int v) {
        this.k.reset();
        this.a[v].applyToPath(this.b[v], this.k);
        RectF rectF0 = new RectF();
        path0.computeBounds(rectF0, true);
        this.k.computeBounds(rectF0, true);
        path0.op(this.k, Path.Op.INTERSECT);
        path0.computeBounds(rectF0, true);
        return !rectF0.isEmpty() || rectF0.width() > 1.0f && rectF0.height() > 1.0f;
    }

    public void calculatePath(p p0, float f, RectF rectF0, Path path0) {
        this.calculatePath(p0, f, rectF0, null, path0);
    }

    public void calculatePath(p p0, float f, RectF rectF0, r r0, Path path0) {
        Path path5;
        f f4;
        d d0;
        c c0;
        float[] arr_f;
        D[] arr_d;
        Matrix[] arr_matrix1;
        Matrix[] arr_matrix;
        path0.rewind();
        Path path1 = this.e;
        path1.rewind();
        Path path2 = this.f;
        path2.rewind();
        path2.addRect(rectF0, Path.Direction.CW);
        for(int v = 0; true; ++v) {
            arr_matrix = this.c;
            arr_matrix1 = this.b;
            arr_d = this.a;
            arr_f = this.h;
            if(v >= 4) {
                break;
            }
            switch(v) {
                case 1: {
                    c0 = p0.getBottomRightCornerSize();
                    break;
                }
                case 2: {
                    c0 = p0.getBottomLeftCornerSize();
                    break;
                }
                case 3: {
                    c0 = p0.getTopLeftCornerSize();
                    break;
                }
                default: {
                    c0 = p0.getTopRightCornerSize();
                }
            }
            switch(v) {
                case 1: {
                    d0 = p0.getBottomRightCorner();
                    break;
                }
                case 2: {
                    d0 = p0.getBottomLeftCorner();
                    break;
                }
                case 3: {
                    d0 = p0.getTopLeftCorner();
                    break;
                }
                default: {
                    d0 = p0.getTopRightCorner();
                }
            }
            d0.getCornerPath(arr_d[v], 90.0f, f, rectF0, c0);
            float f1 = (float)((v + 1) % 4 * 90);
            arr_matrix1[v].reset();
            PointF pointF0 = this.d;
            switch(v) {
                case 1: {
                    pointF0.set(rectF0.right, rectF0.bottom);
                    break;
                }
                case 2: {
                    pointF0.set(rectF0.left, rectF0.bottom);
                    break;
                }
                case 3: {
                    pointF0.set(rectF0.left, rectF0.top);
                    break;
                }
                default: {
                    pointF0.set(rectF0.right, rectF0.top);
                }
            }
            arr_matrix1[v].setTranslate(pointF0.x, pointF0.y);
            arr_matrix1[v].preRotate(f1);
            D d1 = arr_d[v];
            arr_f[0] = d1.endX;
            arr_f[1] = d1.endY;
            arr_matrix1[v].mapPoints(arr_f);
            arr_matrix[v].reset();
            arr_matrix[v].setTranslate(arr_f[0], arr_f[1]);
            arr_matrix[v].preRotate(f1);
        }
        Path path3 = path1;
        for(int v1 = 0; v1 < 4; ++v1) {
            D d2 = arr_d[v1];
            arr_f[0] = d2.startX;
            arr_f[1] = d2.startY;
            arr_matrix1[v1].mapPoints(arr_f);
            if(v1 == 0) {
                path0.moveTo(arr_f[0], arr_f[1]);
            }
            else {
                path0.lineTo(arr_f[0], arr_f[1]);
            }
            arr_d[v1].applyToPath(arr_matrix1[v1], path0);
            if(r0 != null) {
                ((g)r0).onCornerPathCreated(arr_d[v1], arr_matrix1[v1], v1);
            }
            int v2 = (v1 + 1) % 4;
            D d3 = arr_d[v1];
            arr_f[0] = d3.endX;
            arr_f[1] = d3.endY;
            arr_matrix1[v1].mapPoints(arr_f);
            D d4 = arr_d[v2];
            this.i[0] = d4.startX;
            this.i[1] = d4.startY;
            arr_matrix1[v2].mapPoints(this.i);
            float f2 = Math.max(((float)Math.hypot(arr_f[0] - this.i[0], arr_f[1] - this.i[1])) - 0.001f, 0.0f);
            D d5 = arr_d[v1];
            arr_f[0] = d5.endX;
            arr_f[1] = d5.endY;
            arr_matrix1[v1].mapPoints(arr_f);
            float f3 = v1 == 1 || v1 == 3 ? Math.abs(rectF0.centerX() - arr_f[0]) : Math.abs(rectF0.centerY() - arr_f[1]);
            D d6 = this.g;
            d6.reset(0.0f, 0.0f);
            switch(v1) {
                case 1: {
                    f4 = p0.getBottomEdge();
                    break;
                }
                case 2: {
                    f4 = p0.getLeftEdge();
                    break;
                }
                case 3: {
                    f4 = p0.getTopEdge();
                    break;
                }
                default: {
                    f4 = p0.getRightEdge();
                }
            }
            f4.getEdgePath(f2, f3, f, d6);
            Path path4 = this.j;
            path4.reset();
            d6.applyToPath(arr_matrix[v1], path4);
            if(this.l && (this.a(path4, v1) || this.a(path4, v2))) {
                path4.op(path4, path2, Path.Op.DIFFERENCE);
                arr_f[0] = d6.startX;
                arr_f[1] = d6.startY;
                arr_matrix[v1].mapPoints(arr_f);
                path5 = path3;
                path5.moveTo(arr_f[0], arr_f[1]);
                d6.applyToPath(arr_matrix[v1], path5);
            }
            else {
                path5 = path3;
                d6.applyToPath(arr_matrix[v1], path0);
            }
            if(r0 != null) {
                ((g)r0).onEdgePathCreated(d6, arr_matrix[v1], v1);
            }
            path3 = path5;
        }
        path0.close();
        path3.close();
        if(!path3.isEmpty()) {
            path0.op(path3, Path.Op.UNION);
        }
    }

    public static s getInstance() {
        return q.a;
    }
}

