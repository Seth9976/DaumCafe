package com.kakao.keditor.widget.extention;

import U7.a;
import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.common.view.SoftInputKt;
import com.kakao.keditor.standard.ViewStandardKt;
import com.kakao.keditor.widget.KeditorEditText;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001B\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u001F\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\f\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\tH\u0014¢\u0006\u0004\b\u000F\u0010\u0010J\u0019\u0010\u0014\u001A\u00020\u00132\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001A\u00020\u000E¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001A\u00020\u000E¢\u0006\u0004\b\u0018\u0010\u0017J1\u0010\u001C\u001A\u00020\u000E2\u0010\b\u0002\u0010\u001A\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\u00192\u0010\b\u0002\u0010\u001B\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\u0019¢\u0006\u0004\b\u001C\u0010\u001DJ\r\u0010\u001E\u001A\u00020\u000E¢\u0006\u0004\b\u001E\u0010\u0017R\"\u0010\u001F\u001A\u00020\u00138\u0004@\u0004X\u0084\u000E¢\u0006\u0012\n\u0004\b\u001F\u0010 \u001A\u0004\b\u001F\u0010!\"\u0004\b\"\u0010#R\u0018\u0010$\u001A\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b$\u0010%R\u001E\u0010&\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\u00198\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b&\u0010\'R\u0018\u0010(\u001A\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b(\u0010)R\u0011\u0010,\u001A\u00020\t8F¢\u0006\u0006\u001A\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/kakao/keditor/widget/extention/KeditorRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthSpec", "heightSpec", "Lkotlin/L;", "onMeasure", "(II)V", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "lockTouch", "()V", "unlockTouch", "Lkotlin/Function0;", "onResumedTouch", "onCanceledTouch", "recycleTouchEvent", "(LU7/a;LU7/a;)V", "clearEditTextFocusIfNecessary", "isEnableTouch", "Z", "()Z", "setEnableTouch", "(Z)V", "lastMovingTouchEvent", "Landroid/view/MotionEvent;", "onUnblockedTouch", "LU7/a;", "initialHeight_", "Ljava/lang/Integer;", "getInitialHeight", "()I", "initialHeight", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class KeditorRecyclerView extends RecyclerView {
    private Integer initialHeight_;
    private boolean isEnableTouch;
    private MotionEvent lastMovingTouchEvent;
    private a onUnblockedTouch;

    public KeditorRecyclerView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.isEnableTouch = true;
    }

    public KeditorRecyclerView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
        this.isEnableTouch = true;
    }

    public KeditorRecyclerView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.isEnableTouch = true;
    }

    public final void clearEditTextFocusIfNecessary() {
        View view0 = this.getFocusedChild();
        if(view0 != null) {
            ViewStandardKt.findAllKeditorEditText$default(view0, null, new l() {
                {
                    KeditorRecyclerView.this = keditorRecyclerView0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((KeditorEditText)object0));
                    return L.INSTANCE;
                }

                public final void invoke(KeditorEditText keditorEditText0) {
                    A.checkNotNullParameter(keditorEditText0, "editText");
                    if(keditorEditText0.hasFocus()) {
                        keditorEditText0.clearFocus();
                        Context context0 = KeditorRecyclerView.this.getContext();
                        A.checkNotNullExpressionValue(context0, "getContext(...)");
                        SoftInputKt.hideSoftInput(context0);
                    }
                }
            }, 1, null);
        }
    }

    @Override  // android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        if(!this.isEnableTouch) {
            this.lastMovingTouchEvent = motionEvent0;
            return true;
        }
        boolean z = super.dispatchTouchEvent(motionEvent0);
        a a0 = this.onUnblockedTouch;
        if(a0 != null) {
            a0.invoke();
            this.onUnblockedTouch = null;
        }
        return z;
    }

    public final int getInitialHeight() {
        Integer integer0 = this.initialHeight_;
        return integer0 == null ? this.getHeight() : ((int)integer0);
    }

    public final boolean isEnableTouch() {
        return this.isEnableTouch;
    }

    public final void lockTouch() {
        this.isEnableTouch = false;
    }

    @Override  // androidx.recyclerview.widget.RecyclerView
    public void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.initialHeight_ == null && this.getHeight() > 0 && this.getMeasuredHeight() > 0 && this.getHeight() == this.getMeasuredHeight()) {
            this.initialHeight_ = this.getHeight();
        }
    }

    public final void recycleTouchEvent(a a0, a a1) {
        MotionEvent motionEvent0 = this.lastMovingTouchEvent;
        if(motionEvent0 != null) {
            this.dispatchTouchEvent(motionEvent0);
            Integer integer0 = this.lastMovingTouchEvent == null ? null : this.lastMovingTouchEvent.getAction();
            if(integer0 == null || ((int)integer0) != 2) {
                if(a1 != null) {
                    a1.invoke();
                }
                a0 = null;
            }
            this.onUnblockedTouch = a0;
            this.lastMovingTouchEvent = null;
        }
    }

    public static void recycleTouchEvent$default(KeditorRecyclerView keditorRecyclerView0, a a0, a a1, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recycleTouchEvent");
        }
        if((v & 1) != 0) {
            a0 = null;
        }
        if((v & 2) != 0) {
            a1 = null;
        }
        keditorRecyclerView0.recycleTouchEvent(a0, a1);
    }

    public final void setEnableTouch(boolean z) {
        this.isEnableTouch = z;
    }

    public final void unlockTouch() {
        this.isEnableTouch = true;
    }
}

