package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.collection.z0;
import androidx.compose.animation.j0;
import androidx.core.os.u;
import androidx.core.util.l;
import androidx.core.view.G0;
import androidx.core.view.S;
import androidx.core.view.T;
import androidx.core.view.U;
import androidx.core.view.W;
import androidx.core.view.h0;
import androidx.customview.view.AbsSavedState;
import com.bumptech.glide.h;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import y1.a;
import y1.b;
import y1.d;

public class RecyclerView extends ViewGroup implements T, U, h0 {
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public Parcelable c;

        static {
            SavedState.CREATOR = new q1();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            if(classLoader0 == null) {
                classLoader0 = f1.class.getClassLoader();
            }
            this.c = parcel0.readParcelable(classLoader0);
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            parcel0.writeParcelable(this.c, 0);
        }
    }

    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = false;
    static final boolean ALLOW_THREAD_GAP_WORK = false;
    private static final float DECELERATION_RATE = 0.0f;
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final long FOREVER_NS = 0x7FFFFFFFFFFFFFFFL;
    public static final int HORIZONTAL = 0;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = null;
    static final int MAX_SCROLL_DURATION = 2000;
    private static final int[] NESTED_SCROLLING_ATTRS = null;
    public static final long NO_ID = -1L;
    public static final int NO_POSITION = -1;
    static final boolean POST_UPDATES_ON_ANIMATION = false;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = 0x80000000;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    B1 mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    Q0 mAdapter;
    c mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private T0 mChildDrawingOrderCallback;
    p mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private U0 mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    Z mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private j1 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    Y0 mItemAnimator;
    private W0 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    f1 mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final p1 mObserver;
    private List mOnChildAttachStateListeners;
    private i1 mOnFlingListener;
    private final ArrayList mOnItemTouchListeners;
    final List mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    X mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final n1 mRecycler;
    o1 mRecyclerListener;
    final List mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private k1 mScrollListener;
    private List mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private W mScrollingChildHelper;
    final v1 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final y1 mViewFlinger;
    private final Y1 mViewInfoProcessCallback;
    final Z1 mViewInfoStore;
    static boolean sDebugAssertionsEnabled = false;
    static final w1 sDefaultEdgeEffectFactory = null;
    static final Interpolator sQuinticInterpolator = null;
    static boolean sVerboseLoggingEnabled = false;

    static {
        RecyclerView.NESTED_SCROLLING_ATTRS = new int[]{0x1010436};
        RecyclerView.DECELERATION_RATE = 2.358202f;
        RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST = false;
        RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
        RecyclerView.POST_UPDATES_ON_ANIMATION = true;
        RecyclerView.ALLOW_THREAD_GAP_WORK = true;
        RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
        RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD = false;
        RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        RecyclerView.sQuinticInterpolator = new L0();  // 初始化器: Ljava/lang/Object;-><init>()V
        RecyclerView.sDefaultEdgeEffectFactory = new w1();  // 初始化器: Landroidx/recyclerview/widget/U0;-><init>()V
    }

    public RecyclerView(Context context0) {
        this(context0, null);
    }

    public RecyclerView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.recyclerViewStyle);
    }

    public RecyclerView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        Constructor constructor0;
        Object[] arr_object;
        this.mObserver = new p1(this);
        this.mRecycler = new n1(this);
        this.mViewInfoStore = new Z1();
        this.mUpdateChildViewsRunnable = new J0(this);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList();
        this.mOnItemTouchListeners = new ArrayList();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = RecyclerView.sDefaultEdgeEffectFactory;
        this.mItemAnimator = new F();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = 1.401298E-45f;
        this.mScaledVerticalScrollFactor = 1.401298E-45f;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new y1(this);
        this.mPrefetchRegistry = RecyclerView.ALLOW_THREAD_GAP_WORK ? new X() : null;  // 初始化器: Ljava/lang/Object;-><init>()V
        this.mState = new v1();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new Z0(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new K0(this);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new M0(this);
        this.setScrollContainer(true);
        this.setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
        this.mTouchSlop = viewConfiguration0.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = androidx.core.view.K0.getScaledHorizontalScrollFactor(viewConfiguration0, context0);
        this.mScaledVerticalScrollFactor = androidx.core.view.K0.getScaledVerticalScrollFactor(viewConfiguration0, context0);
        this.mMinFlingVelocity = viewConfiguration0.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration0.getScaledMaximumFlingVelocity();
        this.mPhysicalCoef = context0.getResources().getDisplayMetrics().density * 51890.199219f;
        this.setWillNotDraw(this.getOverScrollMode() == 2);
        this.mItemAnimator.a = this.mItemAnimatorListener;
        this.initAdapterManager();
        this.mChildHelper = new p(new N0(this));
        if(G0.getImportantForAutofill(this) == 0) {
            G0.setImportantForAutofill(this, 8);
        }
        if(G0.getImportantForAccessibility(this) == 0) {
            G0.setImportantForAccessibility(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager)this.getContext().getSystemService("accessibility");
        this.setAccessibilityDelegateCompat(new B1(this));
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, d.RecyclerView, v, 0);
        G0.saveAttributeDataForStyleable(this, context0, d.RecyclerView, attributeSet0, typedArray0, v, 0);
        String s = typedArray0.getString(d.RecyclerView_layoutManager);
        if(typedArray0.getInt(d.RecyclerView_android_descendantFocusability, -1) == -1) {
            this.setDescendantFocusability(0x40000);
        }
        this.mClipToPadding = typedArray0.getBoolean(d.RecyclerView_android_clipToPadding, true);
        boolean z = typedArray0.getBoolean(d.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z;
        if(z) {
            this.initFastScroller(((StateListDrawable)typedArray0.getDrawable(d.RecyclerView_fastScrollVerticalThumbDrawable)), typedArray0.getDrawable(d.RecyclerView_fastScrollVerticalTrackDrawable), ((StateListDrawable)typedArray0.getDrawable(d.RecyclerView_fastScrollHorizontalThumbDrawable)), typedArray0.getDrawable(d.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArray0.recycle();
        if(s != null) {
            String s1 = s.trim();
            if(!s1.isEmpty()) {
                if(s1.charAt(0) == 46) {
                    s1 = context0.getPackageName() + s1;
                }
                else if(!s1.contains(".")) {
                    s1 = RecyclerView.class.getPackage().getName() + '.' + s1;
                }
                try {
                    Class class0 = Class.forName(s1, false, (this.isInEditMode() ? this.getClass().getClassLoader() : context0.getClassLoader())).asSubclass(f1.class);
                    try {
                        arr_object = null;
                        constructor0 = class0.getConstructor(RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        arr_object = new Object[]{context0, attributeSet0, v, 0};
                    }
                    catch(NoSuchMethodException noSuchMethodException0) {
                        try {
                            constructor0 = class0.getConstructor(null);
                        }
                        catch(NoSuchMethodException noSuchMethodException1) {
                            noSuchMethodException1.initCause(noSuchMethodException0);
                            throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Error creating LayoutManager " + s1, noSuchMethodException1);
                        }
                    }
                    constructor0.setAccessible(true);
                    this.setLayoutManager(((f1)constructor0.newInstance(arr_object)));
                    goto label_105;
                }
                catch(ClassNotFoundException classNotFoundException0) {
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s1, invocationTargetException0);
                }
                catch(InstantiationException instantiationException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s1, instantiationException0);
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Cannot access non-public constructor " + s1, illegalAccessException0);
                }
                catch(ClassCastException classCastException0) {
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Class is not a LayoutManager " + s1, classCastException0);
                }
                throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Unable to find LayoutManager " + s1, classNotFoundException0);
            }
        }
    label_105:
        TypedArray typedArray1 = context0.obtainStyledAttributes(attributeSet0, RecyclerView.NESTED_SCROLLING_ATTRS, v, 0);
        G0.saveAttributeDataForStyleable(this, context0, RecyclerView.NESTED_SCROLLING_ATTRS, attributeSet0, typedArray1, v, 0);
        boolean z1 = typedArray1.getBoolean(0, true);
        typedArray1.recycle();
        this.setNestedScrollingEnabled(z1);
        M0.a.setPoolingContainer(this, true);
    }

    public final void a(z1 z10) {
        View view0 = z10.itemView;
        boolean z = view0.getParent() == this;
        z1 z11 = this.getChildViewHolder(view0);
        this.mRecycler.l(z11);
        if(z10.isTmpDetached()) {
            this.mChildHelper.b(view0, -1, view0.getLayoutParams(), true);
            return;
        }
        if(!z) {
            this.mChildHelper.a(view0, -1, true);
            return;
        }
        p p0 = this.mChildHelper;
        int v = p0.a.indexOfChild(view0);
        if(v < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view0);
        }
        p0.b.h(v);
        p0.c.add(view0);
        p0.a.onEnteredHiddenState(view0);
    }

    public void absorbGlows(int v, int v1) {
        if(v < 0) {
            this.ensureLeftGlow();
            if(this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-v);
            }
        }
        else if(v > 0) {
            this.ensureRightGlow();
            if(this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(v);
            }
        }
        if(v1 < 0) {
            this.ensureTopGlow();
            if(this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-v1);
            }
        }
        else if(v1 > 0) {
            this.ensureBottomGlow();
            if(this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(v1);
            }
        }
        if(v != 0 || v1 != 0) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    public static void access$500(RecyclerView recyclerView0, int v, int v1) {
        recyclerView0.setMeasuredDimension(v, v1);
    }

    @Override  // android.view.ViewGroup
    public void addFocusables(ArrayList arrayList0, int v, int v1) {
        super.addFocusables(arrayList0, v, v1);
    }

    public void addItemDecoration(a1 a10) {
        this.addItemDecoration(a10, -1);
    }

    public void addItemDecoration(a1 a10, int v) {
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if(this.mItemDecorations.isEmpty()) {
            this.setWillNotDraw(false);
        }
        if(v < 0) {
            this.mItemDecorations.add(a10);
        }
        else {
            this.mItemDecorations.add(v, a10);
        }
        this.markItemDecorInsetsDirty();
        this.requestLayout();
    }

    public void addOnChildAttachStateChangeListener(h1 h10) {
        if(this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(h10);
    }

    public void addOnItemTouchListener(j1 j10) {
        this.mOnItemTouchListeners.add(j10);
    }

    public void addOnScrollListener(k1 k10) {
        if(this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(k10);
    }

    public void addRecyclerListener(o1 o10) {
        l.checkArgument(o10 != null, "\'listener\' arg cannot be null.");
        this.mRecyclerListeners.add(o10);
    }

    public void animateAppearance(z1 z10, X0 x00, X0 x01) {
        z10.setIsRecyclable(false);
        if(this.mItemAnimator.animateAppearance(z10, x00, x01)) {
            this.postAnimationRunner();
        }
    }

    public void animateDisappearance(z1 z10, X0 x00, X0 x01) {
        this.a(z10);
        z10.setIsRecyclable(false);
        if(this.mItemAnimator.animateDisappearance(z10, x00, x01)) {
            this.postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String s) {
        if(!this.isComputingLayout()) {
            throw s == null ? new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling"))) : new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, j0.s(s)));
        }
    }

    public void assertNotInLayoutOrScroll(String s) {
        if(this.isComputingLayout()) {
            throw s == null ? new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling"))) : new IllegalStateException(s);
        }
        if(this.mDispatchScrollCounter > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder(""))));
        }
    }

    public static int b(int v, EdgeEffect edgeEffect0, EdgeEffect edgeEffect1, int v1) {
        if(v > 0 && edgeEffect0 != null && androidx.core.widget.l.getDistance(edgeEffect0) != 0.0f) {
            int v2 = Math.round(androidx.core.widget.l.onPullDistance(edgeEffect0, ((float)(-v)) * 4.0f / ((float)v1), 0.5f) * (((float)(-v1)) / 4.0f));
            if(v2 != v) {
                edgeEffect0.finish();
            }
            return v - v2;
        }
        if(v < 0 && edgeEffect1 != null && androidx.core.widget.l.getDistance(edgeEffect1) != 0.0f) {
            int v3 = Math.round(androidx.core.widget.l.onPullDistance(edgeEffect1, ((float)v) * 4.0f / ((float)v1), 0.5f) * (((float)v1) / 4.0f));
            if(v3 != v) {
                edgeEffect1.finish();
            }
            return v - v3;
        }
        return v;
    }

    public final void c() {
        int v1;
        boolean z = true;
        this.mState.a(1);
        this.fillRemainingScrollValues(this.mState);
        this.mState.j = false;
        this.startInterceptRequestLayout();
        this.mViewInfoStore.a.clear();
        this.mViewInfoStore.b.clear();
        this.onEnterLayoutOrScroll();
        this.i();
        z1 z10 = null;
        View view0 = !this.mPreserveFocusAfterLayout || !this.hasFocus() || this.mAdapter == null ? null : this.getFocusedChild();
        if(view0 != null) {
            z10 = this.findContainingViewHolder(view0);
        }
        long v = -1L;
        if(z10 == null) {
            this.mState.n = -1L;
            this.mState.m = -1;
            this.mState.o = -1;
        }
        else {
            v1 v10 = this.mState;
            if(this.mAdapter.hasStableIds()) {
                v = z10.getItemId();
            }
            v10.n = v;
            v1 v11 = this.mState;
            if(this.mDataSetHasChangedAfterLayout) {
                v1 = -1;
            }
            else {
                v1 = z10.isRemoved() ? z10.mOldPosition : z10.getAbsoluteAdapterPosition();
            }
            v11.m = v1;
            v1 v12 = this.mState;
            View view1 = z10.itemView;
            int v2 = view1.getId();
            while(!view1.isFocused() && view1 instanceof ViewGroup && view1.hasFocus()) {
                view1 = ((ViewGroup)view1).getFocusedChild();
                if(view1.getId() != -1) {
                    v2 = view1.getId();
                }
            }
            v12.o = v2;
        }
        v1 v13 = this.mState;
        if(!v13.k || !this.mItemsChanged) {
            z = false;
        }
        v13.i = z;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        v13.h = v13.l;
        v13.f = this.mAdapter.getItemCount();
        this.f(this.mMinMaxLayoutPositions);
        if(this.mState.k) {
            int v3 = this.mChildHelper.d();
            for(int v4 = 0; v4 < v3; ++v4) {
                z1 z11 = RecyclerView.getChildViewHolderInt(this.mChildHelper.c(v4));
                if(!z11.shouldIgnore() && (!z11.isInvalid() || this.mAdapter.hasStableIds())) {
                    Y0 y00 = this.mItemAnimator;
                    int v5 = Y0.a(z11);
                    List list0 = z11.getUnmodifiedPayloads();
                    X0 x00 = y00.recordPreLayoutInformation(this.mState, z11, v5, list0);
                    z0 z00 = this.mViewInfoStore.a;
                    X1 x10 = (X1)z00.get(z11);
                    if(x10 == null) {
                        x10 = X1.a();
                        z00.put(z11, x10);
                    }
                    x10.b = x00;
                    x10.a |= 4;
                    if(this.mState.i && z11.isUpdated() && !z11.isRemoved() && !z11.shouldIgnore() && !z11.isInvalid()) {
                        long v6 = this.getChangedHolderKey(z11);
                        this.mViewInfoStore.b.put(v6, z11);
                    }
                }
            }
        }
        if(this.mState.l) {
            this.saveOldPositions();
            boolean z1 = this.mState.g;
            this.mState.g = false;
            this.mLayout.onLayoutChildren(this.mRecycler, this.mState);
            this.mState.g = z1;
            for(int v7 = 0; v7 < this.mChildHelper.d(); ++v7) {
                z1 z12 = RecyclerView.getChildViewHolderInt(this.mChildHelper.c(v7));
                if(!z12.shouldIgnore()) {
                    X1 x11 = (X1)this.mViewInfoStore.a.get(z12);
                    if(x11 == null || (x11.a & 4) == 0) {
                        int v8 = Y0.a(z12);
                        boolean z2 = z12.hasAnyOfTheFlags(0x2000);
                        if(!z2) {
                            v8 |= 0x1000;
                        }
                        Y0 y01 = this.mItemAnimator;
                        List list1 = z12.getUnmodifiedPayloads();
                        X0 x01 = y01.recordPreLayoutInformation(this.mState, z12, v8, list1);
                        if(z2) {
                            this.recordAnimationInfoIfBouncedHiddenView(z12, x01);
                        }
                        else {
                            z0 z01 = this.mViewInfoStore.a;
                            X1 x12 = (X1)z01.get(z12);
                            if(x12 == null) {
                                x12 = X1.a();
                                z01.put(z12, x12);
                            }
                            x12.a |= 2;
                            x12.b = x01;
                        }
                    }
                }
            }
        }
        this.clearOldPositions();
        this.onExitLayoutOrScroll();
        this.stopInterceptRequestLayout(false);
        this.mState.e = 2;
    }

    public boolean canReuseUpdatedViewHolder(z1 z10) {
        return this.mItemAnimator == null || this.mItemAnimator.canReuseUpdatedViewHolder(z10, z10.getUnmodifiedPayloads());
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof g1 && this.mLayout.checkLayoutParams(((g1)viewGroup$LayoutParams0));
    }

    public static void clearNestedRecyclerViewIfNotNested(z1 z10) {
        WeakReference weakReference0 = z10.mNestedRecyclerView;
        if(weakReference0 != null) {
            for(View view0 = (View)weakReference0.get(); view0 != null; view0 = viewParent0 instanceof View ? ((View)viewParent0) : null) {
                if(view0 == z10.itemView) {
                    return;
                }
                ViewParent viewParent0 = view0.getParent();
            }
            z10.mNestedRecyclerView = null;
        }
    }

    public void clearOldPositions() {
        int v = this.mChildHelper.a.getChildCount();
        for(int v2 = 0; v2 < v; ++v2) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v2));
            if(!z10.shouldIgnore()) {
                z10.clearOldPosition();
            }
        }
        n1 n10 = this.mRecycler;
        ArrayList arrayList0 = n10.c;
        int v3 = arrayList0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            ((z1)arrayList0.get(v4)).clearOldPosition();
        }
        ArrayList arrayList1 = n10.a;
        int v5 = arrayList1.size();
        for(int v6 = 0; v6 < v5; ++v6) {
            ((z1)arrayList1.get(v6)).clearOldPosition();
        }
        ArrayList arrayList2 = n10.b;
        if(arrayList2 != null) {
            int v7 = arrayList2.size();
            for(int v1 = 0; v1 < v7; ++v1) {
                ((z1)n10.b.get(v1)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List list0 = this.mOnChildAttachStateListeners;
        if(list0 != null) {
            list0.clear();
        }
    }

    public void clearOnScrollListeners() {
        List list0 = this.mScrollListeners;
        if(list0 != null) {
            list0.clear();
        }
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeHorizontalScrollExtent() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return 0;
        }
        return f10.canScrollHorizontally() ? this.mLayout.computeHorizontalScrollExtent(this.mState) : 0;
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeHorizontalScrollOffset() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return 0;
        }
        return f10.canScrollHorizontally() ? this.mLayout.computeHorizontalScrollOffset(this.mState) : 0;
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeHorizontalScrollRange() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return 0;
        }
        return f10.canScrollHorizontally() ? this.mLayout.computeHorizontalScrollRange(this.mState) : 0;
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeVerticalScrollExtent() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return 0;
        }
        return f10.canScrollVertically() ? this.mLayout.computeVerticalScrollExtent(this.mState) : 0;
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeVerticalScrollOffset() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return 0;
        }
        return f10.canScrollVertically() ? this.mLayout.computeVerticalScrollOffset(this.mState) : 0;
    }

    @Override  // androidx.core.view.h0, android.view.View
    public int computeVerticalScrollRange() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return 0;
        }
        return f10.canScrollVertically() ? this.mLayout.computeVerticalScrollRange(this.mState) : 0;
    }

    public void considerReleasingGlowsOnScroll(int v, int v1) {
        boolean z;
        if(this.mLeftGlow == null || this.mLeftGlow.isFinished() || v <= 0) {
            z = false;
        }
        else {
            this.mLeftGlow.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        if(this.mRightGlow != null && !this.mRightGlow.isFinished() && v < 0) {
            this.mRightGlow.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        if(this.mTopGlow != null && !this.mTopGlow.isFinished() && v1 > 0) {
            this.mTopGlow.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        if(this.mBottomGlow != null && !this.mBottomGlow.isFinished() && v1 < 0) {
            this.mBottomGlow.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if(z) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    public int consumeFlingInHorizontalStretch(int v) {
        return RecyclerView.b(v, this.mLeftGlow, this.mRightGlow, this.getWidth());
    }

    public int consumeFlingInVerticalStretch(int v) {
        return RecyclerView.b(v, this.mTopGlow, this.mBottomGlow, this.getHeight());
    }

    public void consumePendingUpdateOperations() {
        if(this.mFirstLayoutComplete && !this.mDataSetHasChangedAfterLayout) {
            if(!this.mAdapterHelper.g()) {
                return;
            }
            c c0 = this.mAdapterHelper;
            if((c0.f & 4) != 0 && (c0.f & 11) == 0) {
                u.beginSection("RV PartialInvalidate");
                this.startInterceptRequestLayout();
                this.onEnterLayoutOrScroll();
                this.mAdapterHelper.i();
                if(!this.mLayoutWasDefered) {
                    int v = this.mChildHelper.d();
                    for(int v1 = 0; true; ++v1) {
                        if(v1 >= v) {
                            this.mAdapterHelper.b();
                            break;
                        }
                        z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.c(v1));
                        if(z10 != null && !z10.shouldIgnore() && z10.isUpdated()) {
                            this.dispatchLayout();
                            break;
                        }
                    }
                }
                this.stopInterceptRequestLayout(true);
                this.onExitLayoutOrScroll();
                u.endSection();
                return;
            }
            if(c0.g()) {
                u.beginSection("RV FullInvalidate");
                this.dispatchLayout();
                u.endSection();
            }
            return;
        }
        u.beginSection("RV FullInvalidate");
        this.dispatchLayout();
        u.endSection();
    }

    public final void d() {
        this.startInterceptRequestLayout();
        this.onEnterLayoutOrScroll();
        this.mState.a(6);
        this.mAdapterHelper.c();
        this.mState.f = this.mAdapter.getItemCount();
        this.mState.d = 0;
        if(this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable0 = this.mPendingSavedState.c;
            if(parcelable0 != null) {
                this.mLayout.onRestoreInstanceState(parcelable0);
            }
            this.mPendingSavedState = null;
        }
        this.mState.h = false;
        this.mLayout.onLayoutChildren(this.mRecycler, this.mState);
        this.mState.g = false;
        this.mState.k = this.mState.k && this.mItemAnimator != null;
        this.mState.e = 4;
        this.onExitLayoutOrScroll();
        this.stopInterceptRequestLayout(false);
    }

    public void defaultOnMeasure(int v, int v1) {
        int v2 = this.getPaddingLeft();
        int v3 = f1.chooseSize(v, this.getPaddingRight() + v2, G0.getMinimumWidth(this));
        int v4 = this.getPaddingTop();
        this.setMeasuredDimension(v3, f1.chooseSize(v1, this.getPaddingBottom() + v4, G0.getMinimumHeight(this)));
    }

    public void dispatchChildAttached(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        Q0 q00 = this.mAdapter;
        if(q00 != null && z10 != null) {
            q00.onViewAttachedToWindow(z10);
        }
        List list0 = this.mOnChildAttachStateListeners;
        if(list0 != null) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                ((h1)this.mOnChildAttachStateListeners.get(v)).onChildViewAttachedToWindow(view0);
            }
        }
    }

    public void dispatchChildDetached(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        Q0 q00 = this.mAdapter;
        if(q00 != null && z10 != null) {
            q00.onViewDetachedFromWindow(z10);
        }
        List list0 = this.mOnChildAttachStateListeners;
        if(list0 != null) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                ((h1)this.mOnChildAttachStateListeners.get(v)).onChildViewDetachedFromWindow(view0);
            }
        }
    }

    public void dispatchLayout() {
        if(this.mAdapter == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if(this.mLayout == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        int v = 0;
        this.mState.j = false;
        boolean z = this.mLastAutoMeasureSkippedDueToExact && (this.mLastAutoMeasureNonExactMeasuredWidth != this.getWidth() || this.mLastAutoMeasureNonExactMeasuredHeight != this.getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if(this.mState.e == 1) {
            this.c();
            this.mLayout.setExactMeasureSpecsFrom(this);
            this.d();
        }
        else if(!this.mAdapterHelper.c.isEmpty() && !this.mAdapterHelper.b.isEmpty() || z || this.mLayout.getWidth() != this.getWidth() || this.mLayout.getHeight() != this.getHeight()) {
            this.mLayout.setExactMeasureSpecsFrom(this);
            this.d();
        }
        else {
            this.mLayout.setExactMeasureSpecsFrom(this);
        }
        this.mState.a(4);
        this.startInterceptRequestLayout();
        this.onEnterLayoutOrScroll();
        this.mState.e = 1;
        View view0 = null;
        if(this.mState.k) {
            for(int v1 = this.mChildHelper.d() - 1; v1 >= 0; --v1) {
                z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.c(v1));
                if(!z10.shouldIgnore()) {
                    long v2 = this.getChangedHolderKey(z10);
                    X0 x00 = this.mItemAnimator.recordPostLayoutInformation(this.mState, z10);
                    z1 z11 = (z1)this.mViewInfoStore.b.get(v2);
                    if(z11 == null || z11.shouldIgnore()) {
                        this.mViewInfoStore.a(z10, x00);
                    }
                    else {
                        X1 x10 = (X1)this.mViewInfoStore.a.get(z11);
                        boolean z1 = x10 != null && (x10.a & 1) != 0;
                        X1 x11 = (X1)this.mViewInfoStore.a.get(z10);
                        boolean z2 = x11 != null && (x11.a & 1) != 0;
                        if(!z1 || z11 != z10) {
                            X0 x01 = this.mViewInfoStore.b(z11, 4);
                            this.mViewInfoStore.a(z10, x00);
                            X0 x02 = this.mViewInfoStore.b(z10, 8);
                            if(x01 == null) {
                                int v3 = this.mChildHelper.d();
                                for(int v4 = 0; v4 < v3; ++v4) {
                                    z1 z12 = RecyclerView.getChildViewHolderInt(this.mChildHelper.c(v4));
                                    if(z12 != z10 && this.getChangedHolderKey(z12) == v2) {
                                        if(this.mAdapter != null && this.mAdapter.hasStableIds()) {
                                            StringBuilder stringBuilder0 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                            stringBuilder0.append(z12);
                                            stringBuilder0.append(" \n View Holder 2:");
                                            stringBuilder0.append(z10);
                                            throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, stringBuilder0));
                                        }
                                        StringBuilder stringBuilder1 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                        stringBuilder1.append(z12);
                                        stringBuilder1.append(" \n View Holder 2:");
                                        stringBuilder1.append(z10);
                                        throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, stringBuilder1));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + z11 + " cannot be found but it is necessary for " + z10 + this.exceptionLabel());
                            }
                            else {
                                z11.setIsRecyclable(false);
                                if(z1) {
                                    this.a(z11);
                                }
                                if(z11 != z10) {
                                    if(z2) {
                                        this.a(z10);
                                    }
                                    z11.mShadowedHolder = z10;
                                    this.a(z11);
                                    this.mRecycler.l(z11);
                                    z10.setIsRecyclable(false);
                                    z10.mShadowingHolder = z11;
                                }
                                if(this.mItemAnimator.animateChange(z11, z10, x01, x02)) {
                                    this.postAnimationRunner();
                                }
                            }
                        }
                        else {
                            this.mViewInfoStore.a(z10, x00);
                        }
                    }
                }
            }
            Y1 y10 = this.mViewInfoProcessCallback;
            z0 z00 = this.mViewInfoStore.a;
            for(int v5 = z00.size() - 1; v5 >= 0; --v5) {
                z1 z13 = (z1)z00.keyAt(v5);
                X1 x12 = (X1)z00.removeAt(v5);
                int v6 = x12.a;
                if((v6 & 3) == 3) {
                    ((M0)y10).unused(z13);
                }
                else if((v6 & 1) != 0) {
                    X0 x03 = x12.b;
                    if(x03 == null) {
                        ((M0)y10).unused(z13);
                    }
                    else {
                        ((M0)y10).processDisappeared(z13, x03, x12.c);
                    }
                }
                else if((v6 & 14) == 14) {
                    ((M0)y10).processAppeared(z13, x12.b, x12.c);
                }
                else if((v6 & 12) == 12) {
                    ((M0)y10).processPersistent(z13, x12.b, x12.c);
                }
                else if((v6 & 4) != 0) {
                    ((M0)y10).processDisappeared(z13, x12.b, null);
                }
                else if((v6 & 8) != 0) {
                    ((M0)y10).processAppeared(z13, x12.b, x12.c);
                }
                x12.a = 0;
                x12.b = null;
                x12.c = null;
                X1.d.release(x12);
            }
        }
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        this.mState.c = this.mState.f;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mState.k = false;
        this.mState.l = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        ArrayList arrayList0 = this.mRecycler.b;
        if(arrayList0 != null) {
            arrayList0.clear();
        }
        f1 f10 = this.mLayout;
        if(f10.mPrefetchMaxObservedInInitialPrefetch) {
            f10.mPrefetchMaxCountObserved = 0;
            f10.mPrefetchMaxObservedInInitialPrefetch = false;
            this.mRecycler.m();
        }
        this.mLayout.onLayoutCompleted(this.mState);
        this.onExitLayoutOrScroll();
        this.stopInterceptRequestLayout(false);
        this.mViewInfoStore.a.clear();
        this.mViewInfoStore.b.clear();
        int v7 = this.mMinMaxLayoutPositions[0];
        int v8 = this.mMinMaxLayoutPositions[1];
        this.f(this.mMinMaxLayoutPositions);
        if(this.mMinMaxLayoutPositions[0] != v7 || this.mMinMaxLayoutPositions[1] != v8) {
            this.dispatchOnScrolled(0, 0);
        }
        if(this.mPreserveFocusAfterLayout && this.mAdapter != null && this.hasFocus() && this.getDescendantFocusability() != 0x60000 && (this.getDescendantFocusability() != 0x20000 || !this.isFocused())) {
            if(this.isFocused()) {
            label_151:
                z1 z14 = this.mState.n == -1L || !this.mAdapter.hasStableIds() ? null : this.findViewHolderForItemId(this.mState.n);
                if(z14 != null && !this.mChildHelper.c.contains(z14.itemView) && z14.itemView.hasFocusable()) {
                    view0 = z14.itemView;
                }
                else if(this.mChildHelper.d() > 0) {
                    v1 v10 = this.mState;
                    int v9 = v10.m;
                    if(v9 != -1) {
                        v = v9;
                    }
                    int v10_1 = v10.getItemCount();
                    int v11 = v;
                    while(v11 < v10_1) {
                        z1 z15 = this.findViewHolderForAdapterPosition(v11);
                        if(z15 == null) {
                            break;
                        }
                        if(z15.itemView.hasFocusable()) {
                            view0 = z15.itemView;
                            goto label_179;
                        }
                        ++v11;
                    }
                    for(int v12 = Math.min(v10_1, v) - 1; v12 >= 0; --v12) {
                        z1 z16 = this.findViewHolderForAdapterPosition(v12);
                        if(z16 == null) {
                            break;
                        }
                        if(z16.itemView.hasFocusable()) {
                            view0 = z16.itemView;
                            break;
                        }
                    }
                }
            label_179:
                if(view0 != null) {
                    int v13 = this.mState.o;
                    if(((long)v13) != -1L) {
                        View view2 = view0.findViewById(v13);
                        if(view2 != null && view2.isFocusable()) {
                            view0 = view2;
                        }
                    }
                    view0.requestFocus();
                }
            }
            else {
                View view1 = this.getFocusedChild();
                if(!RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD || view1.getParent() != null && view1.hasFocus()) {
                    if(this.mChildHelper.c.contains(view1)) {
                        goto label_151;
                    }
                }
                else if(this.mChildHelper.d() == 0) {
                    this.requestFocus();
                }
                else {
                    goto label_151;
                }
            }
        }
        this.mState.n = -1L;
        this.mState.m = -1;
        this.mState.o = -1;
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean dispatchNestedFling(float f, float f1, boolean z) {
        return this.getScrollingChildHelper().dispatchNestedFling(f, f1, z);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean dispatchNestedPreFling(float f, float f1) {
        return this.getScrollingChildHelper().dispatchNestedPreFling(f, f1);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
        return this.getScrollingChildHelper().dispatchNestedPreScroll(v, v1, arr_v, arr_v1);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U
    public boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1, int v2) {
        return this.getScrollingChildHelper().dispatchNestedPreScroll(v, v1, arr_v, arr_v1, v2);
    }

    @Override  // androidx.core.view.U
    public final void dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4, int[] arr_v1) {
        this.getScrollingChildHelper().dispatchNestedScroll(v, v1, v2, v3, arr_v, v4, arr_v1);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.getScrollingChildHelper().dispatchNestedScroll(v, v1, v2, v3, arr_v);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U
    public boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v, int v4) {
        return this.getScrollingChildHelper().dispatchNestedScroll(v, v1, v2, v3, arr_v, v4);
    }

    public void dispatchOnScrollStateChanged(int v) {
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.onScrollStateChanged(v);
        }
        k1 k10 = this.mScrollListener;
        if(k10 != null) {
            k10.onScrollStateChanged(this, v);
        }
        List list0 = this.mScrollListeners;
        if(list0 != null) {
            for(int v1 = list0.size() - 1; v1 >= 0; --v1) {
                ((k1)this.mScrollListeners.get(v1)).onScrollStateChanged(this, v);
            }
        }
    }

    public void dispatchOnScrolled(int v, int v1) {
        ++this.mDispatchScrollCounter;
        int v2 = this.getScrollX();
        int v3 = this.getScrollY();
        this.onScrollChanged(v2, v3, v2 - v, v3 - v1);
        k1 k10 = this.mScrollListener;
        if(k10 != null) {
            k10.onScrolled(this, v, v1);
        }
        List list0 = this.mScrollListeners;
        if(list0 != null) {
            for(int v4 = list0.size() - 1; v4 >= 0; --v4) {
                ((k1)this.mScrollListeners.get(v4)).onScrolled(this, v, v1);
            }
        }
        --this.mDispatchScrollCounter;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        for(int v = this.mPendingAccessibilityImportanceChange.size() - 1; v >= 0; --v) {
            z1 z10 = (z1)this.mPendingAccessibilityImportanceChange.get(v);
            if(z10.itemView.getParent() == this && !z10.shouldIgnore()) {
                int v1 = z10.mPendingAccessibilityState;
                if(v1 != -1) {
                    G0.setImportantForAccessibility(z10.itemView, v1);
                    z10.mPendingAccessibilityState = -1;
                }
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override  // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        this.onPopulateAccessibilityEvent(accessibilityEvent0);
        return true;
    }

    @Override  // android.view.ViewGroup
    public void dispatchRestoreInstanceState(SparseArray sparseArray0) {
        this.dispatchThawSelfOnly(sparseArray0);
    }

    @Override  // android.view.ViewGroup
    public void dispatchSaveInstanceState(SparseArray sparseArray0) {
        this.dispatchFreezeSelfOnly(sparseArray0);
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        int v6;
        int v3;
        super.draw(canvas0);
        int v = this.mItemDecorations.size();
        int v1 = 0;
        for(int v2 = 0; true; ++v2) {
            v3 = 1;
            if(v2 >= v) {
                break;
            }
            ((a1)this.mItemDecorations.get(v2)).onDrawOver(canvas0, this, this.mState);
        }
        if(this.mLeftGlow == null || this.mLeftGlow.isFinished()) {
            v6 = 0;
        }
        else {
            int v4 = canvas0.save();
            int v5 = this.mClipToPadding ? this.getPaddingBottom() : 0;
            canvas0.rotate(270.0f);
            canvas0.translate(((float)(v5 - this.getHeight())), 0.0f);
            v6 = this.mLeftGlow == null || !this.mLeftGlow.draw(canvas0) ? 0 : 1;
            canvas0.restoreToCount(v4);
        }
        if(this.mTopGlow != null && !this.mTopGlow.isFinished()) {
            int v7 = canvas0.save();
            if(this.mClipToPadding) {
                canvas0.translate(((float)this.getPaddingLeft()), ((float)this.getPaddingTop()));
            }
            v6 |= (this.mTopGlow == null || !this.mTopGlow.draw(canvas0) ? 0 : 1);
            canvas0.restoreToCount(v7);
        }
        if(this.mRightGlow != null && !this.mRightGlow.isFinished()) {
            int v8 = canvas0.save();
            int v9 = this.getWidth();
            int v10 = this.mClipToPadding ? this.getPaddingTop() : 0;
            canvas0.rotate(90.0f);
            canvas0.translate(((float)v10), ((float)(-v9)));
            v6 |= (this.mRightGlow == null || !this.mRightGlow.draw(canvas0) ? 0 : 1);
            canvas0.restoreToCount(v8);
        }
        if(this.mBottomGlow != null && !this.mBottomGlow.isFinished()) {
            int v11 = canvas0.save();
            canvas0.rotate(180.0f);
            if(this.mClipToPadding) {
                int v12 = this.getWidth();
                int v13 = this.getPaddingRight();
                int v14 = this.getHeight();
                canvas0.translate(((float)(v13 - v12)), ((float)(this.getPaddingBottom() - v14)));
            }
            else {
                canvas0.translate(((float)(-this.getWidth())), ((float)(-this.getHeight())));
            }
            if(this.mBottomGlow != null && this.mBottomGlow.draw(canvas0)) {
                v1 = 1;
            }
            v6 |= v1;
            canvas0.restoreToCount(v11);
        }
        if(v6 != 0 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.isRunning()) {
            v3 = v6;
        }
        if(v3 != 0) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    @Override  // android.view.ViewGroup
    public boolean drawChild(Canvas canvas0, View view0, long v) {
        return super.drawChild(canvas0, view0, v);
    }

    public final boolean e(MotionEvent motionEvent0) {
        int v = motionEvent0.getAction();
        int v1 = this.mOnItemTouchListeners.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            j1 j10 = (j1)this.mOnItemTouchListeners.get(v2);
            if(j10.onInterceptTouchEvent(this, motionEvent0) && v != 3) {
                this.mInterceptingOnItemTouchListener = j10;
                return true;
            }
        }
        return false;
    }

    public void ensureBottomGlow() {
        if(this.mBottomGlow != null) {
            return;
        }
        EdgeEffect edgeEffect0 = this.mEdgeEffectFactory.a(this);
        this.mBottomGlow = edgeEffect0;
        if(this.mClipToPadding) {
            edgeEffect0.setSize(this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight(), this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom());
            return;
        }
        edgeEffect0.setSize(this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    public void ensureLeftGlow() {
        if(this.mLeftGlow != null) {
            return;
        }
        EdgeEffect edgeEffect0 = this.mEdgeEffectFactory.a(this);
        this.mLeftGlow = edgeEffect0;
        if(this.mClipToPadding) {
            edgeEffect0.setSize(this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom(), this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight());
            return;
        }
        edgeEffect0.setSize(this.getMeasuredHeight(), this.getMeasuredWidth());
    }

    public void ensureRightGlow() {
        if(this.mRightGlow != null) {
            return;
        }
        EdgeEffect edgeEffect0 = this.mEdgeEffectFactory.a(this);
        this.mRightGlow = edgeEffect0;
        if(this.mClipToPadding) {
            edgeEffect0.setSize(this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom(), this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight());
            return;
        }
        edgeEffect0.setSize(this.getMeasuredHeight(), this.getMeasuredWidth());
    }

    public void ensureTopGlow() {
        if(this.mTopGlow != null) {
            return;
        }
        EdgeEffect edgeEffect0 = this.mEdgeEffectFactory.a(this);
        this.mTopGlow = edgeEffect0;
        if(this.mClipToPadding) {
            edgeEffect0.setSize(this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight(), this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom());
            return;
        }
        edgeEffect0.setSize(this.getMeasuredWidth(), this.getMeasuredHeight());
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + this.getContext();
    }

    public final void f(int[] arr_v) {
        int v = this.mChildHelper.d();
        if(v == 0) {
            arr_v[0] = -1;
            arr_v[1] = -1;
            return;
        }
        int v1 = 0x7FFFFFFF;
        int v2 = 0x80000000;
        for(int v3 = 0; v3 < v; ++v3) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.c(v3));
            if(!z10.shouldIgnore()) {
                int v4 = z10.getLayoutPosition();
                if(v4 < v1) {
                    v1 = v4;
                }
                if(v4 > v2) {
                    v2 = v4;
                }
            }
        }
        arr_v[0] = v1;
        arr_v[1] = v2;
    }

    public final void fillRemainingScrollValues(v1 v10) {
        if(this.getScrollState() == 2) {
            OverScroller overScroller0 = this.mViewFlinger.d;
            v10.p = overScroller0.getFinalX() - overScroller0.getCurrX();
            v10.q = overScroller0.getFinalY() - overScroller0.getCurrY();
            return;
        }
        v10.p = 0;
        v10.q = 0;
    }

    public View findChildViewUnder(float f, float f1) {
        for(int v = this.mChildHelper.d() - 1; v >= 0; --v) {
            View view0 = this.mChildHelper.c(v);
            float f2 = view0.getTranslationX();
            float f3 = view0.getTranslationY();
            if(f >= ((float)view0.getLeft()) + f2 && f <= ((float)view0.getRight()) + f2 && f1 >= ((float)view0.getTop()) + f3 && f1 <= ((float)view0.getBottom()) + f3) {
                return view0;
            }
        }
        return null;
    }

    public View findContainingItemView(View view0) {
        ViewParent viewParent0;
        for(viewParent0 = view0.getParent(); viewParent0 != null && viewParent0 != this && viewParent0 instanceof View; viewParent0 = view0.getParent()) {
            view0 = (View)viewParent0;
        }
        return viewParent0 == this ? view0 : null;
    }

    public z1 findContainingViewHolder(View view0) {
        View view1 = this.findContainingItemView(view0);
        return view1 == null ? null : this.getChildViewHolder(view1);
    }

    public static RecyclerView findNestedRecyclerView(View view0) {
        if(!(view0 instanceof ViewGroup)) {
            return null;
        }
        if(view0 instanceof RecyclerView) {
            return (RecyclerView)view0;
        }
        int v = ((ViewGroup)view0).getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            RecyclerView recyclerView0 = RecyclerView.findNestedRecyclerView(((ViewGroup)view0).getChildAt(v1));
            if(recyclerView0 != null) {
                return recyclerView0;
            }
        }
        return null;
    }

    public z1 findViewHolderForAdapterPosition(int v) {
        z1 z10 = null;
        if(this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int v1 = this.mChildHelper.a.getChildCount();
        for(int v2 = 0; v2 < v1; ++v2) {
            z1 z11 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v2));
            if(z11 != null && !z11.isRemoved() && this.getAdapterPositionInRecyclerView(z11) == v) {
                if(this.mChildHelper.c.contains(z11.itemView)) {
                    z10 = z11;
                    continue;
                }
                return z11;
            }
        }
        return z10;
    }

    public z1 findViewHolderForItemId(long v) {
        z1 z10 = null;
        if(this.mAdapter != null && this.mAdapter.hasStableIds()) {
            int v1 = this.mChildHelper.a.getChildCount();
            for(int v2 = 0; v2 < v1; ++v2) {
                z1 z11 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v2));
                if(z11 != null && !z11.isRemoved() && z11.getItemId() == v) {
                    if(this.mChildHelper.c.contains(z11.itemView)) {
                        z10 = z11;
                        continue;
                    }
                    return z11;
                }
            }
        }
        return z10;
    }

    public z1 findViewHolderForLayoutPosition(int v) {
        return this.findViewHolderForPosition(v, false);
    }

    @Deprecated
    public z1 findViewHolderForPosition(int v) {
        return this.findViewHolderForPosition(v, false);
    }

    public z1 findViewHolderForPosition(int v, boolean z) {
        int v1 = this.mChildHelper.a.getChildCount();
        z1 z10 = null;
        int v2 = 0;
        while(v2 < v1) {
            z1 z11 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v2));
            if(z11 != null && !z11.isRemoved()) {
                if(z) {
                    if(z11.mPosition == v) {
                        goto label_10;
                    }
                    else {
                        goto label_14;
                    }
                    goto label_9;
                }
                else {
                label_9:
                    if(z11.getLayoutPosition() == v) {
                    label_10:
                        if(this.mChildHelper.c.contains(z11.itemView)) {
                            z10 = z11;
                            goto label_14;
                        }
                        return z11;
                    }
                }
            }
        label_14:
            ++v2;
        }
        return z10;
    }

    public boolean fling(int v, int v1) {
        int v3;
        int v2;
        f1 f10 = this.mLayout;
        if(f10 == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if(this.mLayoutSuppressed) {
            return false;
        }
        boolean z = f10.canScrollHorizontally();
        boolean z1 = this.mLayout.canScrollVertically();
        if(!z || Math.abs(v) < this.mMinFlingVelocity) {
            v = 0;
        }
        if(!z1 || Math.abs(v1) < this.mMinFlingVelocity) {
            v1 = 0;
        }
        if(v == 0 && v1 == 0) {
            return false;
        }
        if(v == 0) {
            v2 = 0;
        }
        else if(this.mLeftGlow != null && androidx.core.widget.l.getDistance(this.mLeftGlow) != 0.0f) {
            if(this.o(this.mLeftGlow, -v, this.getWidth())) {
                this.mLeftGlow.onAbsorb(-v);
                v = 0;
            }
            v2 = v;
            v = 0;
        }
        else if(this.mRightGlow == null || androidx.core.widget.l.getDistance(this.mRightGlow) == 0.0f) {
            v2 = 0;
        }
        else {
            if(this.o(this.mRightGlow, v, this.getWidth())) {
                this.mRightGlow.onAbsorb(v);
                v = 0;
            }
            v2 = v;
            v = 0;
        }
        if(v1 == 0) {
            v3 = 0;
            v1 = 0;
        }
        else if(this.mTopGlow != null && androidx.core.widget.l.getDistance(this.mTopGlow) != 0.0f) {
            if(this.o(this.mTopGlow, -v1, this.getHeight())) {
                this.mTopGlow.onAbsorb(-v1);
                v1 = 0;
            }
            v3 = 0;
        }
        else if(this.mBottomGlow == null || androidx.core.widget.l.getDistance(this.mBottomGlow) == 0.0f) {
            v3 = v1;
            v1 = 0;
        }
        else {
            if(this.o(this.mBottomGlow, v1, this.getHeight())) {
                this.mBottomGlow.onAbsorb(v1);
                v1 = 0;
            }
            v3 = 0;
        }
        if(v2 != 0 || v1 != 0) {
            v2 = Math.max(-this.mMaxFlingVelocity, Math.min(v2, this.mMaxFlingVelocity));
            v1 = Math.max(-this.mMaxFlingVelocity, Math.min(v1, this.mMaxFlingVelocity));
            this.mViewFlinger.fling(v2, v1);
        }
        if(v == 0 && v3 == 0) {
            return v2 != 0 || v1 != 0;
        }
        if(!this.dispatchNestedPreFling(((float)v), ((float)v3))) {
            boolean z2 = z || z1;
            this.dispatchNestedFling(((float)v), ((float)v3), z2);
            if(this.mOnFlingListener != null && this.mOnFlingListener.onFling(v, v3)) {
                return true;
            }
            if(z2) {
                if(z1) {
                    z |= 2;
                }
                this.startNestedScroll(((int)z), 1);
                this.mViewFlinger.fling(Math.max(-this.mMaxFlingVelocity, Math.min(v, this.mMaxFlingVelocity)), Math.max(-this.mMaxFlingVelocity, Math.min(v3, this.mMaxFlingVelocity)));
                return true;
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public View focusSearch(View view0, int v) {
        int v13;
        int v10;
        View view1;
        boolean z1;
        boolean z = this.mAdapter != null && this.mLayout != null && !this.isComputingLayout() && !this.mLayoutSuppressed;
        FocusFinder focusFinder0 = FocusFinder.getInstance();
        if(!z || v != 1 && v != 2) {
            View view2 = focusFinder0.findNextFocus(this, view0, v);
            if(view2 != null || !z) {
                view1 = view2;
            }
            else {
                this.consumePendingUpdateOperations();
                if(this.findContainingItemView(view0) == null) {
                    return null;
                }
                this.startInterceptRequestLayout();
                view1 = this.mLayout.onFocusSearchFailed(view0, v, this.mRecycler, this.mState);
                this.stopInterceptRequestLayout(false);
            }
        }
        else {
            if(this.mLayout.canScrollVertically()) {
                int v1 = v == 2 ? 130 : 33;
                z1 = focusFinder0.findNextFocus(this, view0, v1) == null;
                if(RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    v = v1;
                }
            }
            else {
                z1 = false;
            }
            if(!z1 && this.mLayout.canScrollHorizontally()) {
                int v2 = ((this.mLayout.getLayoutDirection() == 1 ? 1 : 0) ^ (v == 2 ? 1 : 0)) == 0 ? 17 : 66;
                z1 = focusFinder0.findNextFocus(this, view0, v2) == null;
                if(RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    v = v2;
                }
            }
            if(z1) {
                this.consumePendingUpdateOperations();
                if(this.findContainingItemView(view0) == null) {
                    return null;
                }
                this.startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view0, v, this.mRecycler, this.mState);
                this.stopInterceptRequestLayout(false);
            }
            view1 = focusFinder0.findNextFocus(this, view0, v);
        }
        if(view1 != null && !view1.hasFocusable()) {
            if(this.getFocusedChild() == null) {
                return super.focusSearch(view0, v);
            }
            this.l(view1, null);
            return view0;
        }
        if(view1 != null && view1 != this && view1 != view0 && this.findContainingItemView(view1) != null) {
            if(view0 != null && this.findContainingItemView(view0) != null) {
                int v3 = view0.getWidth();
                int v4 = view0.getHeight();
                this.mTempRect.set(0, 0, v3, v4);
                int v5 = view1.getWidth();
                int v6 = view1.getHeight();
                this.mTempRect2.set(0, 0, v5, v6);
                this.offsetDescendantRectToMyCoords(view0, this.mTempRect);
                this.offsetDescendantRectToMyCoords(view1, this.mTempRect2);
                int v7 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
                Rect rect0 = this.mTempRect;
                int v8 = rect0.left;
                Rect rect1 = this.mTempRect2;
                int v9 = rect1.left;
                if(v8 >= v9 && rect0.right > v9 || rect0.right >= rect1.right) {
                    v10 = rect0.right <= rect1.right && v8 < rect1.right || v8 <= v9 ? 0 : -1;
                }
                else {
                    v10 = 1;
                }
                int v11 = rect0.top;
                int v12 = rect1.top;
                if(v11 >= v12 && rect0.bottom > v12 || rect0.bottom >= rect1.bottom) {
                    v13 = rect0.bottom <= rect1.bottom && v11 < rect1.bottom || v11 <= v12 ? 0 : -1;
                }
                else {
                    v13 = 1;
                }
                switch(v) {
                    case 1: {
                        return v13 < 0 || v13 == 0 && v10 * v7 < 0 ? view1 : super.focusSearch(view0, 1);
                    }
                    case 2: {
                        return v13 <= 0 && (v13 != 0 || v10 * v7 <= 0) ? super.focusSearch(view0, 2) : view1;
                    }
                    case 17: {
                        return v10 >= 0 ? super.focusSearch(view0, 17) : view1;
                    }
                    case 33: {
                        return v13 >= 0 ? super.focusSearch(view0, 33) : view1;
                    }
                    case 66: {
                        return v10 <= 0 ? super.focusSearch(view0, 66) : view1;
                    }
                    case 130: {
                        return v13 <= 0 ? super.focusSearch(view0, 130) : view1;
                    }
                    default: {
                        StringBuilder stringBuilder0 = new StringBuilder("Invalid direction: ");
                        stringBuilder0.append(v);
                        throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.k(this, stringBuilder0));
                    }
                }
            }
            return view1;
        }
        return super.focusSearch(view0, v);
    }

    public final void g(MotionEvent motionEvent0, int v, int v1) {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if(this.mLayoutSuppressed) {
            return;
        }
        int v2 = 0;
        this.mReusableIntPair[0] = 0;
        this.mReusableIntPair[1] = 0;
        boolean z = f10.canScrollHorizontally();
        boolean z1 = this.mLayout.canScrollVertically();
        int v3 = z1 ? z | 2 : z;
        float f = motionEvent0 == null ? ((float)this.getHeight()) / 2.0f : motionEvent0.getY();
        float f1 = motionEvent0 == null ? ((float)this.getWidth()) / 2.0f : motionEvent0.getX();
        int v4 = v - this.j(f, v);
        int v5 = v1 - this.k(f1, v1);
        this.startNestedScroll(v3, 1);
        if(this.dispatchNestedPreScroll((z ? v4 : 0), (z1 ? v5 : 0), this.mReusableIntPair, this.mScrollOffset, 1)) {
            v4 -= this.mReusableIntPair[0];
            v5 -= this.mReusableIntPair[1];
        }
        if(z1) {
            v2 = v5;
        }
        this.scrollByInternal((z ? v4 : 0), v2, motionEvent0, 1);
        Z z2 = this.mGapWorker;
        if(z2 != null && (v4 != 0 || v5 != 0)) {
            z2.a(this, v4, v5);
        }
        this.stopNestedScroll(1);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("RecyclerView has no LayoutManager")));
        }
        return f10.generateDefaultLayoutParams();
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("RecyclerView has no LayoutManager")));
        }
        return f10.generateLayoutParams(this.getContext(), attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("RecyclerView has no LayoutManager")));
        }
        return f10.generateLayoutParams(viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public Q0 getAdapter() {
        return this.mAdapter;
    }

    // 去混淆评级： 低(20)
    public int getAdapterPositionInRecyclerView(z1 z10) {
        return z10.hasAnyOfTheFlags(0x20C) || !z10.isBound() ? -1 : this.mAdapterHelper.applyPendingUpdatesToPosition(z10.mPosition);
    }

    @Override  // android.view.View
    public int getBaseline() {
        return this.mLayout == null ? super.getBaseline() : -1;
    }

    // 去混淆评级： 低(20)
    public long getChangedHolderKey(z1 z10) {
        return this.mAdapter.hasStableIds() ? z10.getItemId() : ((long)z10.mPosition);
    }

    public int getChildAdapterPosition(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        return z10 == null ? -1 : z10.getAbsoluteAdapterPosition();
    }

    @Override  // android.view.ViewGroup
    public int getChildDrawingOrder(int v, int v1) {
        return this.mChildDrawingOrderCallback == null ? super.getChildDrawingOrder(v, v1) : ((h)this.mChildDrawingOrderCallback).U(v, v1);
    }

    public long getChildItemId(View view0) {
        if(this.mAdapter != null && this.mAdapter.hasStableIds()) {
            z1 z10 = RecyclerView.getChildViewHolderInt(view0);
            return z10 == null ? -1L : z10.getItemId();
        }
        return -1L;
    }

    public int getChildLayoutPosition(View view0) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        return z10 == null ? -1 : z10.getLayoutPosition();
    }

    @Deprecated
    public int getChildPosition(View view0) {
        return this.getChildAdapterPosition(view0);
    }

    public z1 getChildViewHolder(View view0) {
        ViewParent viewParent0 = view0.getParent();
        if(viewParent0 != null && viewParent0 != this) {
            throw new IllegalArgumentException("View " + view0 + " is not a direct child of " + this);
        }
        return RecyclerView.getChildViewHolderInt(view0);
    }

    public static z1 getChildViewHolderInt(View view0) {
        return view0 == null ? null : ((g1)view0.getLayoutParams()).a;
    }

    @Override  // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public B1 getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view0, Rect rect0) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view0, rect0);
    }

    public static void getDecoratedBoundsWithMarginsInt(View view0, Rect rect0) {
        g1 g10 = (g1)view0.getLayoutParams();
        rect0.set(view0.getLeft() - g10.b.left - g10.leftMargin, view0.getTop() - g10.b.top - g10.topMargin, view0.getRight() + g10.b.right + g10.rightMargin, view0.getBottom() + g10.b.bottom + g10.bottomMargin);
    }

    public U0 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public Y0 getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view0) {
        g1 g10 = (g1)view0.getLayoutParams();
        Rect rect0 = g10.b;
        if(!g10.c) {
            return rect0;
        }
        if(this.mState.isPreLayout() && (g10.isItemChanged() || g10.isViewInvalid())) {
            return rect0;
        }
        rect0.set(0, 0, 0, 0);
        int v = this.mItemDecorations.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.mTempRect.set(0, 0, 0, 0);
            ((a1)this.mItemDecorations.get(v1)).getItemOffsets(this.mTempRect, view0, this, this.mState);
            rect0.left += this.mTempRect.left;
            rect0.top += this.mTempRect.top;
            rect0.right += this.mTempRect.right;
            rect0.bottom += this.mTempRect.bottom;
        }
        g10.c = false;
        return rect0;
    }

    public a1 getItemDecorationAt(int v) {
        int v1 = this.getItemDecorationCount();
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException(v + " is an invalid index for size " + v1);
        }
        return (a1)this.mItemDecorations.get(v);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public f1 getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    // 去混淆评级： 低(20)
    public long getNanoTime() {
        return RecyclerView.ALLOW_THREAD_GAP_WORK ? System.nanoTime() : 0L;
    }

    public i1 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public m1 getRecycledViewPool() {
        return this.mRecycler.b();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    private W getScrollingChildHelper() {
        if(this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new W(this);
        }
        return this.mScrollingChildHelper;
    }

    public final void h(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.mScrollPointerId) {
            int v1 = v == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent0.getPointerId(v1);
            float f = motionEvent0.getX(v1);
            this.mLastTouchX = (int)(f + 0.5f);
            this.mInitialTouchX = (int)(f + 0.5f);
            float f1 = motionEvent0.getY(v1);
            this.mLastTouchY = (int)(f1 + 0.5f);
            this.mInitialTouchY = (int)(f1 + 0.5f);
        }
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean hasNestedScrollingParent() {
        return this.getScrollingChildHelper().hasNestedScrollingParent();
    }

    @Override  // androidx.core.view.T, androidx.core.view.U
    public boolean hasNestedScrollingParent(int v) {
        return this.getScrollingChildHelper().hasNestedScrollingParent(v);
    }

    // 去混淆评级： 低(30)
    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.g();
    }

    public final void i() {
        boolean z = false;
        if(this.mDataSetHasChangedAfterLayout) {
            c c0 = this.mAdapterHelper;
            c0.j(c0.b);
            c0.j(c0.c);
            c0.f = 0;
            if(this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if(this.mItemAnimator == null || !this.mLayout.supportsPredictiveItemAnimations()) {
            this.mAdapterHelper.c();
        }
        else {
            this.mAdapterHelper.i();
        }
        boolean z1 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.k = this.mFirstLayoutComplete && this.mItemAnimator != null && ((this.mDataSetHasChangedAfterLayout || z1 || this.mLayout.mRequestedSimpleAnimations) && (!this.mDataSetHasChangedAfterLayout || this.mAdapter.hasStableIds()));
        v1 v10 = this.mState;
        if(v10.k && z1 && !this.mDataSetHasChangedAfterLayout && this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations()) {
            z = true;
        }
        v10.l = z;
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new c(new O0(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable0, Drawable drawable0, StateListDrawable stateListDrawable1, Drawable drawable1) {
        if(stateListDrawable0 == null || drawable0 == null || stateListDrawable1 == null || drawable1 == null) {
            throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources0 = this.getContext().getResources();
        new V(this, stateListDrawable0, drawable0, stateListDrawable1, drawable1, resources0.getDimensionPixelSize(b.fastscroll_default_thickness), resources0.getDimensionPixelSize(b.fastscroll_minimum_range), resources0.getDimensionPixelOffset(b.fastscroll_margin));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if(this.mItemDecorations.size() == 0) {
            return;
        }
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        this.markItemDecorInsetsDirty();
        this.requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        return this.mAccessibilityManager != null && this.mAccessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        return this.mItemAnimator != null && this.mItemAnimator.isRunning();
    }

    @Override  // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return this.isLayoutSuppressed();
    }

    @Override  // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.getScrollingChildHelper().isNestedScrollingEnabled();
    }

    public final int j(float f, int v) {
        float f1 = f / ((float)this.getHeight());
        float f2 = ((float)v) / ((float)this.getWidth());
        float f3 = 0.0f;
        if(this.mLeftGlow != null && androidx.core.widget.l.getDistance(this.mLeftGlow) != 0.0f) {
            if(this.canScrollHorizontally(-1)) {
                this.mLeftGlow.onRelease();
            }
            else {
                float f4 = androidx.core.widget.l.onPullDistance(this.mLeftGlow, -f2, 1.0f - f1);
                if(androidx.core.widget.l.getDistance(this.mLeftGlow) == 0.0f) {
                    this.mLeftGlow.onRelease();
                }
                f3 = -f4;
            }
            this.invalidate();
            return Math.round(f3 * ((float)this.getWidth()));
        }
        if(this.mRightGlow != null && androidx.core.widget.l.getDistance(this.mRightGlow) != 0.0f) {
            if(this.canScrollHorizontally(1)) {
                this.mRightGlow.onRelease();
            }
            else {
                float f5 = androidx.core.widget.l.onPullDistance(this.mRightGlow, f2, f1);
                if(androidx.core.widget.l.getDistance(this.mRightGlow) == 0.0f) {
                    this.mRightGlow.onRelease();
                }
                f3 = f5;
            }
            this.invalidate();
        }
        return Math.round(f3 * ((float)this.getWidth()));
    }

    public void jumpToPositionForSmoothScroller(int v) {
        if(this.mLayout == null) {
            return;
        }
        this.setScrollState(2);
        this.mLayout.scrollToPosition(v);
        this.awakenScrollBars();
    }

    public final int k(float f, int v) {
        float f1 = f / ((float)this.getWidth());
        float f2 = ((float)v) / ((float)this.getHeight());
        float f3 = 0.0f;
        if(this.mTopGlow != null && androidx.core.widget.l.getDistance(this.mTopGlow) != 0.0f) {
            if(this.canScrollVertically(-1)) {
                this.mTopGlow.onRelease();
            }
            else {
                float f4 = androidx.core.widget.l.onPullDistance(this.mTopGlow, -f2, f1);
                if(androidx.core.widget.l.getDistance(this.mTopGlow) == 0.0f) {
                    this.mTopGlow.onRelease();
                }
                f3 = -f4;
            }
            this.invalidate();
            return Math.round(f3 * ((float)this.getHeight()));
        }
        if(this.mBottomGlow != null && androidx.core.widget.l.getDistance(this.mBottomGlow) != 0.0f) {
            if(this.canScrollVertically(1)) {
                this.mBottomGlow.onRelease();
            }
            else {
                float f5 = androidx.core.widget.l.onPullDistance(this.mBottomGlow, f2, 1.0f - f1);
                if(androidx.core.widget.l.getDistance(this.mBottomGlow) == 0.0f) {
                    this.mBottomGlow.onRelease();
                }
                f3 = f5;
            }
            this.invalidate();
        }
        return Math.round(f3 * ((float)this.getHeight()));
    }

    public final void l(View view0, View view1) {
        View view2 = view1 == null ? view0 : view1;
        int v = view2.getWidth();
        int v1 = view2.getHeight();
        this.mTempRect.set(0, 0, v, v1);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view2.getLayoutParams();
        if(viewGroup$LayoutParams0 instanceof g1 && !((g1)viewGroup$LayoutParams0).c) {
            this.mTempRect.left -= ((g1)viewGroup$LayoutParams0).b.left;
            this.mTempRect.right += ((g1)viewGroup$LayoutParams0).b.right;
            this.mTempRect.top -= ((g1)viewGroup$LayoutParams0).b.top;
            this.mTempRect.bottom += ((g1)viewGroup$LayoutParams0).b.bottom;
        }
        if(view1 != null) {
            this.offsetDescendantRectToMyCoords(view1, this.mTempRect);
            this.offsetRectIntoDescendantCoords(view0, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view0, this.mTempRect, !this.mFirstLayoutComplete, view1 == null);
    }

    public final void m() {
        VelocityTracker velocityTracker0 = this.mVelocityTracker;
        if(velocityTracker0 != null) {
            velocityTracker0.clear();
        }
        boolean z = false;
        this.stopNestedScroll(0);
        EdgeEffect edgeEffect0 = this.mLeftGlow;
        if(edgeEffect0 != null) {
            edgeEffect0.onRelease();
            z = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect1 = this.mTopGlow;
        if(edgeEffect1 != null) {
            edgeEffect1.onRelease();
            z |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if(edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mBottomGlow;
        if(edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.mBottomGlow.isFinished();
        }
        if(z) {
            G0.postInvalidateOnAnimation(this);
        }
    }

    public void markItemDecorInsetsDirty() {
        int v = this.mChildHelper.a.getChildCount();
        for(int v2 = 0; v2 < v; ++v2) {
            ((g1)this.mChildHelper.a.getChildAt(v2).getLayoutParams()).c = true;
        }
        ArrayList arrayList0 = this.mRecycler.c;
        int v3 = arrayList0.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            g1 g10 = (g1)((z1)arrayList0.get(v1)).itemView.getLayoutParams();
            if(g10 != null) {
                g10.c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int v = this.mChildHelper.a.getChildCount();
        for(int v2 = 0; v2 < v; ++v2) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v2));
            if(z10 != null && !z10.shouldIgnore()) {
                z10.addFlags(6);
            }
        }
        this.markItemDecorInsetsDirty();
        n1 n10 = this.mRecycler;
        ArrayList arrayList0 = n10.c;
        int v3 = arrayList0.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            z1 z11 = (z1)arrayList0.get(v1);
            if(z11 != null) {
                z11.addFlags(6);
                z11.addChangePayload(null);
            }
        }
        Q0 q00 = n10.i.mAdapter;
        if(q00 == null || !q00.hasStableIds()) {
            n10.f();
        }
    }

    public final void n(Q0 q00, boolean z, boolean z1) {
        Q0 q01 = this.mAdapter;
        if(q01 != null) {
            q01.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if(!z || z1) {
            this.removeAndRecycleViews();
        }
        c c0 = this.mAdapterHelper;
        c0.j(c0.b);
        c0.j(c0.c);
        c0.f = 0;
        Q0 q02 = this.mAdapter;
        this.mAdapter = q00;
        if(q00 != null) {
            q00.registerAdapterDataObserver(this.mObserver);
            q00.onAttachedToRecyclerView(this);
        }
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.onAdapterChanged(q02, this.mAdapter);
        }
        n1 n10 = this.mRecycler;
        Q0 q03 = this.mAdapter;
        n10.clear();
        n10.e(q02, true);
        m1 m10 = n10.b();
        if(q02 != null) {
            --m10.b;
        }
        if(!z && m10.b == 0) {
            m10.clear();
        }
        if(q03 == null) {
            m10.getClass();
        }
        else {
            ++m10.b;
        }
        n10.d();
        this.mState.g = true;
    }

    public void nestedScrollBy(int v, int v1) {
        this.g(null, v, v1);
    }

    public final boolean o(EdgeEffect edgeEffect0, int v, int v1) {
        if(v > 0) {
            return true;
        }
        float f = androidx.core.widget.l.getDistance(edgeEffect0);
        return ((float)(Math.exp(((double)RecyclerView.DECELERATION_RATE) / (((double)RecyclerView.DECELERATION_RATE) - 1.0) * Math.log(((float)Math.abs(-v)) * 0.35f / (this.mPhysicalCoef * 0.015f))) * ((double)(this.mPhysicalCoef * 0.015f)))) < f * ((float)v1);
    }

    public void offsetChildrenHorizontal(int v) {
        int v1 = this.mChildHelper.d();
        for(int v2 = 0; v2 < v1; ++v2) {
            this.mChildHelper.c(v2).offsetLeftAndRight(v);
        }
    }

    public void offsetChildrenVertical(int v) {
        int v1 = this.mChildHelper.d();
        for(int v2 = 0; v2 < v1; ++v2) {
            this.mChildHelper.c(v2).offsetTopAndBottom(v);
        }
    }

    public void offsetPositionRecordsForInsert(int v, int v1) {
        int v2 = this.mChildHelper.a.getChildCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v3));
            if(z10 != null && !z10.shouldIgnore() && z10.mPosition >= v) {
                if(RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + v3 + " holder " + z10 + " now at position " + (z10.mPosition + v1));
                }
                z10.offsetPosition(v1, false);
                this.mState.g = true;
            }
        }
        ArrayList arrayList0 = this.mRecycler.c;
        int v4 = arrayList0.size();
        for(int v5 = 0; v5 < v4; ++v5) {
            z1 z11 = (z1)arrayList0.get(v5);
            if(z11 != null && z11.mPosition >= v) {
                if(RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + v5 + " holder " + z11 + " now at position " + (z11.mPosition + v1));
                }
                z11.offsetPosition(v1, false);
            }
        }
        this.requestLayout();
    }

    public void offsetPositionRecordsForMove(int v, int v1) {
        int v9;
        int v8;
        int v6;
        int v5;
        int v4;
        int v2 = this.mChildHelper.a.getChildCount();
        int v3 = 1;
        if(v < v1) {
            v4 = v;
            v5 = v1;
            v6 = -1;
        }
        else {
            v5 = v;
            v4 = v1;
            v6 = 1;
        }
        for(int v7 = 0; v7 < v2; ++v7) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v7));
            if(z10 != null && (z10.mPosition >= v4 && z10.mPosition <= v5)) {
                if(RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + v7 + " holder " + z10);
                }
                if(z10.mPosition == v) {
                    z10.offsetPosition(v1 - v, false);
                }
                else {
                    z10.offsetPosition(v6, false);
                }
                this.mState.g = true;
            }
        }
        n1 n10 = this.mRecycler;
        n10.getClass();
        if(v < v1) {
            v8 = v1;
            v3 = -1;
            v9 = v;
        }
        else {
            v8 = v;
            v9 = v1;
        }
        ArrayList arrayList0 = n10.c;
        int v10 = arrayList0.size();
        for(int v11 = 0; v11 < v10; ++v11) {
            z1 z11 = (z1)arrayList0.get(v11);
            if(z11 != null) {
                int v12 = z11.mPosition;
                if(v12 >= v9 && v12 <= v8) {
                    if(v12 == v) {
                        z11.offsetPosition(v1 - v, false);
                    }
                    else {
                        z11.offsetPosition(v3, false);
                    }
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + v11 + " holder " + z11);
                    }
                }
            }
        }
        this.requestLayout();
    }

    public void offsetPositionRecordsForRemove(int v, int v1, boolean z) {
        int v2 = v + v1;
        int v3 = this.mChildHelper.a.getChildCount();
        for(int v4 = 0; v4 < v3; ++v4) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v4));
            if(z10 != null && !z10.shouldIgnore()) {
                int v5 = z10.mPosition;
                if(v5 >= v2) {
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + v4 + " holder " + z10 + " now at position " + (z10.mPosition - v1));
                    }
                    z10.offsetPosition(-v1, z);
                    this.mState.g = true;
                }
                else if(v5 >= v) {
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + v4 + " holder " + z10 + " now REMOVED");
                    }
                    z10.flagRemovedAndOffsetPosition(v - 1, -v1, z);
                    this.mState.g = true;
                }
            }
        }
        n1 n10 = this.mRecycler;
        ArrayList arrayList0 = n10.c;
        for(int v6 = arrayList0.size() - 1; v6 >= 0; --v6) {
            z1 z11 = (z1)arrayList0.get(v6);
            if(z11 != null) {
                int v7 = z11.mPosition;
                if(v7 >= v2) {
                    if(RecyclerView.sVerboseLoggingEnabled) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + v6 + " holder " + z11 + " now at position " + (z11.mPosition - v1));
                    }
                    z11.offsetPosition(-v1, z);
                }
                else if(v7 >= v) {
                    z11.addFlags(8);
                    n10.g(v6);
                }
            }
        }
        this.requestLayout();
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        boolean z = true;
        this.mIsAttached = true;
        if(!this.mFirstLayoutComplete || this.isLayoutRequested()) {
            z = false;
        }
        this.mFirstLayoutComplete = z;
        this.mRecycler.d();
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.dispatchAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        if(RecyclerView.ALLOW_THREAD_GAP_WORK) {
            ThreadLocal threadLocal0 = Z.f;
            Z z1 = (Z)threadLocal0.get();
            this.mGapWorker = z1;
            if(z1 == null) {
                Z z2 = new Z();  // 初始化器: Ljava/lang/Object;-><init>()V
                z2.b = new ArrayList();
                z2.e = new ArrayList();
                this.mGapWorker = z2;
                Display display0 = G0.getDisplay(this);
                if(this.isInEditMode() || display0 == null) {
                    f = 60.0f;
                }
                else {
                    f = display0.getRefreshRate();
                    if(f < 30.0f) {
                        f = 60.0f;
                    }
                }
                Z z3 = this.mGapWorker;
                z3.d = (long)(1000000000.0f / f);
                threadLocal0.set(z3);
            }
            this.mGapWorker.add(this);
        }
    }

    public void onChildAttachedToWindow(View view0) {
    }

    public void onChildDetachedFromWindow(View view0) {
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Y0 y00 = this.mItemAnimator;
        if(y00 != null) {
            y00.endAnimations();
        }
        this.stopScroll();
        this.mIsAttached = false;
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        this.removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        while(X1.d.acquire() != null) {
        }
        n1 n10 = this.mRecycler;
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = n10.c;
            if(v >= arrayList0.size()) {
                break;
            }
            M0.a.callPoolingContainerOnRelease(((z1)arrayList0.get(v)).itemView);
        }
        n10.e(n10.i.mAdapter, false);
        M0.a.callPoolingContainerOnReleaseForChildren(this);
        if(RecyclerView.ALLOW_THREAD_GAP_WORK) {
            Z z0 = this.mGapWorker;
            if(z0 != null) {
                z0.remove(this);
                this.mGapWorker = null;
            }
        }
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        int v = this.mItemDecorations.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((a1)this.mItemDecorations.get(v1)).onDraw(canvas0, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        ++this.mLayoutOrScrollCounter;
    }

    public void onExitLayoutOrScroll() {
        this.onExitLayoutOrScroll(true);
    }

    public void onExitLayoutOrScroll(boolean z) {
        int v = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = v;
        if(v < 1) {
            if(RecyclerView.sDebugAssertionsEnabled && v < 0) {
                throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.mLayoutOrScrollCounter = 0;
            if(z) {
                int v1 = this.mEatenAccessibilityChangeFlags;
                this.mEatenAccessibilityChangeFlags = 0;
                if(v1 != 0 && this.isAccessibilityEnabled()) {
                    AccessibilityEvent accessibilityEvent0 = AccessibilityEvent.obtain();
                    accessibilityEvent0.setEventType(0x800);
                    G0.c.setContentChangeTypes(accessibilityEvent0, v1);
                    this.sendAccessibilityEventUnchecked(accessibilityEvent0);
                }
                this.dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    @Override  // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent0) {
        float f1;
        float f;
        if(this.mLayout == null) {
            return false;
        }
        if(this.mLayoutSuppressed) {
            return false;
        }
        if(motionEvent0.getAction() == 8) {
            if((motionEvent0.getSource() & 2) != 0) {
                f = this.mLayout.canScrollVertically() ? -motionEvent0.getAxisValue(9) : 0.0f;
                f1 = this.mLayout.canScrollHorizontally() ? motionEvent0.getAxisValue(10) : 0.0f;
            }
            else if((motionEvent0.getSource() & 0x400000) == 0) {
                f = 0.0f;
                f1 = 0.0f;
            }
            else {
                float f2 = motionEvent0.getAxisValue(26);
                if(this.mLayout.canScrollVertically()) {
                    f = -f2;
                    f1 = 0.0f;
                }
                else if(this.mLayout.canScrollHorizontally()) {
                    f1 = f2;
                    f = 0.0f;
                }
                else {
                    f = 0.0f;
                    f1 = 0.0f;
                }
            }
            if(f != 0.0f || f1 != 0.0f) {
                this.g(motionEvent0, ((int)(f1 * this.mScaledHorizontalScrollFactor)), ((int)(f * this.mScaledVerticalScrollFactor)));
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        boolean z3;
        boolean z2;
        if(this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if(this.e(motionEvent0)) {
            this.m();
            this.setScrollState(0);
            return true;
        }
        f1 f10 = this.mLayout;
        if(f10 == null) {
            return false;
        }
        boolean z = f10.canScrollHorizontally();
        boolean z1 = this.mLayout.canScrollVertically();
        if(this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent0);
        int v = motionEvent0.getActionMasked();
        int v1 = motionEvent0.getActionIndex();
        switch(v) {
            case 0: {
                if(this.mIgnoreMotionEventTillDown) {
                    this.mIgnoreMotionEventTillDown = false;
                }
                this.mScrollPointerId = motionEvent0.getPointerId(0);
                float f = motionEvent0.getX();
                this.mLastTouchX = (int)(f + 0.5f);
                this.mInitialTouchX = (int)(f + 0.5f);
                float f1 = motionEvent0.getY();
                this.mLastTouchY = (int)(f1 + 0.5f);
                this.mInitialTouchY = (int)(f1 + 0.5f);
                if(this.mLeftGlow == null || androidx.core.widget.l.getDistance(this.mLeftGlow) == 0.0f || this.canScrollHorizontally(-1)) {
                    z2 = false;
                }
                else {
                    androidx.core.widget.l.onPullDistance(this.mLeftGlow, 0.0f, 1.0f - motionEvent0.getY() / ((float)this.getHeight()));
                    z2 = true;
                }
                if(this.mRightGlow != null && androidx.core.widget.l.getDistance(this.mRightGlow) != 0.0f && !this.canScrollHorizontally(1)) {
                    androidx.core.widget.l.onPullDistance(this.mRightGlow, 0.0f, motionEvent0.getY() / ((float)this.getHeight()));
                    z2 = true;
                }
                if(this.mTopGlow != null && androidx.core.widget.l.getDistance(this.mTopGlow) != 0.0f && !this.canScrollVertically(-1)) {
                    androidx.core.widget.l.onPullDistance(this.mTopGlow, 0.0f, motionEvent0.getX() / ((float)this.getWidth()));
                    z2 = true;
                }
                if(this.mBottomGlow != null && androidx.core.widget.l.getDistance(this.mBottomGlow) != 0.0f && !this.canScrollVertically(1)) {
                    androidx.core.widget.l.onPullDistance(this.mBottomGlow, 0.0f, 1.0f - motionEvent0.getX() / ((float)this.getWidth()));
                    z2 = true;
                }
                if(z2 || this.mScrollState == 2) {
                    this.getParent().requestDisallowInterceptTouchEvent(true);
                    this.setScrollState(1);
                    this.stopNestedScroll(1);
                }
                this.mNestedOffsets[1] = 0;
                this.mNestedOffsets[0] = 0;
                if(z1) {
                    z |= 2;
                }
                this.startNestedScroll(((int)z), 0);
                return this.mScrollState == 1;
            }
            case 1: {
                this.mVelocityTracker.clear();
                this.stopNestedScroll(0);
                return this.mScrollState == 1;
            }
            case 2: {
                int v2 = motionEvent0.findPointerIndex(this.mScrollPointerId);
                if(v2 < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                float f2 = motionEvent0.getX(v2);
                float f3 = motionEvent0.getY(v2);
                if(this.mScrollState != 1) {
                    int v3 = ((int)(f3 + 0.5f)) - this.mInitialTouchY;
                    if(!z || Math.abs(((int)(f2 + 0.5f)) - this.mInitialTouchX) <= this.mTouchSlop) {
                        z3 = false;
                    }
                    else {
                        this.mLastTouchX = (int)(f2 + 0.5f);
                        z3 = true;
                    }
                    if(z1 && Math.abs(v3) > this.mTouchSlop) {
                        this.mLastTouchY = (int)(f3 + 0.5f);
                        z3 = true;
                    }
                    if(z3) {
                        this.setScrollState(1);
                        return this.mScrollState == 1;
                    }
                }
                return this.mScrollState == 1;
            }
            case 3: {
                this.m();
                this.setScrollState(0);
                return this.mScrollState == 1;
            }
            case 5: {
                this.mScrollPointerId = motionEvent0.getPointerId(v1);
                float f4 = motionEvent0.getX(v1);
                this.mLastTouchX = (int)(f4 + 0.5f);
                this.mInitialTouchX = (int)(f4 + 0.5f);
                float f5 = motionEvent0.getY(v1);
                this.mLastTouchY = (int)(f5 + 0.5f);
                this.mInitialTouchY = (int)(f5 + 0.5f);
                return this.mScrollState == 1;
            }
            case 6: {
                this.h(motionEvent0);
                return this.mScrollState == 1;
            }
            default: {
                return this.mScrollState == 1;
            }
        }
    }

    @Override  // android.view.ViewGroup
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        u.beginSection("RV OnLayout");
        this.dispatchLayout();
        u.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override  // android.view.View
    public void onMeasure(int v, int v1) {
        boolean z = false;
        f1 f10 = this.mLayout;
        if(f10 == null) {
            this.defaultOnMeasure(v, v1);
            return;
        }
        if(f10.isAutoMeasureEnabled()) {
            int v2 = View.MeasureSpec.getMode(v);
            int v3 = View.MeasureSpec.getMode(v1);
            this.mLayout.onMeasure(this.mRecycler, this.mState, v, v1);
            if(v2 == 0x40000000 && v3 == 0x40000000) {
                z = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z;
            if(!z && this.mAdapter != null) {
                if(this.mState.e == 1) {
                    this.c();
                }
                this.mLayout.setMeasureSpecs(v, v1);
                this.mState.j = true;
                this.d();
                this.mLayout.setMeasuredDimensionFromChildren(v, v1);
                if(this.mLayout.shouldMeasureTwice()) {
                    this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0x40000000), View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 0x40000000));
                    this.mState.j = true;
                    this.d();
                    this.mLayout.setMeasuredDimensionFromChildren(v, v1);
                }
                this.mLastAutoMeasureNonExactMeasuredWidth = this.getMeasuredWidth();
                this.mLastAutoMeasureNonExactMeasuredHeight = this.getMeasuredHeight();
                return;
            }
            return;
        }
        if(this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, v, v1);
            return;
        }
        if(this.mAdapterUpdateDuringMeasure) {
            this.startInterceptRequestLayout();
            this.onEnterLayoutOrScroll();
            this.i();
            this.onExitLayoutOrScroll();
            v1 v10 = this.mState;
            if(v10.l) {
                v10.h = true;
            }
            else {
                this.mAdapterHelper.c();
                this.mState.h = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            this.stopInterceptRequestLayout(false);
        }
        else if(this.mState.l) {
            this.setMeasuredDimension(this.getMeasuredWidth(), this.getMeasuredHeight());
            return;
        }
        Q0 q00 = this.mAdapter;
        this.mState.f = q00 == null ? 0 : q00.getItemCount();
        this.startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, v, v1);
        this.stopInterceptRequestLayout(false);
        this.mState.h = false;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int v, Rect rect0) {
        return this.isComputingLayout() ? false : super.onRequestFocusInDescendants(v, rect0);
    }

    @Override  // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        this.mPendingSavedState = (SavedState)parcelable0;
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.requestLayout();
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());  // 初始化器: Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V
        SavedState recyclerView$SavedState0 = this.mPendingSavedState;
        if(recyclerView$SavedState0 != null) {
            parcelable0.c = recyclerView$SavedState0.c;
            return parcelable0;
        }
        f1 f10 = this.mLayout;
        if(f10 != null) {
            parcelable0.c = f10.onSaveInstanceState();
            return parcelable0;
        }
        parcelable0.c = null;
        return parcelable0;
    }

    public void onScrollStateChanged(int v) {
    }

    public void onScrolled(int v, int v1) {
    }

    @Override  // android.view.View
    public void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(v != v2 || v1 != v3) {
            this.invalidateGlows();
        }
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z3;
        boolean z;
        if(!this.mLayoutSuppressed && !this.mIgnoreMotionEventTillDown) {
            j1 j10 = this.mInterceptingOnItemTouchListener;
            if(j10 != null) {
                j10.onTouchEvent(this, motionEvent0);
                switch(motionEvent0.getAction()) {
                    case 1: 
                    case 3: {
                        this.mInterceptingOnItemTouchListener = null;
                    }
                }
                z = true;
            }
            else if(motionEvent0.getAction() == 0) {
                z = false;
            }
            else {
                z = this.e(motionEvent0);
            }
            if(z) {
                this.m();
                this.setScrollState(0);
                return true;
            }
            f1 f10 = this.mLayout;
            if(f10 == null) {
                return false;
            }
            boolean z1 = f10.canScrollHorizontally();
            boolean z2 = this.mLayout.canScrollVertically();
            if(this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            int v = motionEvent0.getActionMasked();
            int v1 = motionEvent0.getActionIndex();
            if(v == 0) {
                this.mNestedOffsets[1] = 0;
                this.mNestedOffsets[0] = 0;
            }
            MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
            motionEvent1.offsetLocation(((float)this.mNestedOffsets[0]), ((float)this.mNestedOffsets[1]));
            switch(v) {
                case 0: {
                    this.mScrollPointerId = motionEvent0.getPointerId(0);
                    float f = motionEvent0.getX();
                    this.mLastTouchX = (int)(f + 0.5f);
                    this.mInitialTouchX = (int)(f + 0.5f);
                    float f1 = motionEvent0.getY();
                    this.mLastTouchY = (int)(f1 + 0.5f);
                    this.mInitialTouchY = (int)(f1 + 0.5f);
                    if(z2) {
                        z1 |= 2;
                    }
                    this.startNestedScroll(((int)z1), 0);
                    this.mVelocityTracker.addMovement(motionEvent1);
                    break;
                }
                case 1: {
                    this.mVelocityTracker.addMovement(motionEvent1);
                    this.mVelocityTracker.computeCurrentVelocity(1000, ((float)this.mMaxFlingVelocity));
                    float f2 = z1 ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                    float f3 = z2 ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                    if(f2 == 0.0f && f3 == 0.0f || !this.fling(((int)f2), ((int)f3))) {
                        this.setScrollState(0);
                    }
                    this.m();
                    break;
                }
                case 2: {
                    int v2 = motionEvent0.findPointerIndex(this.mScrollPointerId);
                    if(v2 < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    float f4 = motionEvent0.getX(v2);
                    float f5 = motionEvent0.getY(v2);
                    int v3 = this.mLastTouchX - ((int)(f4 + 0.5f));
                    int v4 = this.mLastTouchY - ((int)(f5 + 0.5f));
                    if(this.mScrollState != 1) {
                        if(z1) {
                            v3 = v3 <= 0 ? Math.min(0, v3 + this.mTouchSlop) : Math.max(0, v3 - this.mTouchSlop);
                            z3 = v3 == 0 ? false : true;
                        }
                        else {
                            z3 = false;
                        }
                        if(z2) {
                            v4 = v4 <= 0 ? Math.min(0, v4 + this.mTouchSlop) : Math.max(0, v4 - this.mTouchSlop);
                            if(v4 != 0) {
                                z3 = true;
                            }
                        }
                        if(z3) {
                            this.setScrollState(1);
                        }
                    }
                    if(this.mScrollState == 1) {
                        this.mReusableIntPair[0] = 0;
                        this.mReusableIntPair[1] = 0;
                        int v5 = v3 - this.j(motionEvent0.getY(), v3);
                        int v6 = v4 - this.k(motionEvent0.getX(), v4);
                        if(this.dispatchNestedPreScroll((z1 ? v5 : 0), (z2 ? v6 : 0), this.mReusableIntPair, this.mScrollOffset, 0)) {
                            v5 -= this.mReusableIntPair[0];
                            v6 -= this.mReusableIntPair[1];
                            this.mNestedOffsets[0] += this.mScrollOffset[0];
                            this.mNestedOffsets[1] += this.mScrollOffset[1];
                            this.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.mLastTouchX = ((int)(f4 + 0.5f)) - this.mScrollOffset[0];
                        this.mLastTouchY = ((int)(f5 + 0.5f)) - this.mScrollOffset[1];
                        if(this.scrollByInternal((z1 ? v5 : 0), (z2 ? v6 : 0), motionEvent0, 0)) {
                            this.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        Z z4 = this.mGapWorker;
                        if(z4 != null && (v5 != 0 || v6 != 0)) {
                            z4.a(this, v5, v6);
                        }
                    }
                    this.mVelocityTracker.addMovement(motionEvent1);
                    break;
                }
                case 3: {
                    this.m();
                    this.setScrollState(0);
                    this.mVelocityTracker.addMovement(motionEvent1);
                    break;
                }
                case 5: {
                    this.mScrollPointerId = motionEvent0.getPointerId(v1);
                    float f6 = motionEvent0.getX(v1);
                    this.mLastTouchX = (int)(f6 + 0.5f);
                    this.mInitialTouchX = (int)(f6 + 0.5f);
                    float f7 = motionEvent0.getY(v1);
                    this.mLastTouchY = (int)(f7 + 0.5f);
                    this.mInitialTouchY = (int)(f7 + 0.5f);
                    this.mVelocityTracker.addMovement(motionEvent1);
                    break;
                }
                case 6: {
                    this.h(motionEvent0);
                    this.mVelocityTracker.addMovement(motionEvent1);
                    break;
                }
                default: {
                    this.mVelocityTracker.addMovement(motionEvent1);
                }
            }
            motionEvent1.recycle();
            return true;
        }
        return false;
    }

    public void postAnimationRunner() {
        if(!this.mPostedAnimatorRunner && this.mIsAttached) {
            G0.postOnAnimation(this, this.mItemAnimatorRunner);
            this.mPostedAnimatorRunner = true;
        }
    }

    public void processDataSetCompletelyChanged(boolean z) {
        this.mDispatchItemsChangedEvent |= z;
        this.mDataSetHasChangedAfterLayout = true;
        this.markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(z1 z10, X0 x00) {
        z10.setFlags(0, 0x2000);
        if(this.mState.i && z10.isUpdated() && !z10.isRemoved() && !z10.shouldIgnore()) {
            long v = this.getChangedHolderKey(z10);
            this.mViewInfoStore.b.put(v, z10);
        }
        z0 z00 = this.mViewInfoStore.a;
        X1 x10 = (X1)z00.get(z10);
        if(x10 == null) {
            x10 = X1.a();
            z00.put(z10, x10);
        }
        x10.b = x00;
        x10.a |= 4;
    }

    public void removeAndRecycleViews() {
        Y0 y00 = this.mItemAnimator;
        if(y00 != null) {
            y00.endAnimations();
        }
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.clear();
    }

    public boolean removeAnimatingView(View view0) {
        this.startInterceptRequestLayout();
        p p0 = this.mChildHelper;
        n n0 = p0.b;
        N0 n00 = p0.a;
        int v = p0.d;
        boolean z = true;
        if(v == 1) {
            if(p0.e != view0) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z = false;
        }
        else {
            if(v == 2) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
            }
            try {
                p0.d = 2;
                int v1 = n00.indexOfChild(view0);
                if(v1 == -1) {
                    p0.h(view0);
                    goto label_26;
                }
                else if(n0.d(v1)) {
                    n0.f(v1);
                    p0.h(view0);
                    n00.removeViewAt(v1);
                    goto label_26;
                }
                else {
                    p0.d = 0;
                    z = false;
                }
                goto label_27;
            }
            catch(Throwable throwable0) {
                p0.d = 0;
                throw throwable0;
            }
        label_26:
            p0.d = 0;
        }
    label_27:
        if(z) {
            z1 z10 = RecyclerView.getChildViewHolderInt(view0);
            this.mRecycler.l(z10);
            this.mRecycler.h(z10);
            if(RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "after removing animated view: " + view0 + ", " + this);
            }
        }
        this.stopInterceptRequestLayout(!z);
        return z;
    }

    @Override  // android.view.ViewGroup
    public void removeDetachedView(View view0, boolean z) {
        z1 z10 = RecyclerView.getChildViewHolderInt(view0);
        if(z10 != null) {
            if(z10.isTmpDetached()) {
                z10.clearTmpDetachFlag();
                view0.clearAnimation();
                this.dispatchChildDetached(view0);
                super.removeDetachedView(view0, z);
                return;
            }
            if(z10.shouldIgnore()) {
                view0.clearAnimation();
                this.dispatchChildDetached(view0);
                super.removeDetachedView(view0, z);
                return;
            }
            StringBuilder stringBuilder0 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
            stringBuilder0.append(z10);
            throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.k(this, stringBuilder0));
        }
        if(!RecyclerView.sDebugAssertionsEnabled) {
            view0.clearAnimation();
            this.dispatchChildDetached(view0);
            super.removeDetachedView(view0, z);
            return;
        }
        StringBuilder stringBuilder1 = new StringBuilder("No ViewHolder found for child: ");
        stringBuilder1.append(view0);
        throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.k(this, stringBuilder1));
    }

    public void removeItemDecoration(a1 a10) {
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(a10);
        if(this.mItemDecorations.isEmpty()) {
            this.setWillNotDraw(this.getOverScrollMode() == 2);
        }
        this.markItemDecorInsetsDirty();
        this.requestLayout();
    }

    public void removeItemDecorationAt(int v) {
        int v1 = this.getItemDecorationCount();
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException(v + " is an invalid index for size " + v1);
        }
        this.removeItemDecoration(this.getItemDecorationAt(v));
    }

    public void removeOnChildAttachStateChangeListener(h1 h10) {
        List list0 = this.mOnChildAttachStateListeners;
        if(list0 == null) {
            return;
        }
        list0.remove(h10);
    }

    public void removeOnItemTouchListener(j1 j10) {
        this.mOnItemTouchListeners.remove(j10);
        if(this.mInterceptingOnItemTouchListener == j10) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(k1 k10) {
        List list0 = this.mScrollListeners;
        if(list0 != null) {
            list0.remove(k10);
        }
    }

    public void removeRecyclerListener(o1 o10) {
        this.mRecyclerListeners.remove(o10);
    }

    public void repositionShadowingViews() {
        int v = this.mChildHelper.d();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = this.mChildHelper.c(v1);
            z1 z10 = this.getChildViewHolder(view0);
            if(z10 != null) {
                z1 z11 = z10.mShadowingHolder;
                if(z11 != null) {
                    View view1 = z11.itemView;
                    int v2 = view0.getLeft();
                    int v3 = view0.getTop();
                    if(v2 != view1.getLeft() || v3 != view1.getTop()) {
                        view1.layout(v2, v3, view1.getWidth() + v2, view1.getHeight() + v3);
                    }
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    public void requestChildFocus(View view0, View view1) {
        if(!this.mLayout.onRequestChildFocus(this, this.mState, view0, view1) && view1 != null) {
            this.l(view0, view1);
        }
        super.requestChildFocus(view0, view1);
    }

    @Override  // android.view.ViewGroup
    public boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
        return this.mLayout.requestChildRectangleOnScreen(this, view0, rect0, z);
    }

    @Override  // android.view.ViewGroup
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int v = this.mOnItemTouchListeners.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((j1)this.mOnItemTouchListeners.get(v1)).onRequestDisallowInterceptTouchEvent(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if(this.mInterceptRequestLayoutDepth == 0 && !this.mLayoutSuppressed) {
            super.requestLayout();
            return;
        }
        this.mLayoutWasDefered = true;
    }

    public void saveOldPositions() {
        int v = this.mChildHelper.a.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            z1 z10 = RecyclerView.getChildViewHolderInt(this.mChildHelper.a.getChildAt(v1));
            if(RecyclerView.sDebugAssertionsEnabled && z10.mPosition == -1 && !z10.isRemoved()) {
                throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
            }
            if(!z10.shouldIgnore()) {
                z10.saveOldPosition();
            }
        }
    }

    @Override  // android.view.View
    public void scrollBy(int v, int v1) {
        f1 f10 = this.mLayout;
        if(f10 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if(this.mLayoutSuppressed) {
            return;
        }
        boolean z = f10.canScrollHorizontally();
        boolean z1 = this.mLayout.canScrollVertically();
        if(z || z1) {
            if(!z) {
                v = 0;
            }
            if(!z1) {
                v1 = 0;
            }
            this.scrollByInternal(v, v1, null, 0);
        }
    }

    public boolean scrollByInternal(int v, int v1, MotionEvent motionEvent0, int v2) {
        boolean z;
        int v8;
        int v7;
        int v6;
        int v5;
        this.consumePendingUpdateOperations();
        if(this.mAdapter == null) {
            v5 = 0;
            v6 = 0;
            v7 = 0;
            v8 = 0;
        }
        else {
            this.mReusableIntPair[0] = 0;
            this.mReusableIntPair[1] = 0;
            this.scrollStep(v, v1, this.mReusableIntPair);
            int v3 = this.mReusableIntPair[0];
            int v4 = v1 - this.mReusableIntPair[1];
            v5 = this.mReusableIntPair[1];
            v6 = v3;
            v7 = v - v3;
            v8 = v4;
        }
        if(!this.mItemDecorations.isEmpty()) {
            this.invalidate();
        }
        this.mReusableIntPair[0] = 0;
        this.mReusableIntPair[1] = 0;
        this.dispatchNestedScroll(v6, v5, v7, v8, this.mScrollOffset, v2, this.mReusableIntPair);
        int v9 = this.mReusableIntPair[0];
        int v10 = this.mReusableIntPair[1];
        int v11 = this.mLastTouchX;
        int v12 = this.mScrollOffset[0];
        this.mLastTouchX = v11 - v12;
        int v13 = this.mLastTouchY;
        int v14 = this.mScrollOffset[1];
        this.mLastTouchY = v13 - v14;
        this.mNestedOffsets[0] += v12;
        this.mNestedOffsets[1] += v14;
        if(this.getOverScrollMode() != 2) {
            if(motionEvent0 != null && !S.isFromSource(motionEvent0, 0x2002)) {
                float f = motionEvent0.getX();
                float f1 = (float)(v7 - v9);
                float f2 = motionEvent0.getY();
                float f3 = (float)(v8 - v10);
                if(Float.compare(f1, 0.0f) < 0) {
                    this.ensureLeftGlow();
                    androidx.core.widget.l.onPullDistance(this.mLeftGlow, -f1 / ((float)this.getWidth()), 1.0f - f2 / ((float)this.getHeight()));
                    z = true;
                }
                else if(f1 > 0.0f) {
                    this.ensureRightGlow();
                    androidx.core.widget.l.onPullDistance(this.mRightGlow, f1 / ((float)this.getWidth()), f2 / ((float)this.getHeight()));
                    z = true;
                }
                else {
                    z = false;
                }
                if(f3 < 0.0f) {
                    this.ensureTopGlow();
                    androidx.core.widget.l.onPullDistance(this.mTopGlow, -f3 / ((float)this.getHeight()), f / ((float)this.getWidth()));
                    z = true;
                }
                else if(f3 > 0.0f) {
                    this.ensureBottomGlow();
                    androidx.core.widget.l.onPullDistance(this.mBottomGlow, f3 / ((float)this.getHeight()), 1.0f - f / ((float)this.getWidth()));
                    z = true;
                }
                if(z || f1 != 0.0f || f3 != 0.0f) {
                    G0.postInvalidateOnAnimation(this);
                }
            }
            this.considerReleasingGlowsOnScroll(v, v1);
        }
        if(v6 != 0 || v5 != 0) {
            this.dispatchOnScrolled(v6, v5);
        }
        if(!this.awakenScrollBars()) {
            this.invalidate();
        }
        return v9 != 0 || v10 != 0 || v6 != 0 || v5 != 0;
    }

    public void scrollStep(int v, int v1, int[] arr_v) {
        this.startInterceptRequestLayout();
        this.onEnterLayoutOrScroll();
        u.beginSection("RV Scroll");
        this.fillRemainingScrollValues(this.mState);
        int v2 = v == 0 ? 0 : this.mLayout.scrollHorizontallyBy(v, this.mRecycler, this.mState);
        int v3 = v1 == 0 ? 0 : this.mLayout.scrollVerticallyBy(v1, this.mRecycler, this.mState);
        u.endSection();
        this.repositionShadowingViews();
        this.onExitLayoutOrScroll();
        this.stopInterceptRequestLayout(false);
        if(arr_v != null) {
            arr_v[0] = v2;
            arr_v[1] = v3;
        }
    }

    @Override  // android.view.View
    public void scrollTo(int v, int v1) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int v) {
        if(this.mLayoutSuppressed) {
            return;
        }
        this.stopScroll();
        f1 f10 = this.mLayout;
        if(f10 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        f10.scrollToPosition(v);
        this.awakenScrollBars();
    }

    @Override  // android.view.View
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent0) {
        if(this.shouldDeferAccessibilityEvent(accessibilityEvent0)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent0);
    }

    public void setAccessibilityDelegateCompat(B1 b10) {
        this.mAccessibilityDelegate = b10;
        G0.setAccessibilityDelegate(this, b10);
    }

    public void setAdapter(Q0 q00) {
        this.setLayoutFrozen(false);
        this.n(q00, false, true);
        this.processDataSetCompletelyChanged(false);
        this.requestLayout();
    }

    public void setChildDrawingOrderCallback(T0 t00) {
        if(t00 == this.mChildDrawingOrderCallback) {
            return;
        }
        this.mChildDrawingOrderCallback = t00;
        this.setChildrenDrawingOrderEnabled(t00 != null);
    }

    public boolean setChildImportantForAccessibilityInternal(z1 z10, int v) {
        if(this.isComputingLayout()) {
            z10.mPendingAccessibilityState = v;
            this.mPendingAccessibilityImportanceChange.add(z10);
            return false;
        }
        G0.setImportantForAccessibility(z10.itemView, v);
        return true;
    }

    @Override  // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if(z != this.mClipToPadding) {
            this.invalidateGlows();
        }
        this.mClipToPadding = z;
        super.setClipToPadding(z);
        if(this.mFirstLayoutComplete) {
            this.requestLayout();
        }
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        RecyclerView.sDebugAssertionsEnabled = z;
    }

    public void setEdgeEffectFactory(U0 u00) {
        l.checkNotNull(u00);
        this.mEdgeEffectFactory = u00;
        this.invalidateGlows();
    }

    public void setHasFixedSize(boolean z) {
        this.mHasFixedSize = z;
    }

    public void setItemAnimator(Y0 y00) {
        Y0 y01 = this.mItemAnimator;
        if(y01 != null) {
            y01.endAnimations();
            this.mItemAnimator.a = null;
        }
        this.mItemAnimator = y00;
        if(y00 != null) {
            y00.a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int v) {
        this.mRecycler.setViewCacheSize(v);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        this.suppressLayout(z);
    }

    public void setLayoutManager(f1 f10) {
        N0 n00;
        if(f10 == this.mLayout) {
            return;
        }
        this.stopScroll();
        if(this.mLayout == null) {
            this.mRecycler.clear();
        }
        else {
            Y0 y00 = this.mItemAnimator;
            if(y00 != null) {
                y00.endAnimations();
            }
            this.mLayout.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
            this.mRecycler.clear();
            if(this.mIsAttached) {
                this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        }
        p p0 = this.mChildHelper;
        p0.b.g();
        ArrayList arrayList0 = p0.c;
        for(int v = arrayList0.size() - 1; true; --v) {
            n00 = p0.a;
            if(v < 0) {
                break;
            }
            n00.onLeftHiddenState(((View)arrayList0.get(v)));
            arrayList0.remove(v);
        }
        n00.removeAllViews();
        this.mLayout = f10;
        if(f10 != null) {
            if(f10.mRecyclerView != null) {
                goto label_34;
            }
            f10.setRecyclerView(this);
            if(this.mIsAttached) {
                this.mLayout.dispatchAttachedToWindow(this);
                this.mRecycler.m();
                this.requestLayout();
                return;
            label_34:
                StringBuilder stringBuilder0 = new StringBuilder("LayoutManager ");
                stringBuilder0.append(f10);
                stringBuilder0.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.k(f10.mRecyclerView, stringBuilder0));
            }
        }
        this.mRecycler.m();
        this.requestLayout();
    }

    @Override  // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition0) {
        if(layoutTransition0 != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.getScrollingChildHelper().setNestedScrollingEnabled(z);
    }

    public void setOnFlingListener(i1 i10) {
        this.mOnFlingListener = i10;
    }

    @Deprecated
    public void setOnScrollListener(k1 k10) {
        this.mScrollListener = k10;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.mPreserveFocusAfterLayout = z;
    }

    public void setRecycledViewPool(m1 m10) {
        n1 n10 = this.mRecycler;
        RecyclerView recyclerView0 = n10.i;
        n10.e(recyclerView0.mAdapter, false);
        m1 m11 = n10.g;
        if(m11 != null) {
            --m11.b;
        }
        n10.g = m10;
        if(m10 != null && recyclerView0.getAdapter() != null) {
            ++n10.g.b;
        }
        n10.d();
    }

    @Deprecated
    public void setRecyclerListener(o1 o10) {
    }

    public void setScrollState(int v) {
        if(v == this.mScrollState) {
            return;
        }
        if(RecyclerView.sVerboseLoggingEnabled) {
            StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v, "setting scroll state to ", " from ");
            stringBuilder0.append(this.mScrollState);
            Log.d("RecyclerView", stringBuilder0.toString(), new Exception());
        }
        this.mScrollState = v;
        if(v != 2) {
            this.mViewFlinger.stop();
            f1 f10 = this.mLayout;
            if(f10 != null) {
                f10.stopSmoothScroller();
            }
        }
        this.dispatchOnScrollStateChanged(v);
    }

    public void setScrollingTouchSlop(int v) {
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(this.getContext());
        switch(v) {
            case 0: {
                break;
            }
            case 1: {
                this.mTouchSlop = viewConfiguration0.getScaledPagingTouchSlop();
                return;
            }
            default: {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + v + "; using default value");
                break;
            }
        }
        this.mTouchSlop = viewConfiguration0.getScaledTouchSlop();
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        RecyclerView.sVerboseLoggingEnabled = z;
    }

    public void setViewCacheExtension(x1 x10) {
        this.mRecycler.h = x10;
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        int v = 0;
        if(this.isComputingLayout()) {
            int v1 = accessibilityEvent0 == null ? 0 : G0.c.getContentChangeTypes(accessibilityEvent0);
            if(v1 != 0) {
                v = v1;
            }
            this.mEatenAccessibilityChangeFlags |= v;
            return true;
        }
        return false;
    }

    public void smoothScrollBy(int v, int v1) {
        this.smoothScrollBy(v, v1, null);
    }

    public void smoothScrollBy(int v, int v1, Interpolator interpolator0) {
        this.smoothScrollBy(v, v1, interpolator0, 0x80000000);
    }

    public void smoothScrollBy(int v, int v1, Interpolator interpolator0, int v2) {
        this.smoothScrollBy(v, v1, interpolator0, v2, false);
    }

    public void smoothScrollBy(int v, int v1, Interpolator interpolator0, int v2, boolean z) {
        int v3 = 0;
        f1 f10 = this.mLayout;
        if(f10 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if(this.mLayoutSuppressed) {
            return;
        }
        if(!f10.canScrollHorizontally()) {
            v = 0;
        }
        if(!this.mLayout.canScrollVertically()) {
            v1 = 0;
        }
        if(v != 0 || v1 != 0) {
            if(v2 != 0x80000000 && v2 <= 0) {
                this.scrollBy(v, v1);
                return;
            }
            if(z) {
                if(v != 0) {
                    v3 = 1;
                }
                if(v1 != 0) {
                    v3 |= 2;
                }
                this.startNestedScroll(v3, 1);
            }
            this.mViewFlinger.smoothScrollBy(v, v1, v2, interpolator0);
        }
    }

    public void smoothScrollToPosition(int v) {
        if(this.mLayoutSuppressed) {
            return;
        }
        f1 f10 = this.mLayout;
        if(f10 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        f10.smoothScrollToPosition(this, this.mState, v);
    }

    public void startInterceptRequestLayout() {
        int v = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = v;
        if(v == 1 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public boolean startNestedScroll(int v) {
        return this.getScrollingChildHelper().startNestedScroll(v);
    }

    @Override  // androidx.core.view.T, androidx.core.view.U
    public boolean startNestedScroll(int v, int v1) {
        return this.getScrollingChildHelper().startNestedScroll(v, v1);
    }

    public void stopInterceptRequestLayout(boolean z) {
        if(this.mInterceptRequestLayoutDepth < 1) {
            if(RecyclerView.sDebugAssertionsEnabled) {
                throw new IllegalStateException(androidx.compose.ui.contentcapture.a.k(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.mInterceptRequestLayoutDepth = 1;
        }
        if(!z && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if(this.mInterceptRequestLayoutDepth == 1) {
            if(z && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                this.dispatchLayout();
            }
            if(!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        --this.mInterceptRequestLayoutDepth;
    }

    @Override  // androidx.core.view.T, androidx.core.view.U, android.view.View
    public void stopNestedScroll() {
        this.getScrollingChildHelper().stopNestedScroll();
    }

    @Override  // androidx.core.view.T, androidx.core.view.U
    public void stopNestedScroll(int v) {
        this.getScrollingChildHelper().stopNestedScroll(v);
    }

    public void stopScroll() {
        this.setScrollState(0);
        this.mViewFlinger.stop();
        f1 f10 = this.mLayout;
        if(f10 != null) {
            f10.stopSmoothScroller();
        }
    }

    @Override  // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if(z != this.mLayoutSuppressed) {
            this.assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if(!z) {
                this.mLayoutSuppressed = false;
                if(this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                    this.requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long v = SystemClock.uptimeMillis();
            this.onTouchEvent(MotionEvent.obtain(v, v, 3, 0.0f, 0.0f, 0));
            this.mLayoutSuppressed = true;
            this.mIgnoreMotionEventTillDown = true;
            this.stopScroll();
        }
    }

    public void swapAdapter(Q0 q00, boolean z) {
        this.setLayoutFrozen(false);
        this.n(q00, true, z);
        this.processDataSetCompletelyChanged(true);
        this.requestLayout();
    }

    public void viewRangeUpdate(int v, int v1, Object object0) {
        int v2 = this.mChildHelper.a.getChildCount();
        int v3 = v1 + v;
        for(int v4 = 0; v4 < v2; ++v4) {
            View view0 = this.mChildHelper.a.getChildAt(v4);
            z1 z10 = RecyclerView.getChildViewHolderInt(view0);
            if(z10 != null && !z10.shouldIgnore() && (z10.mPosition >= v && z10.mPosition < v3)) {
                z10.addFlags(2);
                z10.addChangePayload(object0);
                ((g1)view0.getLayoutParams()).c = true;
            }
        }
        n1 n10 = this.mRecycler;
        ArrayList arrayList0 = n10.c;
        for(int v5 = arrayList0.size() - 1; v5 >= 0; --v5) {
            z1 z11 = (z1)arrayList0.get(v5);
            if(z11 != null && (z11.mPosition >= v && z11.mPosition < v3)) {
                z11.addFlags(2);
                n10.g(v5);
            }
        }
    }
}

