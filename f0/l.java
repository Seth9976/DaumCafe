package F0;

import android.annotation.SuppressLint;
import android.os.Build.VERSION;
import android.os.Trace;
import android.text.PrecomputedText.Params;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout.Builder;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class l implements Spannable {
    public final Spannable b;
    public final i c;
    public final int[] d;
    public final PrecomputedText e;
    public static final Object f;
    public static ExecutorService g;

    static {
        l.f = new Object();
    }

    public l(PrecomputedText precomputedText0, i i0) {
        super();
        this.b = precomputedText0;
        this.c = i0;
        this.d = null;
        if(Build.VERSION.SDK_INT < 29) {
            precomputedText0 = null;
        }
        this.e = precomputedText0;
    }

    public l(CharSequence charSequence0, i i0, int[] arr_v) {
        super();
        this.b = new SpannableString(charSequence0);
        this.c = i0;
        this.d = arr_v;
        this.e = null;
    }

    @Override
    public char charAt(int v) {
        return this.b.charAt(v);
    }

    @SuppressLint({"WrongConstant"})
    public static l create(CharSequence charSequence0, i i0) {
        l l1;
        l l0;
        PrecomputedText.Params precomputedText$Params0;
        androidx.core.util.l.checkNotNull(charSequence0);
        androidx.core.util.l.checkNotNull(i0);
        try {
            Trace.beginSection("PrecomputedText");
            if(Build.VERSION.SDK_INT < 29) {
                goto label_6;
            }
            precomputedText$Params0 = i0.e;
            if(precomputedText$Params0 == null) {
            label_6:
                ArrayList arrayList0 = new ArrayList();
                int v = charSequence0.length();
                int v1 = 0;
                while(v1 < v) {
                    int v2 = TextUtils.indexOf(charSequence0, '\n', v1, v);
                    v1 = v2 >= 0 ? v2 + 1 : v;
                    arrayList0.add(v1);
                }
                int[] arr_v = new int[arrayList0.size()];
                for(int v3 = 0; v3 < arrayList0.size(); ++v3) {
                    arr_v[v3] = (int)(((Integer)arrayList0.get(v3)));
                }
                StaticLayout.Builder.obtain(charSequence0, 0, charSequence0.length(), i0.getTextPaint(), 0x7FFFFFFF).setBreakStrategy(i0.getBreakStrategy()).setHyphenationFrequency(i0.getHyphenationFrequency()).setTextDirection(i0.getTextDirection()).build();
                l0 = new l(charSequence0, i0, arr_v);
                goto label_22;
            }
            goto label_24;
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
    label_22:
        Trace.endSection();
        return l0;
        try {
        label_24:
            l1 = new l(PrecomputedText.create(charSequence0, precomputedText$Params0), i0);
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
        return l1;
    }

    public int getParagraphCount() {
        return Build.VERSION.SDK_INT < 29 ? this.d.length : this.e.getParagraphCount();
    }

    public int getParagraphEnd(int v) {
        androidx.core.util.l.checkArgumentInRange(v, 0, this.getParagraphCount(), "paraIndex");
        return Build.VERSION.SDK_INT < 29 ? this.d[v] : this.e.getParagraphEnd(v);
    }

    public int getParagraphStart(int v) {
        androidx.core.util.l.checkArgumentInRange(v, 0, this.getParagraphCount(), "paraIndex");
        if(Build.VERSION.SDK_INT >= 29) {
            return this.e.getParagraphStart(v);
        }
        return v == 0 ? 0 : this.d[v - 1];
    }

    public i getParams() {
        return this.c;
    }

    // 去混淆评级： 低(20)
    public PrecomputedText getPrecomputedText() {
        return this.b instanceof PrecomputedText ? ((PrecomputedText)this.b) : null;
    }

    @Override  // android.text.Spanned
    public int getSpanEnd(Object object0) {
        return this.b.getSpanEnd(object0);
    }

    @Override  // android.text.Spanned
    public int getSpanFlags(Object object0) {
        return this.b.getSpanFlags(object0);
    }

    @Override  // android.text.Spanned
    public int getSpanStart(Object object0) {
        return this.b.getSpanStart(object0);
    }

    @Override  // android.text.Spanned
    public Object[] getSpans(int v, int v1, Class class0) {
        return Build.VERSION.SDK_INT < 29 ? this.b.getSpans(v, v1, class0) : this.e.getSpans(v, v1, class0);
    }

    public static Future getTextFuture(CharSequence charSequence0, i i0, Executor executor0) {
        j j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.b = i0;
        j0.c = charSequence0;
        Future future0 = new k(j0);  // 初始化器: Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V
        if(executor0 == null) {
            Object object0 = l.f;
            __monitor_enter(object0);
            try {
                if(l.g == null) {
                    l.g = Executors.newFixedThreadPool(1);
                }
                executor0 = l.g;
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        executor0.execute(((Runnable)future0));
        return future0;
    }

    @Override
    public int length() {
        return this.b.length();
    }

    @Override  // android.text.Spanned
    public int nextSpanTransition(int v, int v1, Class class0) {
        return this.b.nextSpanTransition(v, v1, class0);
    }

    @Override  // android.text.Spannable
    public void removeSpan(Object object0) {
        if(object0 instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if(Build.VERSION.SDK_INT >= 29) {
            this.e.removeSpan(object0);
            return;
        }
        this.b.removeSpan(object0);
    }

    @Override  // android.text.Spannable
    public void setSpan(Object object0, int v, int v1, int v2) {
        if(object0 instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if(Build.VERSION.SDK_INT >= 29) {
            this.e.setSpan(object0, v, v1, v2);
            return;
        }
        this.b.setSpan(object0, v, v1, v2);
    }

    @Override
    public CharSequence subSequence(int v, int v1) {
        return this.b.subSequence(v, v1);
    }

    @Override
    public String toString() {
        return this.b.toString();
    }
}

