package androidx.core.view;

import U7.l;
import U7.p;
import Z7.B;
import Z7.q;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.t;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class ViewGroupKt {
    public static final boolean contains(ViewGroup viewGroup0, View view0) {
        return viewGroup0.indexOfChild(view0) != -1;
    }

    public static final void forEach(ViewGroup viewGroup0, l l0) {
        int v = viewGroup0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            l0.invoke(viewGroup0.getChildAt(v1));
        }
    }

    public static final void forEachIndexed(ViewGroup viewGroup0, p p0) {
        int v = viewGroup0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            p0.invoke(v1, viewGroup0.getChildAt(v1));
        }
    }

    public static final View get(ViewGroup viewGroup0, int v) {
        View view0 = viewGroup0.getChildAt(v);
        if(view0 != null) {
            return view0;
        }
        StringBuilder stringBuilder0 = d.f(v, "Index: ", ", Size: ");
        stringBuilder0.append(viewGroup0.getChildCount());
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static final t getChildren(ViewGroup viewGroup0) {
        return new N0(viewGroup0);
    }

    public static final t getDescendants(ViewGroup viewGroup0) {
        return new P0(viewGroup0);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Landroid/view/View;", "child", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.core.view.ViewGroupKt.descendants.1.1 extends Lambda implements l {
            public static final androidx.core.view.ViewGroupKt.descendants.1.1 INSTANCE;

            static {
                androidx.core.view.ViewGroupKt.descendants.1.1.INSTANCE = new androidx.core.view.ViewGroupKt.descendants.1.1();
            }

            public androidx.core.view.ViewGroupKt.descendants.1.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((View)object0));
            }

            public final Iterator invoke(View view0) {
                ViewGroup viewGroup0 = view0 instanceof ViewGroup ? ((ViewGroup)view0) : null;
                if(viewGroup0 != null) {
                    t t0 = ViewGroupKt.getChildren(viewGroup0);
                    return t0 == null ? null : t0.iterator();
                }
                return null;
            }
        }

    }

    public static final q getIndices(ViewGroup viewGroup0) {
        return B.until(0, viewGroup0.getChildCount());
    }

    public static final int getSize(ViewGroup viewGroup0) {
        return viewGroup0.getChildCount();
    }

    public static final boolean isEmpty(ViewGroup viewGroup0) {
        return viewGroup0.getChildCount() == 0;
    }

    public static final boolean isNotEmpty(ViewGroup viewGroup0) {
        return viewGroup0.getChildCount() != 0;
    }

    public static final Iterator iterator(ViewGroup viewGroup0) {
        return new O0(viewGroup0);
    }

    public static final void minusAssign(ViewGroup viewGroup0, View view0) {
        viewGroup0.removeView(view0);
    }

    public static final void plusAssign(ViewGroup viewGroup0, View view0) {
        viewGroup0.addView(view0);
    }

    public static final void setMargins(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v) {
        viewGroup$MarginLayoutParams0.setMargins(v, v, v, v);
    }

    public static final void updateMargins(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3) {
        viewGroup$MarginLayoutParams0.setMargins(v, v1, v2, v3);
    }

    public static void updateMargins$default(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = viewGroup$MarginLayoutParams0.leftMargin;
        }
        if((v4 & 2) != 0) {
            v1 = viewGroup$MarginLayoutParams0.topMargin;
        }
        if((v4 & 4) != 0) {
            v2 = viewGroup$MarginLayoutParams0.rightMargin;
        }
        if((v4 & 8) != 0) {
            v3 = viewGroup$MarginLayoutParams0.bottomMargin;
        }
        viewGroup$MarginLayoutParams0.setMargins(v, v1, v2, v3);
    }

    public static final void updateMarginsRelative(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3) {
        viewGroup$MarginLayoutParams0.setMarginStart(v);
        viewGroup$MarginLayoutParams0.topMargin = v1;
        viewGroup$MarginLayoutParams0.setMarginEnd(v2);
        viewGroup$MarginLayoutParams0.bottomMargin = v3;
    }

    public static void updateMarginsRelative$default(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = viewGroup$MarginLayoutParams0.getMarginStart();
        }
        if((v4 & 2) != 0) {
            v1 = viewGroup$MarginLayoutParams0.topMargin;
        }
        if((v4 & 4) != 0) {
            v2 = viewGroup$MarginLayoutParams0.getMarginEnd();
        }
        if((v4 & 8) != 0) {
            v3 = viewGroup$MarginLayoutParams0.bottomMargin;
        }
        viewGroup$MarginLayoutParams0.setMarginStart(v);
        viewGroup$MarginLayoutParams0.topMargin = v1;
        viewGroup$MarginLayoutParams0.setMarginEnd(v2);
        viewGroup$MarginLayoutParams0.bottomMargin = v3;
    }
}

