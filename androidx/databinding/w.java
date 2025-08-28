package androidx.databinding;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Map;

public abstract class W extends a implements K1.a {
    private static final int BINDING_NUMBER_START = 8;
    public static final String BINDING_TAG_PREFIX = "binding_";
    private static final f CREATE_LIST_LISTENER = null;
    private static final f CREATE_LIVE_DATA_LISTENER = null;
    private static final f CREATE_MAP_LISTENER = null;
    private static final f CREATE_PROPERTY_LISTENER = null;
    private static final int HALTED = 2;
    private static final int REBIND = 1;
    private static final d REBIND_NOTIFIER = null;
    private static final int REBOUND = 3;
    private static final View.OnAttachStateChangeListener ROOT_REATTACHED_LISTENER;
    static int SDK_INT;
    private static final boolean USE_CHOREOGRAPHER;
    protected final h mBindingComponent;
    private Choreographer mChoreographer;
    private W mContainingBinding;
    private final Choreographer.FrameCallback mFrameCallback;
    private boolean mInLiveDataRegisterObserver;
    protected boolean mInStateFlowRegisterObserver;
    private boolean mIsExecutingPendingBindings;
    private F mLifecycleOwner;
    private Z[] mLocalFieldObservers;
    private Q mOnStartListener;
    private boolean mPendingRebind;
    private e mRebindCallbacks;
    private boolean mRebindHalted;
    private final Runnable mRebindRunnable;
    private final View mRoot;
    private Handler mUIThreadHandler;
    private static final ReferenceQueue sReferenceQueue;

    static {
        W.SDK_INT = Build.VERSION.SDK_INT;
        W.USE_CHOREOGRAPHER = true;
        W.CREATE_PROPERTY_LISTENER = new G();  // 初始化器: Ljava/lang/Object;-><init>()V
        W.CREATE_LIST_LISTENER = new H();  // 初始化器: Ljava/lang/Object;-><init>()V
        W.CREATE_MAP_LISTENER = new I();  // 初始化器: Ljava/lang/Object;-><init>()V
        W.CREATE_LIVE_DATA_LISTENER = new J();  // 初始化器: Ljava/lang/Object;-><init>()V
        W.REBIND_NOTIFIER = new K();  // 初始化器: Landroidx/databinding/d;-><init>()V
        W.sReferenceQueue = new ReferenceQueue();
        W.ROOT_REATTACHED_LISTENER = new L();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public W(Object object0, View view0, int v) {
        if(object0 != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        super();
        this.mRebindRunnable = new M(this);
        this.mPendingRebind = false;
        this.mRebindHalted = false;
        this.mLocalFieldObservers = new Z[v];
        this.mRoot = view0;
        if(Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view\'s UI Thread");
        }
        if(W.USE_CHOREOGRAPHER) {
            this.mChoreographer = Choreographer.getInstance();
            this.mFrameCallback = new N(this);
            return;
        }
        this.mFrameCallback = null;
        this.mUIThreadHandler = new Handler(Looper.myLooper());
    }

    public final void a() {
        if(this.mIsExecutingPendingBindings) {
            this.requestRebind();
            return;
        }
        if(!this.hasPendingBindings()) {
            return;
        }
        this.mIsExecutingPendingBindings = true;
        this.mRebindHalted = false;
        e e0 = this.mRebindCallbacks;
        if(e0 != null) {
            e0.notifyCallbacks(this, 1, null);
            if(this.mRebindHalted) {
                this.mRebindCallbacks.notifyCallbacks(this, 2, null);
            }
        }
        if(!this.mRebindHalted) {
            this.executeBindings();
            e e1 = this.mRebindCallbacks;
            if(e1 != null) {
                e1.notifyCallbacks(this, 3, null);
            }
        }
        this.mIsExecutingPendingBindings = false;
    }

    public static boolean access$002(W w0, boolean z) {
        w0.mRebindHalted = z;
        return z;
    }

    public static Runnable access$100(W w0) {
        return w0.mRebindRunnable;
    }

    public static boolean access$202(W w0, boolean z) {
        w0.mPendingRebind = z;
        return z;
    }

    public static void access$300() {
        Reference reference0;
        while((reference0 = W.sReferenceQueue.poll()) != null) {
            if(reference0 instanceof Z) {
                ((Z)reference0).unregister();
            }
        }
    }

    public static View access$400(W w0) {
        return w0.mRoot;
    }

    public static View.OnAttachStateChangeListener access$500() {
        return W.ROOT_REATTACHED_LISTENER;
    }

    public void addOnRebindCallback(D d0) {
        if(this.mRebindCallbacks == null) {
            this.mRebindCallbacks = new e(W.REBIND_NOTIFIER);
        }
        this.mRebindCallbacks.add(d0);
    }

    public static void b(View view0, Object[] arr_object, O o0, SparseIntArray sparseIntArray0, boolean z) {
        boolean z2;
        int v22;
        String s5;
        int v19;
        boolean z1;
        int v5;
        if(W.getBinding(view0) != null) {
            return;
        }
        Object object0 = view0.getTag();
        String s = object0 instanceof String ? ((String)object0) : null;
        if(z && s != null && s.startsWith("layout")) {
            int v = s.lastIndexOf(0x5F);
            if(v > 0) {
                int v1 = v + 1;
                int v2 = s.length();
                if(v2 != v1) {
                    int v3 = v1;
                    while(v3 < v2) {
                        if(!Character.isDigit(s.charAt(v3))) {
                            goto label_27;
                        }
                        ++v3;
                    }
                    int v4 = s.length();
                    v5 = 0;
                    while(v1 < v4) {
                        v5 = v5 * 10 + (s.charAt(v1) - 0x30);
                        ++v1;
                    }
                    if(arr_object[v5] == null) {
                        arr_object[v5] = view0;
                    }
                    if(o0 == null) {
                        v5 = -1;
                    }
                    z1 = true;
                    goto label_46;
                }
            }
        label_27:
            v5 = -1;
            z1 = false;
        }
        else if(s == null || !s.startsWith("binding_")) {
            v5 = -1;
            z1 = false;
        }
        else {
            int v6 = W.BINDING_NUMBER_START;
            int v7 = s.length();
            v5 = 0;
            while(v6 < v7) {
                v5 = v5 * 10 + (s.charAt(v6) - 0x30);
                ++v6;
            }
            if(arr_object[v5] == null) {
                arr_object[v5] = view0;
            }
            if(o0 == null) {
                v5 = -1;
            }
            z1 = true;
        }
    label_46:
        if(!z1) {
            int v8 = view0.getId();
            if(v8 > 0 && sparseIntArray0 != null) {
                int v9 = sparseIntArray0.get(v8, -1);
                if(v9 >= 0 && arr_object[v9] == null) {
                    arr_object[v9] = view0;
                }
            }
        }
        if(view0 instanceof ViewGroup) {
            int v10 = ((ViewGroup)view0).getChildCount();
            int v11 = 0;
            int v12 = 0;
            while(v11 < v10) {
                View view1 = ((ViewGroup)view0).getChildAt(v11);
                if(v5 < 0 || !(view1.getTag() instanceof String)) {
                    v19 = v10;
                }
                else {
                    String s1 = (String)view1.getTag();
                    if(s1.endsWith("_0") && s1.startsWith("layout") && s1.indexOf(0x2F) > 0) {
                        CharSequence charSequence0 = s1.subSequence(s1.indexOf(0x2F) + 1, s1.length() - 2);
                        String[] arr_s = o0.layouts[v5];
                        int v13 = v12;
                        while(true) {
                            if(v13 < arr_s.length) {
                                if(TextUtils.equals(charSequence0, arr_s[v13])) {
                                    break;
                                }
                                else {
                                    ++v13;
                                    continue;
                                }
                            }
                            v13 = -1;
                            break;
                        }
                        if(v13 >= 0) {
                            int v14 = v13 + 1;
                            int v15 = o0.indexes[v5][v13];
                            int v16 = o0.layoutIds[v5][v13];
                            String s2 = (String)((ViewGroup)view0).getChildAt(v11).getTag();
                            String s3 = s2.substring(0, s2.length() - 1);
                            int v17 = s3.length();
                            int v18 = ((ViewGroup)view0).getChildCount();
                            v19 = v10;
                            int v20 = v11 + 1;
                            int v21 = v11;
                            while(true) {
                                if(v20 >= v18) {
                                    v22 = v14;
                                    break;
                                }
                                View view2 = ((ViewGroup)view0).getChildAt(v20);
                                String s4 = view2.getTag() instanceof String ? ((String)view2.getTag()) : null;
                                if(s4 == null || !s4.startsWith(s3)) {
                                    s5 = s3;
                                    v22 = v14;
                                }
                                else {
                                    s5 = s3;
                                    v22 = v14;
                                    if(s4.length() == s2.length() && s4.charAt(s4.length() - 1) == 0x30) {
                                        break;
                                    }
                                    else {
                                        int v23 = s4.length();
                                        if(v23 != v17) {
                                            int v24 = v17;
                                            while(v24 < v23) {
                                                if(!Character.isDigit(s4.charAt(v24))) {
                                                    goto label_99;
                                                }
                                                ++v24;
                                            }
                                            v21 = v20;
                                        }
                                    }
                                }
                            label_99:
                                ++v20;
                                s3 = s5;
                                v14 = v22;
                            }
                            if(v21 == v11) {
                                arr_object[v15] = i.a.getDataBinder(null, view1, v16);
                            }
                            else {
                                int v25 = v21 - v11;
                                View[] arr_view = new View[v25 + 1];
                                for(int v26 = 0; v26 < v25 + 1; ++v26) {
                                    arr_view[v26] = ((ViewGroup)view0).getChildAt(v11 + v26);
                                }
                                arr_object[v15] = i.a.getDataBinder(null, arr_view, v16);
                                v11 += v25;
                            }
                            v12 = v22;
                            z2 = true;
                            goto label_125;
                        }
                        else {
                            v19 = v10;
                        }
                    }
                }
                z2 = false;
            label_125:
                if(!z2) {
                    W.b(view1, arr_object, o0, sparseIntArray0, false);
                }
                ++v11;
                v10 = v19;
            }
        }
    }

    public static W bind(Object object0, View view0, int v) {
        if(object0 != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        return i.a.getDataBinder(null, view0, v);
    }

    public void ensureBindingComponentIsNotNull(Class class0) {
        throw new IllegalStateException("Required DataBindingComponent is null in class " + this.getClass().getSimpleName() + ". A BindingAdapter in " + class0.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don\'t use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
    }

    public abstract void executeBindings();

    public static void executeBindingsOn(W w0) {
        w0.a();
    }

    public void executePendingBindings() {
        W w0 = this.mContainingBinding;
        if(w0 == null) {
            this.a();
            return;
        }
        w0.executePendingBindings();
    }

    public void forceExecuteBindings() {
        this.executeBindings();
    }

    public static W getBinding(View view0) {
        return view0 == null ? null : ((W)view0.getTag(Q0.a.dataBinding));
    }

    public static int getBuildSdkInt() {
        return W.SDK_INT;
    }

    public static int getColorFromResource(View view0, int v) {
        return view0.getContext().getColor(v);
    }

    public static ColorStateList getColorStateListFromResource(View view0, int v) {
        return view0.getContext().getColorStateList(v);
    }

    public static Drawable getDrawableFromResource(View view0, int v) {
        return view0.getContext().getDrawable(v);
    }

    public static Object getFrom(Map map0, Object object0) {
        return map0 == null ? null : map0.get(object0);
    }

    public static byte getFromArray(byte[] arr_b, int v) {
        return arr_b == null || v < 0 || v >= arr_b.length ? 0 : arr_b[v];
    }

    public static char getFromArray(char[] arr_c, int v) {
        return arr_c == null || v < 0 || v >= arr_c.length ? '\u0000' : arr_c[v];
    }

    public static double getFromArray(double[] arr_f, int v) {
        return arr_f == null || v < 0 || v >= arr_f.length ? 0.0 : arr_f[v];
    }

    public static float getFromArray(float[] arr_f, int v) {
        return arr_f == null || v < 0 || v >= arr_f.length ? 0.0f : arr_f[v];
    }

    public static int getFromArray(int[] arr_v, int v) {
        return arr_v == null || v < 0 || v >= arr_v.length ? 0 : arr_v[v];
    }

    public static long getFromArray(long[] arr_v, int v) {
        return arr_v == null || v < 0 || v >= arr_v.length ? 0L : arr_v[v];
    }

    public static Object getFromArray(Object[] arr_object, int v) {
        return arr_object == null || v < 0 || v >= arr_object.length ? null : arr_object[v];
    }

    public static short getFromArray(short[] arr_v, int v) {
        return arr_v == null || v < 0 || v >= arr_v.length ? 0 : arr_v[v];
    }

    public static boolean getFromArray(boolean[] arr_z, int v) {
        return arr_z == null || v < 0 || v >= arr_z.length ? false : arr_z[v];
    }

    public static int getFromList(SparseIntArray sparseIntArray0, int v) {
        return sparseIntArray0 == null || v < 0 ? 0 : sparseIntArray0.get(v);
    }

    @TargetApi(18)
    public static long getFromList(SparseLongArray sparseLongArray0, int v) {
        return sparseLongArray0 == null || v < 0 ? 0L : sparseLongArray0.get(v);
    }

    @TargetApi(16)
    public static Object getFromList(LongSparseArray longSparseArray0, int v) {
        return longSparseArray0 == null || v < 0 ? null : longSparseArray0.get(((long)v));
    }

    public static Object getFromList(SparseArray sparseArray0, int v) {
        return sparseArray0 == null || v < 0 ? null : sparseArray0.get(v);
    }

    public static Object getFromList(androidx.collection.G g0, int v) {
        return g0 == null || v < 0 ? null : g0.get(((long)v));
    }

    public static Object getFromList(List list0, int v) {
        return list0 == null || v < 0 || v >= list0.size() ? null : list0.get(v);
    }

    public static boolean getFromList(SparseBooleanArray sparseBooleanArray0, int v) {
        return sparseBooleanArray0 == null || v < 0 ? false : sparseBooleanArray0.get(v);
    }

    public F getLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public Object getObservedField(int v) {
        Z z0 = this.mLocalFieldObservers[v];
        return z0 == null ? null : z0.getTarget();
    }

    @Override  // K1.a
    public View getRoot() {
        return this.mRoot;
    }

    public void handleFieldChange(int v, Object object0, int v1) {
        if(!this.mInLiveDataRegisterObserver && !this.mInStateFlowRegisterObserver && this.onFieldChange(v, object0, v1)) {
            this.requestRebind();
        }
    }

    public abstract boolean hasPendingBindings();

    public static W inflateInternal(LayoutInflater layoutInflater0, int v, ViewGroup viewGroup0, boolean z, Object object0) {
        if(object0 != null) {
            throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        }
        return i.inflate(layoutInflater0, v, viewGroup0, z, null);
    }

    public abstract void invalidateAll();

    public static Object[] mapBindings(h h0, View view0, int v, O o0, SparseIntArray sparseIntArray0) {
        Object[] arr_object = new Object[v];
        W.b(view0, arr_object, o0, sparseIntArray0, true);
        return arr_object;
    }

    public static Object[] mapBindings(h h0, View[] arr_view, int v, O o0, SparseIntArray sparseIntArray0) {
        Object[] arr_object = new Object[v];
        for(int v1 = 0; v1 < arr_view.length; ++v1) {
            W.b(arr_view[v1], arr_object, o0, sparseIntArray0, true);
        }
        return arr_object;
    }

    public abstract boolean onFieldChange(int arg1, Object arg2, int arg3);

    public static byte parse(String s, byte b) {
        try {
            return Byte.parseByte(s);
        }
        catch(NumberFormatException unused_ex) {
            return b;
        }
    }

    public static char parse(String s, char c) {
        return s == null || s.isEmpty() ? c : s.charAt(0);
    }

    public static double parse(String s, double f) {
        try {
            return Double.parseDouble(s);
        }
        catch(NumberFormatException unused_ex) {
            return f;
        }
    }

    public static float parse(String s, float f) {
        try {
            return Float.parseFloat(s);
        }
        catch(NumberFormatException unused_ex) {
            return f;
        }
    }

    public static int parse(String s, int v) {
        try {
            return Integer.parseInt(s);
        }
        catch(NumberFormatException unused_ex) {
            return v;
        }
    }

    public static long parse(String s, long v) {
        try {
            return Long.parseLong(s);
        }
        catch(NumberFormatException unused_ex) {
            return v;
        }
    }

    public static short parse(String s, short v) {
        try {
            return Short.parseShort(s);
        }
        catch(NumberFormatException unused_ex) {
            return v;
        }
    }

    public static boolean parse(String s, boolean z) {
        return s == null ? z : Boolean.parseBoolean(s);
    }

    public void registerTo(int v, Object object0, f f0) {
        if(object0 == null) {
            return;
        }
        Z z0 = this.mLocalFieldObservers[v];
        if(z0 == null) {
            z0 = f0.create(this, v, W.sReferenceQueue);
            this.mLocalFieldObservers[v] = z0;
            F f1 = this.mLifecycleOwner;
            if(f1 != null) {
                z0.setLifecycleOwner(f1);
            }
        }
        z0.setTarget(object0);
    }

    public void removeOnRebindCallback(D d0) {
        e e0 = this.mRebindCallbacks;
        if(e0 != null) {
            e0.remove(d0);
        }
    }

    public void requestRebind() {
        W w0 = this.mContainingBinding;
        if(w0 != null) {
            w0.requestRebind();
            return;
        }
        if(this.mLifecycleOwner != null && !this.mLifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            return;
        }
        __monitor_enter(this);
        if(this.mPendingRebind) {
            __monitor_exit(this);
            return;
        }
        this.mPendingRebind = true;
        __monitor_exit(this);
        if(W.USE_CHOREOGRAPHER) {
            this.mChoreographer.postFrameCallback(this.mFrameCallback);
            return;
        }
        this.mUIThreadHandler.post(this.mRebindRunnable);
    }

    public static byte safeUnbox(Byte byte0) {
        return byte0 == null ? 0 : ((byte)byte0);
    }

    public static char safeUnbox(Character character0) {
        return character0 == null ? '\u0000' : character0.charValue();
    }

    public static double safeUnbox(Double double0) {
        return double0 == null ? 0.0 : ((double)double0);
    }

    public static float safeUnbox(Float float0) {
        return float0 == null ? 0.0f : ((float)float0);
    }

    public static int safeUnbox(Integer integer0) {
        return integer0 == null ? 0 : ((int)integer0);
    }

    public static long safeUnbox(Long long0) {
        return long0 == null ? 0L : ((long)long0);
    }

    public static short safeUnbox(Short short0) {
        return short0 == null ? 0 : ((short)short0);
    }

    public static boolean safeUnbox(Boolean boolean0) {
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    public static void setBindingInverseListener(W w0, j j0, S s0) {
        if(j0 != s0) {
            if(j0 != null) {
                w0.removeOnPropertyChangedCallback(((S)j0));
            }
            if(s0 != null) {
                w0.addOnPropertyChangedCallback(s0);
            }
        }
    }

    public void setContainedBinding(W w0) {
        if(w0 != null) {
            w0.mContainingBinding = this;
        }
    }

    public void setLifecycleOwner(F f0) {
        if(f0 instanceof androidx.fragment.app.J) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment\'s view lifecycle");
        }
        F f1 = this.mLifecycleOwner;
        if(f1 == f0) {
            return;
        }
        if(f1 != null) {
            f1.getLifecycle().removeObserver(this.mOnStartListener);
        }
        this.mLifecycleOwner = f0;
        if(f0 != null) {
            if(this.mOnStartListener == null) {
                this.mOnStartListener = new Q(this);
            }
            f0.getLifecycle().addObserver(this.mOnStartListener);
        }
        Z[] arr_z = this.mLocalFieldObservers;
        for(int v = 0; v < arr_z.length; ++v) {
            Z z0 = arr_z[v];
            if(z0 != null) {
                z0.setLifecycleOwner(f0);
            }
        }
    }

    public void setRootTag(View view0) {
        view0.setTag(Q0.a.dataBinding, this);
    }

    public void setRootTag(View[] arr_view) {
        for(int v = 0; v < arr_view.length; ++v) {
            arr_view[v].setTag(Q0.a.dataBinding, this);
        }
    }

    @TargetApi(16)
    public static void setTo(LongSparseArray longSparseArray0, int v, Object object0) {
        if(longSparseArray0 != null && v >= 0 && v < longSparseArray0.size()) {
            longSparseArray0.put(((long)v), object0);
        }
    }

    public static void setTo(SparseArray sparseArray0, int v, Object object0) {
        if(sparseArray0 != null && v >= 0 && v < sparseArray0.size()) {
            sparseArray0.put(v, object0);
        }
    }

    public static void setTo(SparseBooleanArray sparseBooleanArray0, int v, boolean z) {
        if(sparseBooleanArray0 != null && v >= 0 && v < sparseBooleanArray0.size()) {
            sparseBooleanArray0.put(v, z);
        }
    }

    public static void setTo(SparseIntArray sparseIntArray0, int v, int v1) {
        if(sparseIntArray0 != null && v >= 0 && v < sparseIntArray0.size()) {
            sparseIntArray0.put(v, v1);
        }
    }

    @TargetApi(18)
    public static void setTo(SparseLongArray sparseLongArray0, int v, long v1) {
        if(sparseLongArray0 != null && v >= 0 && v < sparseLongArray0.size()) {
            sparseLongArray0.put(v, v1);
        }
    }

    public static void setTo(androidx.collection.G g0, int v, Object object0) {
        if(g0 != null && v >= 0 && v < g0.size()) {
            g0.put(((long)v), object0);
        }
    }

    public static void setTo(List list0, int v, Object object0) {
        if(list0 != null && v >= 0 && v < list0.size()) {
            list0.set(v, object0);
        }
    }

    public static void setTo(Map map0, Object object0, Object object1) {
        if(map0 == null) {
            return;
        }
        map0.put(object0, object1);
    }

    public static void setTo(byte[] arr_b, int v, byte b) {
        if(arr_b != null && v >= 0 && v < arr_b.length) {
            arr_b[v] = b;
        }
    }

    public static void setTo(char[] arr_c, int v, char c) {
        if(arr_c != null && v >= 0 && v < arr_c.length) {
            arr_c[v] = c;
        }
    }

    public static void setTo(double[] arr_f, int v, double f) {
        if(arr_f != null && v >= 0 && v < arr_f.length) {
            arr_f[v] = f;
        }
    }

    public static void setTo(float[] arr_f, int v, float f) {
        if(arr_f != null && v >= 0 && v < arr_f.length) {
            arr_f[v] = f;
        }
    }

    public static void setTo(int[] arr_v, int v, int v1) {
        if(arr_v != null && v >= 0 && v < arr_v.length) {
            arr_v[v] = v1;
        }
    }

    public static void setTo(long[] arr_v, int v, long v1) {
        if(arr_v != null && v >= 0 && v < arr_v.length) {
            arr_v[v] = v1;
        }
    }

    public static void setTo(Object[] arr_object, int v, Object object0) {
        if(arr_object != null && v >= 0 && v < arr_object.length) {
            arr_object[v] = object0;
        }
    }

    public static void setTo(short[] arr_v, int v, short v1) {
        if(arr_v != null && v >= 0 && v < arr_v.length) {
            arr_v[v] = v1;
        }
    }

    public static void setTo(boolean[] arr_z, int v, boolean z) {
        if(arr_z != null && v >= 0 && v < arr_z.length) {
            arr_z[v] = z;
        }
    }

    public abstract boolean setVariable(int arg1, Object arg2);

    public void unbind() {
        Z[] arr_z = this.mLocalFieldObservers;
        for(int v = 0; v < arr_z.length; ++v) {
            Z z0 = arr_z[v];
            if(z0 != null) {
                z0.unregister();
            }
        }
    }

    public boolean unregisterFrom(int v) {
        Z z0 = this.mLocalFieldObservers[v];
        return z0 == null ? false : z0.unregister();
    }

    public boolean updateLiveDataRegistration(int v, androidx.lifecycle.S s0) {
        try {
            this.mInLiveDataRegisterObserver = true;
            boolean z = this.updateRegistration(v, s0, W.CREATE_LIVE_DATA_LISTENER);
            this.mInLiveDataRegisterObserver = false;
            return z;
        }
        catch(Throwable throwable0) {
            this.mInLiveDataRegisterObserver = false;
            throw throwable0;
        }
    }

    public boolean updateRegistration(int v, o o0) {
        return this.updateRegistration(v, o0, W.CREATE_PROPERTY_LISTENER);
    }

    public boolean updateRegistration(int v, w w0) {
        return this.updateRegistration(v, w0, W.CREATE_LIST_LISTENER);
    }

    public boolean updateRegistration(int v, z z0) {
        return this.updateRegistration(v, z0, W.CREATE_MAP_LISTENER);
    }

    public boolean updateRegistration(int v, Object object0, f f0) {
        if(object0 == null) {
            return this.unregisterFrom(v);
        }
        Z z0 = this.mLocalFieldObservers[v];
        if(z0 == null) {
            this.registerTo(v, object0, f0);
            return true;
        }
        if(z0.getTarget() == object0) {
            return false;
        }
        this.unregisterFrom(v);
        this.registerTo(v, object0, f0);
        return true;
    }
}

