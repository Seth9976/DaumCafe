package net.daum.android.cafe.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ListView;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import xd.e;
import xd.f;
import xd.g;

public class DraggableListView extends ListView {
    public final int b;
    public final Context c;
    public ImageView d;
    public WindowManager e;
    public WindowManager.LayoutParams f;
    public int g;
    public int h;
    public int i;
    public int j;
    public f k;
    public g l;
    public int m;
    public int n;
    public int o;
    public final Rect p;
    public Bitmap q;
    public boolean r;

    public DraggableListView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.p = new Rect();
        this.r = true;
        this.b = ViewConfiguration.get(context0).getScaledTouchSlop();
        this.c = context0;
        this.setOnItemSelectedListener(new e());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // android.widget.AbsListView
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        if((this.k != null || this.l != null) && motionEvent0.getAction() == 0) {
            int v = (int)motionEvent0.getX();
            int v1 = (int)motionEvent0.getY();
            int v2 = this.pointToPosition(v, v1);
            if(v2 != -1) {
                ViewGroup viewGroup0 = (ViewGroup)this.getChildAt(v2 - this.getFirstVisiblePosition());
                this.i = v1 - viewGroup0.getTop();
                this.j = ((int)motionEvent0.getRawY()) - v1;
                viewGroup0.findViewById(T0.drag_icon).getGlobalVisibleRect(this.p);
                if(v < this.p.right && v > this.p.left) {
                    viewGroup0.setDrawingCacheEnabled(true);
                    Bitmap bitmap0 = Bitmap.createBitmap(viewGroup0.getDrawingCache());
                    viewGroup0.setDrawingCacheEnabled(false);
                    if(this.r) {
                        this.r = false;
                        WindowManager.LayoutParams windowManager$LayoutParams0 = new WindowManager.LayoutParams();
                        this.f = windowManager$LayoutParams0;
                        windowManager$LayoutParams0.gravity = 0x30;
                        windowManager$LayoutParams0.x = 0;
                        windowManager$LayoutParams0.y = v1 - this.i + this.j;
                        windowManager$LayoutParams0.height = -2;
                        windowManager$LayoutParams0.width = -2;
                        windowManager$LayoutParams0.flags = 408;
                        windowManager$LayoutParams0.format = -3;
                        windowManager$LayoutParams0.windowAnimations = 0;
                        ImageView imageView0 = new ImageView(this.c);
                        imageView0.setBackgroundColor(this.c.getColor(Q0.btn_press_black_10));
                        imageView0.setImageBitmap(bitmap0);
                        this.q = bitmap0;
                        WindowManager windowManager0 = (WindowManager)this.c.getSystemService("window");
                        this.e = windowManager0;
                        windowManager0.addView(imageView0, this.f);
                        this.d = imageView0;
                    }
                    this.g = v2;
                    this.h = v2;
                    int v3 = this.getHeight();
                    this.o = v3;
                    this.m = Math.min(v1 - this.b, v3 / 3);
                    this.n = Math.max(v1 + this.b, this.o * 2 / 3);
                    return false;
                }
                this.d = null;
            }
        }
        return super.onInterceptTouchEvent(motionEvent0);
    }

    @Override  // android.widget.AbsListView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        int v10;
        int v9;
        int v4;
        if((this.k != null || this.l != null) && this.d != null) {
            int v = motionEvent0.getAction();
            Rect rect0 = this.p;
        alab1:
            switch(v) {
                case 0: 
                case 2: {
                    motionEvent0.getX();
                    int v1 = (int)motionEvent0.getY();
                    this.f.y = v1 - this.i + this.j;
                    this.e.updateViewLayout(this.d, this.f);
                    int v2 = v1 - this.i - 0x20;
                    for(int v3 = this.getChildCount() - 1; true; --v3) {
                        v4 = -1;
                        if(v3 < 0) {
                            break;
                        }
                        this.getChildAt(v3).getHitRect(rect0);
                        if(rect0.contains(0, v2)) {
                            v4 = this.getFirstVisiblePosition() + v3;
                            break;
                        }
                    }
                    if(v4 < 0) {
                        if(v2 < 0) {
                            v4 = 0;
                        }
                    }
                    else if(v4 <= this.h) {
                        ++v4;
                    }
                    int v5 = 4;
                    if(v4 >= 0) {
                        if(v == 0 || v4 != this.g) {
                            f f0 = this.k;
                            if(f0 != null) {
                                f0.drag(this.g, v4);
                            }
                            this.g = v4;
                            int v6 = v4 - this.getFirstVisiblePosition();
                            int v7 = this.h;
                            if(this.g > v7) {
                                ++v6;
                            }
                            View view0 = this.getChildAt(v7 - this.getFirstVisiblePosition());
                            View view1;
                            for(int v8 = 0; (view1 = this.getChildAt(v8)) != null; ++v8) {
                                if(!view1.equals(view0)) {
                                    if(v8 == v6) {
                                        this.getCount();
                                    }
                                    v9 = 0;
                                    v10 = 0;
                                }
                                else if(this.g == this.h) {
                                    v9 = 0;
                                    v10 = 4;
                                }
                                else {
                                    v10 = 0;
                                    v9 = 1;
                                }
                                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
                                viewGroup$LayoutParams0.height = v9;
                                view1.setLayoutParams(viewGroup$LayoutParams0);
                                view1.setVisibility(v10);
                            }
                        }
                        int v11 = this.o;
                        if(v1 >= v11 / 3) {
                            this.m = v11 / 3;
                        }
                        int v12 = v11 * 2 / 3;
                        if(v1 <= v12) {
                            this.n = v12;
                        }
                        int v13 = this.n;
                        if(v1 <= v13) {
                            int v14 = this.m;
                            if(v1 < v14) {
                                v5 = v1 >= v14 / 2 ? -4 : -16;
                            }
                            else {
                                v5 = 0;
                            }
                        }
                        else if(v1 > (v13 + v11) / 2) {
                            v5 = 16;
                        }
                        if(v5 != 0) {
                            int v15 = this.pointToPosition(0, v11 / 2);
                            if(v15 == -1) {
                                int v16 = this.o / 2;
                                v15 = this.pointToPosition(0, this.getDividerHeight() + v16 + 0x40);
                            }
                            View view2 = this.getChildAt(v15 - this.getFirstVisiblePosition());
                            if(view2 != null) {
                                this.setSelectionFromTop(v15, view2.getTop() - v5);
                                return true;
                            }
                        }
                    }
                    break;
                }
                case 1: 
                case 3: {
                    this.d.getDrawingRect(rect0);
                    if(this.d != null) {
                        ((WindowManager)this.c.getSystemService("window")).removeView(this.d);
                        this.d.setImageDrawable(null);
                        this.d = null;
                    }
                    Bitmap bitmap0 = this.q;
                    if(bitmap0 != null) {
                        bitmap0.recycle();
                        this.q = null;
                    }
                    this.r = true;
                    if(this.l != null && (this.g >= 0 && this.g < this.getCount())) {
                        this.l.drop(this.h, this.g);
                    }
                    int v17 = 0;
                    while(true) {
                        View view3 = this.getChildAt(v17);
                        if(view3 == null) {
                            this.layoutChildren();
                            view3 = this.getChildAt(v17);
                            if(view3 != null) {
                                goto label_102;
                            }
                            break alab1;
                        }
                    label_102:
                        ViewGroup.LayoutParams viewGroup$LayoutParams1 = view3.getLayoutParams();
                        viewGroup$LayoutParams1.height = 0;
                        view3.setLayoutParams(viewGroup$LayoutParams1);
                        view3.setVisibility(0);
                        ++v17;
                    }
                }
                default: {
                    return true;
                }
            }
            return true;
        }
        return super.onTouchEvent(motionEvent0);
    }

    public void setDragListener(f f0) {
        this.k = f0;
    }

    public void setDropListener(g g0) {
        this.l = g0;
    }
}

