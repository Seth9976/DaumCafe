package net.daum.android.cafe.extension;

import Bd.d;
import K1.a;
import U7.l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import androidx.room.P;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.L;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.G;
import kotlin.text.T;
import y6.f;
import y7.c;

public abstract class ViewKt {
    public static long a;

    static {
        ViewKt.a = System.currentTimeMillis();
    }

    public static final String a(ViewGroup viewGroup0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: ViewGroupKt.getChildren(viewGroup0)) {
            View view0 = (View)object0;
            if(!view0.isFocusable() && !ViewKt.isNotVisible(view0)) {
                if(view0 instanceof ViewGroup) {
                    String s = ViewKt.a(((ViewGroup)view0));
                    if(!T.isBlank(s)) {
                        stringBuilder0.append(s);
                    }
                }
                else if(view0 instanceof TextView) {
                    CharSequence charSequence0 = ((TextView)view0).getContentDescription();
                    if(charSequence0 == null) {
                        charSequence0 = ((TextView)view0).getText().toString();
                    }
                    if(!T.isBlank(charSequence0)) {
                        stringBuilder0.append("," + charSequence0);
                    }
                }
                else if(view0 instanceof ImageView) {
                    CharSequence charSequence1 = ((ImageView)view0).getContentDescription();
                    if(charSequence1 != null && !T.isBlank(charSequence1)) {
                        stringBuilder0.append("," + charSequence1);
                    }
                }
                view0.setImportantForAccessibility(2);
            }
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        return s1;
    }

    public static final Context context(a a0) {
        A.checkNotNullParameter(a0, "<this>");
        Context context0 = a0.getRoot().getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        return context0;
    }

    public static final void doOnGlobalLayout(View view0, l l0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(l0, "action");
        view0.getViewTreeObserver().addOnGlobalLayoutListener(new b0(view0, l0));
    }

    public static final String forceChildViewAccessibilityText(View view0) {
        A.checkNotNullParameter(view0, "view");
        if(view0 instanceof ViewGroup) {
            String s = ViewKt.a(((ViewGroup)view0));
            if(!T.isBlank(s)) {
                String s1 = s.substring(1);
                A.checkNotNullExpressionValue(s1, "substring(...)");
                return s1;
            }
            return "";
        }
        return null;
    }

    public static final int getLocationYOnScreen(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        int[] arr_v = new int[2];
        view0.getLocationOnScreen(arr_v);
        return arr_v[1];
    }

    public static final long get_lastClickedTime() {
        return ViewKt.a;
    }

    public static final void hideBadge(TextView textView0) {
        A.checkNotNullParameter(textView0, "<this>");
        textView0.setCompoundDrawables(null, null, null, null);
    }

    public static final boolean isGone(View view0) {
        return view0 != null && view0.getVisibility() == 8;
    }

    public static final boolean isInvisible(View view0) {
        return view0 != null && view0.getVisibility() == 4;
    }

    public static final boolean isNotVisible(View view0) {
        return !ViewKt.isVisible(view0);
    }

    public static final boolean isVisible(View view0) {
        return view0 != null && view0.getVisibility() == 0;
    }

    public static final void onClick(View view0, long v, int v1, U7.a a0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(a0, "listener");
        ViewKt.onClick$default(view0, v, v1, false, false, false, a0, 28, null);
    }

    public static final void onClick(View view0, long v, int v1, boolean z, U7.a a0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(a0, "listener");
        ViewKt.onClick$default(view0, v, v1, z, false, false, a0, 24, null);
    }

    public static final void onClick(View view0, long v, int v1, boolean z, boolean z1, U7.a a0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(a0, "listener");
        ViewKt.onClick$default(view0, v, v1, z, z1, false, a0, 16, null);
    }

    public static final void onClick(View view0, long v, int v1, boolean z, boolean z1, boolean z2, U7.a a0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(a0, "listener");
        b b0 = f.clicks(view0).filter(new a0(v1)).doOnNext(new d(10)).throttleFirst(v, TimeUnit.MILLISECONDS, c.mainThread()).observeOn(c.mainThread()).subscribe(new Pa.d(a0, 2), (net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse() ? L.ERROR_CONSUMER : L.ON_ERROR_MISSING));
        A.checkNotNullExpressionValue(b0, "subscribe(...)");
        if(z && !b0.isDisposed()) {
            Context context0 = view0.getContext();
            net.daum.android.cafe.activity.a a1 = context0 instanceof net.daum.android.cafe.activity.a ? ((net.daum.android.cafe.activity.a)context0) : null;
            if(a1 != null) {
                a1.addToDispose(b0);
            }
        }
        if(z1) {
            j.applyAccessibilityInfo$default(view0, G.getOrCreateKotlinClass(Button.class), (z2 ? net.daum.android.cafe.extension.ViewKt.onClick.2.INSTANCE : null), null, null, null, null, 60, null);
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.extension.ViewKt.onClick.2 extends FunctionReferenceImpl implements l {
            public static final net.daum.android.cafe.extension.ViewKt.onClick.2 INSTANCE;

            static {
                net.daum.android.cafe.extension.ViewKt.onClick.2.INSTANCE = new net.daum.android.cafe.extension.ViewKt.onClick.2();
            }

            public net.daum.android.cafe.extension.ViewKt.onClick.2() {
                super(1, ViewKt.class, "forceChildViewAccessibilityText", "forceChildViewAccessibilityText(Landroid/view/View;)Ljava/lang/String;", 1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((View)object0));
            }

            public final String invoke(View view0) {
                A.checkNotNullParameter(view0, "p0");
                return ViewKt.forceChildViewAccessibilityText(view0);
            }
        }

    }

    public static final void onClick(View view0, long v, U7.a a0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(a0, "listener");
        ViewKt.onClick$default(view0, v, 0, false, false, false, a0, 30, null);
    }

    public static final void onClick(View view0, U7.a a0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(a0, "listener");
        ViewKt.onClick$default(view0, 0L, 0, false, false, false, a0, 0x1F, null);
    }

    public static void onClick$default(View view0, long v, int v1, boolean z, boolean z1, boolean z2, U7.a a0, int v2, Object object0) {
        ViewKt.onClick(view0, ((v2 & 1) == 0 ? v : 500L), ((v2 & 2) == 0 ? v1 : 500), ((v2 & 4) == 0 ? z : true), ((v2 & 8) == 0 ? z1 : true), ((v2 & 16) == 0 ? z2 : false), a0);
    }

    public static final void onClickForJava(View view0, Runnable runnable0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(runnable0, "runnable");
        ViewKt.onClick$default(view0, 0L, 0, false, false, true, new P(runnable0, 1), 15, null);
    }

    public static final void setGone(View view0) {
        if(view0 != null) {
            view0.setVisibility(8);
        }
    }

    public static final void setInvisible(View view0) {
        if(view0 != null) {
            view0.setVisibility(4);
        }
    }

    public static final void setVisible(View view0) {
        if(view0 != null) {
            view0.setVisibility(0);
        }
    }

    public static final void setVisibleOrGone(View view0, boolean z) {
        if(z) {
            ViewKt.setVisible(view0);
            return;
        }
        ViewKt.setGone(view0);
    }

    public static final void setVisibleOrInVisible(View view0, boolean z) {
        if(z) {
            ViewKt.setVisible(view0);
            return;
        }
        ViewKt.setInvisible(view0);
    }

    public static final void set_lastClickedTime(long v) {
        ViewKt.a = v;
    }

    public static final void showBadge(TextView textView0, int v) {
        A.checkNotNullParameter(textView0, "<this>");
        textView0.setCompoundDrawablesWithIntrinsicBounds(v, 0, 0, 0);
        textView0.setCompoundDrawablePadding(D.dp2px(3.0f));
    }
}

