package net.daum.android.cafe.activity.cafe.admin.view.graph;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import f9.a;
import f9.b;
import java.util.ArrayList;
import java.util.Iterator;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import u0.h;

public class LineView extends View {
    public int A;
    public int B;
    public final BitmapDrawable C;
    public String D;
    public static final int FIRST_INDEX = 0;
    public static final int LAST_INDEX = 6;
    public static final int SHOW_POPUPS_All = 1;
    public static final int SHOW_POPUPS_MAXMIN_ONLY = 2;
    public static final int SHOW_POPUPS_NONE = 3;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public int h;
    public int i;
    public final boolean j;
    public final boolean k;
    public int l;
    public int m;
    public ArrayList n;
    public ArrayList o;
    public final ArrayList p;
    public final ArrayList q;
    public final ArrayList r;
    public final Paint s;
    public boolean showPopup;
    public final int t;
    public final int u;
    public final Paint v;
    public int w;
    public final Paint x;
    public b y;
    public int z;

    public LineView(Context context0) {
        this(context0, null);
    }

    public LineView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = LineView.dip2px(this.getContext(), 2.0f);
        this.c = LineView.dip2px(this.getContext(), 6.0f);
        this.d = LineView.sp2px(this.getContext(), 8.0f);
        this.e = LineView.sp2px(this.getContext(), 0.0f);
        this.f = LineView.dip2px(this.getContext(), 20.0f);
        this.g = Color.parseColor("#FFC8C8C8");
        int v = Color.parseColor("#FF999999");
        int v1 = Color.parseColor("#FFFFFFFF");
        this.showPopup = true;
        this.j = true;
        this.k = true;
        this.l = 10;
        this.m = 0;
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        Paint paint0 = new Paint();
        this.s = paint0;
        this.t = LineView.dip2px(this.getContext(), 16.0f);
        this.u = LineView.dip2px(this.getContext(), 13.0f);
        Paint paint1 = new Paint();
        this.v = paint1;
        Paint paint2 = new Paint();
        this.x = paint2;
        this.z = LineView.dip2px(this.getContext(), 0.0f);
        this.A = LineView.dip2px(this.getContext(), 23.0f);
        this.B = LineView.dip2px(this.getContext(), 45.0f);
        this.C = (BitmapDrawable)h.getDrawable(this.getContext(), S0.comm_ico_stats);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(5.0f);
        paint2.setColor(v1);
        paint2.setTextSize(((float)LineView.sp2px(this.getContext(), 16.0f)));
        paint2.setFakeBoldText(true);
        paint1.setAntiAlias(true);
        paint1.setTextSize(((float)LineView.sp2px(this.getContext(), 11.0f)));
        Paint.Align paint$Align0 = Paint.Align.CENTER;
        paint1.setTextAlign(paint$Align0);
        Paint.Style paint$Style0 = Paint.Style.FILL;
        paint1.setStyle(paint$Style0);
        paint1.setColor(v);
        paint0.setAntiAlias(true);
        paint0.setTextSize(((float)LineView.sp2px(this.getContext(), 14.0f)));
        paint0.setTextAlign(paint$Align0);
        paint0.setStyle(paint$Style0);
        paint0.setColor(context0.getColor(Q0.type_1));
    }

    public final void a() {
        int v = this.getVerticalGridlNum();
        int v1 = this.u;
        int v2 = this.d;
        this.z = (this.h - this.z - v1 - this.m - v2) / (v + 2) < this.getPopupHeight() ? this.getPopupHeight() + 2 : this.f;
        int v3 = this.getHorizontalGridNum();
        ArrayList arrayList0 = this.p;
        arrayList0.clear();
        for(int v5 = 0; v5 < v3 + 1; ++v5) {
            int v6 = this.i;
            if(v6 > 0) {
                arrayList0.add(((int)((v6 - this.A * 2) / v3 * v5 + this.A)));
            }
        }
        ArrayList arrayList1 = this.q;
        arrayList1.clear();
        for(int v7 = 0; v7 < v + 1; ++v7) {
            int v8 = this.h;
            if(v8 > 0) {
                arrayList1.add(((int)((v8 - this.z - v1 - this.m - v2 - this.e - this.w) * v7 / v + (this.z + v1))));
            }
        }
        if(arrayList1.size() >= 1 && arrayList0.size() >= 1) {
            ArrayList arrayList2 = this.r;
            arrayList2.clear();
            if(this.o != null && !this.o.isEmpty()) {
                for(int v9 = 0; v9 < this.o.size(); ++v9) {
                    int v10 = (int)(((Integer)arrayList0.get(v9)));
                    int v11 = (int)(((Integer)arrayList1.get(v - ((a)this.o.get(v9)).getPoint())));
                    if(v11 > 0) {
                        a a0 = (a)this.o.get(v9);
                        b b0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
                        b0.e = new int[]{S0.comm_bg_stats_left, S0.comm_bg_stats_mid, S0.comm_bg_stats_right};
                        b0.a = v10;
                        b0.b = v11;
                        a0.getPoint();
                        b0.d = a0.getData();
                        b0.c = v9;
                        arrayList2.add(b0);
                    }
                }
                int v12 = arrayList2.size();
                int v13 = this.o.size();
                for(int v4 = 0; v4 < v12 - v13; ++v4) {
                    arrayList2.remove(arrayList2.size() - 1);
                }
            }
        }
    }

    public static int dip2px(Context context0, float f) {
        return (int)(f * context0.getResources().getDisplayMetrics().density + 0.5f);
    }

    private int getHorizontalGridNum() {
        ArrayList arrayList0 = this.n;
        if(arrayList0 == null) {
            return 1;
        }
        int v = arrayList0.size();
        return v - 1 < 1 ? 1 : v - 1;
    }

    private int getPopupHeight() {
        Rect rect0 = new Rect();
        this.x.getTextBounds("9", 0, 1, rect0);
        int v = rect0.width();
        int v1 = rect0.height();
        int v2 = rect0.width();
        return new Rect(-v / 2, -v1 - 12 - this.b * 2 - this.c, v2 / 2, this.b - this.c).height();
    }

    private int getVerticalGridlNum() {
        int v = 4;
        if(this.o != null && !this.o.isEmpty()) {
            for(Object object0: this.o) {
                a a0 = (a)object0;
                if(v < a0.getPoint() + 1) {
                    v = a0.getPoint() + 1;
                }
            }
        }
        return v;
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        int v16;
        int v15;
        Paint.Align paint$Align0;
        int v11;
        Paint paint0 = new Paint();
        paint0.setStyle(Paint.Style.STROKE);
        paint0.setStrokeWidth(((float)LineView.dip2px(this.getContext(), 1.0f)));
        int v = this.g;
        paint0.setColor(v);
        DashPathEffect dashPathEffect0 = new DashPathEffect(new float[]{((float)LineView.dip2px(this.getContext(), 1.0f)), ((float)LineView.dip2px(this.getContext(), 2.0f))}, 1.0f);
        paint0.setPathEffect(dashPathEffect0);
        Path path0 = new Path();
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.p;
            if(v1 >= arrayList0.size()) {
                break;
            }
            if(((long)((arrayList0.size() - 1 - v1) % this.l)) == 0L) {
                path0.moveTo(((float)(((int)(((Integer)arrayList0.get(v1)))))), ((float)(this.z + this.u)));
                path0.lineTo(((float)(((int)(((Integer)arrayList0.get(v1)))))), ((float)(this.h - this.d - this.m - this.w - this.e)));
                canvas0.drawPath(path0, paint0);
            }
        }
        Path path1 = new Path();
        for(int v2 = 0; true; ++v2) {
            ArrayList arrayList1 = this.q;
            if(v2 >= arrayList1.size()) {
                break;
            }
            if((arrayList1.size() - 1 - v2) % (this.l * 2) == 0) {
                if(v2 == 10) {
                    Path path2 = new Path();
                    Paint paint1 = new Paint();
                    paint1.setStyle(Paint.Style.STROKE);
                    paint1.setStrokeWidth(((float)LineView.dip2px(this.getContext(), 1.0f)));
                    paint1.setColor(v);
                    path2.moveTo(((float)this.A), ((float)(((int)(((Integer)arrayList1.get(10)))))));
                    path2.lineTo(((float)(this.getWidth() - this.A)), ((float)(((int)(((Integer)arrayList1.get(10)))))));
                    canvas0.drawPath(path2, paint1);
                }
                else {
                    paint0.setPathEffect(dashPathEffect0);
                    path1.moveTo(((float)this.A), ((float)(((int)(((Integer)arrayList1.get(v2)))))));
                    path1.lineTo(((float)(this.getWidth() - this.A)), ((float)(((int)(((Integer)arrayList1.get(v2)))))));
                    canvas0.drawPath(path1, paint0);
                }
            }
        }
        if(this.n != null) {
            for(int v3 = 0; v3 < this.n.size(); ++v3) {
                canvas0.drawText(((String)this.n.get(v3)), ((float)((this.i - this.A * 2) / (this.n.size() - 1) * v3 + this.A)), ((float)(this.h - this.w)), this.v);
            }
        }
        String s = this.D;
        if(s != null) {
            canvas0.drawText(s, ((float)(this.i / 2)), ((float)this.t), this.s);
        }
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(((float)LineView.dip2px(this.getContext(), 2.0f)));
        paint2.setColor(this.getResources().getColor(Q0.line_red));
        for(int v4 = 0; true; ++v4) {
            ArrayList arrayList2 = this.r;
            if(v4 >= arrayList2.size() - 1) {
                break;
            }
            double f = Math.toDegrees(Math.atan2(((b)arrayList2.get(v4 + 1)).b - ((b)arrayList2.get(v4)).b, ((b)arrayList2.get(v4 + 1)).a - ((b)arrayList2.get(v4)).a));
            double f1 = (double)((b)arrayList2.get(v4)).a;
            float f2 = (float)(Math.cos(Math.toRadians(f)) * ((double)LineView.dip2px(this.getContext(), 6.0f)) + f1);
            double f3 = (double)((b)arrayList2.get(v4)).b;
            canvas0.drawLine(f2, ((float)(Math.sin(Math.toRadians(f)) * ((double)LineView.dip2px(this.getContext(), 6.0f)) + f3)), ((float)(((double)((b)arrayList2.get(v4 + 1)).a) - Math.cos(Math.toRadians(f)) * ((double)LineView.dip2px(this.getContext(), 6.0f)))), ((float)(((double)((b)arrayList2.get(v4 + 1)).b) - Math.sin(Math.toRadians(f)) * ((double)LineView.dip2px(this.getContext(), 6.0f)))), paint2);
        }
        Paint paint3 = new Paint();
        if(!arrayList2.isEmpty()) {
            for(Object object0: arrayList2) {
                Bitmap bitmap0 = this.C.getBitmap();
                int v5 = ((b)object0).a;
                int v6 = this.C.getIntrinsicWidth();
                int v7 = this.C.getIntrinsicHeight();
                canvas0.drawBitmap(bitmap0, ((float)(v5 - v6 / 2)), ((float)(((b)object0).b - v7 / 2)), paint3);
            }
        }
        if(this.showPopup) {
            b b0 = this.y;
            if(b0 != null) {
                String s1 = String.valueOf(b0.d);
                b b1 = this.y;
                b1.getClass();
                Point point0 = new Point(b1.a, b1.b);
                int v8 = this.y.getPopupDrawable();
                int v9 = this.y.c;
                boolean z = s1.length() > 3;
                int v10 = LineView.dip2px(this.getContext(), 8.0f);
                float f4 = 0.0f;
                if(v9 == 0) {
                    Context context0 = this.getContext();
                    if(!z) {
                        f4 = 2.0f;
                    }
                    v11 = LineView.dip2px(context0, f4);
                }
                else {
                    v11 = v9 == 6 ? LineView.dip2px(this.getContext(), 0.0f) : 0;
                }
                int v12 = point0.x;
                int v13 = point0.y - LineView.dip2px(this.getContext(), 5.0f);
                int v14 = LineView.dip2px(this.getContext(), (z ? 2.0f : 1.0f));
                Rect rect0 = new Rect();
                Paint paint4 = this.x;
                paint4.getTextBounds(s1, 0, s1.length(), rect0);
                if(v9 == 0) {
                    paint$Align0 = Paint.Align.LEFT;
                }
                else {
                    paint$Align0 = v9 == 6 ? Paint.Align.RIGHT : Paint.Align.CENTER;
                }
                paint4.setTextAlign(paint$Align0);
                if(v9 == 0) {
                    v15 = 0;
                }
                else {
                    v15 = v9 == 6 ? rect0.width() : rect0.width() / 2;
                }
                if(v9 == 0) {
                    v16 = rect0.width();
                }
                else {
                    v16 = v9 == 6 ? 0 : rect0.width() / 2;
                }
                int v17 = LineView.dip2px(this.getContext(), 2.0f);
                Rect rect1 = new Rect(v12 - v15 - v10, v13 - rect0.height() - 12 - this.b * 2 - this.c - v17, v16 + v12 + v10 + v11, this.b + v13 - this.c / 2);
                NinePatchDrawable ninePatchDrawable0 = (NinePatchDrawable)h.getDrawable(this.getContext(), v8);
                ninePatchDrawable0.setBounds(rect1);
                ninePatchDrawable0.draw(canvas0);
                canvas0.drawText(s1, ((float)v12), ((float)(v13 - 12 - this.c - v14 - v17 / 2)), paint4);
            }
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v2 = this.getHorizontalGridNum();
        int v3 = this.A * 2 + this.B * v2;
        int v4 = View.MeasureSpec.getSize(v);
        switch(View.MeasureSpec.getMode(v)) {
            case 0x80000000: {
                v3 = Math.min(v3, v4);
                break;
            }
            case 0x40000000: {
                v3 = v4;
            }
        }
        this.i = v3;
        int v5 = View.MeasureSpec.getSize(v1);
        int v6 = View.MeasureSpec.getMode(v1);
        if(v6 == 0x80000000) {
            v5 = Math.min(0, v5);
        }
        else if(v6 != 0x40000000) {
            v5 = 0;
        }
        this.h = v5;
        this.a();
        this.setMeasuredDimension(this.i, this.h);
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        Point point0 = new Point();
        point0.x = (int)motionEvent0.getX();
        point0.y = (int)motionEvent0.getY();
        Region region0 = new Region();
        int v = this.B / 2;
        ArrayList arrayList0 = this.r;
        if(arrayList0 == null) {
            throw new NullPointerException();
        }
        for(Object object0: arrayList0) {
            b b0 = (b)object0;
            region0.set(b0.a - v, b0.b - v, b0.a + v, b0.b + v);
            if(region0.contains(point0.x, point0.y) && motionEvent0.getAction() == 0) {
                this.y = b0;
            }
            else if(motionEvent0.getAction() == 1 && region0.contains(point0.x, point0.y)) {
                this.showPopup = true;
            }
        }
        switch(motionEvent0.getAction()) {
            case 0: 
            case 1: {
                this.postInvalidate();
                return true;
            }
            default: {
                return true;
            }
        }
    }

    public void setBottomTextList(ArrayList arrayList0) {
        Paint paint0;
        this.n = arrayList0;
        Rect rect0 = new Rect();
        this.w = 0;
        Iterator iterator0 = arrayList0.iterator();
        String s = "";
        int v = 0;
        while(true) {
            boolean z = iterator0.hasNext();
            boolean z1 = this.k;
            paint0 = this.v;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            String s1 = (String)object0;
            paint0.getTextBounds(s1, 0, s1.length(), rect0);
            if(this.m < rect0.height()) {
                this.m = rect0.height();
            }
            if(z1 && v < rect0.width()) {
                v = rect0.width();
                s = s1;
            }
            if(this.w < Math.abs(rect0.bottom)) {
                this.w = Math.abs(rect0.bottom);
            }
        }
        if(z1) {
            if(this.B < v) {
                this.B = ((int)paint0.measureText(s, 0, 1)) + v;
            }
            if(this.A < v / 2) {
                this.A = v / 2;
            }
        }
    }

    public void setDataList(ArrayList arrayList0) {
        if(arrayList0 != null && this.n != null) {
            this.y = null;
            this.o = arrayList0;
            if(arrayList0.size() > this.n.size()) {
                throw new RuntimeException("dacer.LineView error: dataList.size() > bottomTextList.size() !!!");
            }
            if(this.j) {
                int v = 0;
                for(Object object0: arrayList0) {
                    a a0 = (a)object0;
                    if(v < a0.getPoint()) {
                        v = a0.getPoint();
                    }
                }
                this.l = 1;
                while(true) {
                    int v1 = this.l;
                    if(v / 10 <= v1) {
                        break;
                    }
                    this.l = v1 * 10;
                }
            }
            this.a();
            this.showPopup = true;
            this.setMinimumWidth(0);
            this.postInvalidate();
        }
    }

    public void setDrawDotLine(Boolean boolean0) {
    }

    public void setShowPopup(int v) {
    }

    public void setTitleText(String s) {
        this.D = s;
        Rect rect0 = new Rect();
        this.s.getTextBounds(s, 0, s.length(), rect0);
    }

    public static int sp2px(Context context0, float f) {
        return (int)(f * context0.getResources().getDisplayMetrics().scaledDensity + 0.5f);
    }
}

