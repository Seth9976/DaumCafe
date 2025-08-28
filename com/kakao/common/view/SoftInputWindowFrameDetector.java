package com.kakao.common.view;

import U7.v;
import android.graphics.Rect;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import com.kakao.common.util.UnitConversionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 52\u00020\u0001:\u00015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\"\u0010\b\u001A\u00020\u00078\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\b\u0010\t\u001A\u0004\b\b\u0010\n\"\u0004\b\u000B\u0010\fR\u0014\u0010\u000E\u001A\u00020\r8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u000E\u0010\u000FR\"\u0010\u0010\u001A\u00020\r8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0010\u0010\u000F\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R`\u0010\u0018\u001A@\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0004\u0018\u0001`\u00178\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u0014\u0010\u001F\u001A\u00020\u001E8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001F\u0010 R\u0014\u0010!\u001A\u00020\u001E8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010#\u001A\u00020\"8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b#\u0010$R(\u0010\'\u001A\u0004\u0018\u00010%2\b\u0010&\u001A\u0004\u0018\u00010%8\u0002@BX\u0082\u000E\u00A2\u0006\f\n\u0004\b\'\u0010(\"\u0004\b)\u0010*R\u0011\u0010,\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\b+\u0010\u0012R\u0011\u0010.\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\b-\u0010\u0012R\u0011\u00100\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\b/\u0010\u0012R\u0011\u00102\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\b1\u0010\u0012R\u0011\u00104\u001A\u00020\u00078F\u00A2\u0006\u0006\u001A\u0004\b3\u0010\n\u00A8\u00066"}, d2 = {"Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/view/View;", "", "isKeyboardOpen", "Z", "()Z", "setKeyboardOpen", "(Z)V", "", "defaultKeyboardHeight", "I", "keyboardHeight", "getKeyboardHeight", "()I", "setKeyboardHeight", "(I)V", "Lkotlin/Function8;", "Lkotlin/L;", "Lcom/kakao/keditor/delegate/FrameChangedListener;", "frameChangeListener", "LU7/v;", "getFrameChangeListener", "()LU7/v;", "setFrameChangeListener", "(LU7/v;)V", "Landroid/graphics/Rect;", "frame", "Landroid/graphics/Rect;", "tmp", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver;", "newVto", "vto", "Landroid/view/ViewTreeObserver;", "setVto", "(Landroid/view/ViewTreeObserver;)V", "getLeft", "left", "getTop", "top", "getRight", "right", "getBottom", "bottom", "getHasValidFrame", "hasValidFrame", "Companion", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SoftInputWindowFrameDetector {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/common/view/SoftInputWindowFrameDetector$Companion;", "", "()V", "withRootViewOf", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "view", "Landroid/view/View;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final SoftInputWindowFrameDetector withRootViewOf(View view0) {
            A.checkNotNullParameter(view0, "view");
            View view1 = view0.getRootView();
            A.checkNotNullExpressionValue(view1, "getRootView(...)");
            return new SoftInputWindowFrameDetector(view1, null);
        }
    }

    public static final Companion Companion;
    private final int defaultKeyboardHeight;
    private final Rect frame;
    private v frameChangeListener;
    private final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    private boolean isKeyboardOpen;
    private int keyboardHeight;
    private final Rect tmp;
    private final View view;
    private ViewTreeObserver vto;

    static {
        SoftInputWindowFrameDetector.Companion = new Companion(null);
    }

    private SoftInputWindowFrameDetector(View view0) {
        super();
        this.view = view0;
        int v = UnitConversionKt.dp2pxRoundDown(230.0f);
        this.defaultKeyboardHeight = v;
        this.keyboardHeight = v;
        Rect rect0 = new Rect();
        this.frame = rect0;
        this.tmp = new Rect();
        this.globalLayoutListener = new a(this, 0);
        view0.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            {
                SoftInputWindowFrameDetector.this = softInputWindowFrameDetector0;
                super();
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view0) {
                A.checkNotNullParameter(view0, "v");
                ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
                SoftInputWindowFrameDetector.access$setVto(SoftInputWindowFrameDetector.this, viewTreeObserver0);
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view0) {
                A.checkNotNullParameter(view0, "v");
                SoftInputWindowFrameDetector.access$setVto(SoftInputWindowFrameDetector.this, null);
            }
        });
        if(view0.isAttachedToWindow()) {
            this.setVto(view0.getViewTreeObserver());
        }
        SoftInputWindowFrameDetectorKt.getSoftInputWindowFrame(view0, rect0);
    }

    public SoftInputWindowFrameDetector(View view0, s s0) {
        this(view0);
    }

    public static final void access$setVto(SoftInputWindowFrameDetector softInputWindowFrameDetector0, ViewTreeObserver viewTreeObserver0) {
        softInputWindowFrameDetector0.setVto(viewTreeObserver0);
    }

    public final int getBottom() {
        return this.frame.bottom;
    }

    public final v getFrameChangeListener() {
        return this.frameChangeListener;
    }

    public final boolean getHasValidFrame() {
        return this.getRight() > this.getLeft() && this.isKeyboardOpen;
    }

    public final int getKeyboardHeight() {
        return this.keyboardHeight;
    }

    public final int getLeft() {
        return this.frame.left;
    }

    public final int getRight() {
        return this.frame.right;
    }

    public final int getTop() {
        return this.frame.top;
    }

    private static final void globalLayoutListener$lambda$0(SoftInputWindowFrameDetector softInputWindowFrameDetector0) {
        A.checkNotNullParameter(softInputWindowFrameDetector0, "this$0");
        softInputWindowFrameDetector0.tmp.set(softInputWindowFrameDetector0.frame);
        SoftInputWindowFrameDetectorKt.getSoftInputWindowFrame(softInputWindowFrameDetector0.view, softInputWindowFrameDetector0.frame);
        if(!A.areEqual(softInputWindowFrameDetector0.frame, softInputWindowFrameDetector0.tmp)) {
            softInputWindowFrameDetector0.isKeyboardOpen = softInputWindowFrameDetector0.frame.bottom < softInputWindowFrameDetector0.tmp.bottom;
        }
        int v = softInputWindowFrameDetector0.tmp.bottom;
        if(v != 0) {
            int v1 = softInputWindowFrameDetector0.frame.bottom;
            if(v1 != 0) {
                int v2 = Math.abs(v1 - v);
                if(v2 != 0 && softInputWindowFrameDetector0.keyboardHeight != v2 && v2 > softInputWindowFrameDetector0.defaultKeyboardHeight) {
                    softInputWindowFrameDetector0.keyboardHeight = v2;
                }
            }
        }
        v v3 = softInputWindowFrameDetector0.frameChangeListener;
        if(v3 != null) {
            v3.invoke(softInputWindowFrameDetector0.tmp.left, softInputWindowFrameDetector0.tmp.top, softInputWindowFrameDetector0.tmp.right, softInputWindowFrameDetector0.tmp.bottom, softInputWindowFrameDetector0.frame.left, softInputWindowFrameDetector0.frame.top, softInputWindowFrameDetector0.frame.right, softInputWindowFrameDetector0.frame.bottom);
        }
    }

    public final boolean isKeyboardOpen() {
        return this.isKeyboardOpen;
    }

    public final void setFrameChangeListener(v v0) {
        this.frameChangeListener = v0;
    }

    public final void setKeyboardHeight(int v) {
        this.keyboardHeight = v;
    }

    public final void setKeyboardOpen(boolean z) {
        this.isKeyboardOpen = z;
    }

    private final void setVto(ViewTreeObserver viewTreeObserver0) {
        ViewTreeObserver viewTreeObserver1 = this.vto;
        if(viewTreeObserver1 != null && viewTreeObserver1.isAlive()) {
            viewTreeObserver1.removeOnGlobalLayoutListener(this.globalLayoutListener);
        }
        this.vto = viewTreeObserver0;
        if(viewTreeObserver0 != null && viewTreeObserver0.isAlive()) {
            viewTreeObserver0.addOnGlobalLayoutListener(this.globalLayoutListener);
        }
    }
}

