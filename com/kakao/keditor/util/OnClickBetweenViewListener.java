package com.kakao.keditor.util;

import Z7.B;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.r1;
import androidx.recyclerview.widget.z1;
import com.kakao.keditor.internal.KeditorAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001F\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\bH\u0016¢\u0006\u0004\b\u000B\u0010\fR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u000F\u001A\u00020\u000E8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000F\u0010\u0010R\u0016\u0010\u0011\u001A\u00020\n8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001A\u00020\u000E8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0014\u001A\u00020\u000E8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/kakao/keditor/util/OnClickBetweenViewListener;", "Landroidx/recyclerview/widget/r1;", "Lcom/kakao/keditor/util/OnClickBetweenViewListener$OnClickListener;", "listener", "<init>", "(Lcom/kakao/keditor/util/OnClickBetweenViewListener$OnClickListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "motionEvent", "", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "Lcom/kakao/keditor/util/OnClickBetweenViewListener$OnClickListener;", "", "threshold", "F", "mIsClick", "Z", "mDownX", "mDownY", "OnClickListener", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class OnClickBetweenViewListener extends r1 {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\'\u0010\b\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001F\u0010\u000B\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u0004H&¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\u000E\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\u0004H&¢\u0006\u0004\b\u000E\u0010\fJ\u0017\u0010\u0011\u001A\u00020\u00072\u0006\u0010\u0010\u001A\u00020\u000FH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/keditor/util/OnClickBetweenViewListener$OnClickListener;", "", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroidx/recyclerview/widget/z1;", "aboveVh", "belowVh", "Lkotlin/L;", "onClickBetweenArea", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;Landroidx/recyclerview/widget/z1;)V", "lastVh", "onClickBottomArea", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/z1;)V", "firstVh", "onClickTopArea", "Landroid/view/View;", "findChildView", "onClickItem", "(Landroid/view/View;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public interface OnClickListener {
        void onClickBetweenArea(RecyclerView arg1, z1 arg2, z1 arg3);

        void onClickBottomArea(RecyclerView arg1, z1 arg2);

        void onClickItem(View arg1);

        void onClickTopArea(RecyclerView arg1, z1 arg2);
    }

    private final OnClickListener listener;
    private float mDownX;
    private float mDownY;
    private boolean mIsClick;
    private final float threshold;

    public OnClickBetweenViewListener(OnClickListener onClickBetweenViewListener$OnClickListener0) {
        A.checkNotNullParameter(onClickBetweenViewListener$OnClickListener0, "listener");
        super();
        this.listener = onClickBetweenViewListener$OnClickListener0;
        this.threshold = 10.0f;
    }

    @Override  // androidx.recyclerview.widget.r1
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        Integer integer3;
        Integer integer2;
        Integer integer1;
        int v4;
        Integer integer0;
        A.checkNotNullParameter(recyclerView0, "rv");
        A.checkNotNullParameter(motionEvent0, "motionEvent");
        int v = motionEvent0.getAction();
    alab1:
        switch(v & 0xFF) {
            case 0: {
                this.mDownX = motionEvent0.getX();
                this.mDownY = motionEvent0.getY();
                this.mIsClick = true;
                return false;
            label_9:
                switch(v & 0xFF) {
                    case 2: {
                        if(this.mIsClick && (Math.abs(this.mDownX - motionEvent0.getX()) > this.threshold || Math.abs(this.mDownY - motionEvent0.getY()) > this.threshold)) {
                            this.mIsClick = false;
                            return false;
                        }
                        break alab1;
                    }
                    case 3: {
                        goto label_14;
                    }
                    default: {
                        return false;
                    }
                }
            }
            case 1: {
            label_14:
                if(this.mIsClick) {
                    float f = motionEvent0.getY();
                    Q0 q00 = recyclerView0.getAdapter();
                    f1 f10 = recyclerView0.getLayoutManager();
                    if(f10 instanceof LinearLayoutManager && q00 != null) {
                        View view0 = recyclerView0.findChildViewUnder(motionEvent0.getX(), f);
                        if(view0 == null) {
                            int v1 = ((LinearLayoutManager)f10).findFirstVisibleItemPosition();
                            int v2 = ((LinearLayoutManager)f10).findLastVisibleItemPosition();
                            KeditorAdapter keditorAdapter0 = q00 instanceof KeditorAdapter ? ((KeditorAdapter)q00) : null;
                            int v3 = keditorAdapter0 == null ? 0 : keditorAdapter0.getFirstItemViewPosition();
                            if(v1 <= v3) {
                                z1 z10 = recyclerView0.findViewHolderForAdapterPosition(v3);
                                if(z10 == null) {
                                    integer0 = null;
                                }
                                else {
                                    View view1 = z10.itemView;
                                    integer0 = view1 == null ? null : view1.getTop();
                                }
                                if(integer0 != null && 0.0f < f && f < ((float)(((int)integer0)))) {
                                    this.listener.onClickTopArea(recyclerView0, z10);
                                    return false;
                                }
                            }
                            KeditorAdapter keditorAdapter1 = q00 instanceof KeditorAdapter ? ((KeditorAdapter)q00) : null;
                            if(keditorAdapter1 == null) {
                                v4 = 0;
                            }
                            else {
                                List list0 = keditorAdapter1.getItems();
                                v4 = list0 == null ? 0 : list0.size();
                            }
                            if(v4 != 0 && v2 >= q00.getItemCount() - 1) {
                                z1 z11 = recyclerView0.findViewHolderForAdapterPosition(B.coerceAtMost(v2, q00.getItemCount() - 1));
                                if(z11 == null) {
                                    integer1 = null;
                                }
                                else {
                                    View view2 = z11.itemView;
                                    integer1 = view2 == null ? null : view2.getBottom();
                                }
                                if(integer1 != null && ((float)(((int)integer1))) < f) {
                                    this.listener.onClickBottomArea(recyclerView0, z11);
                                    return false;
                                }
                            }
                            while(true) {
                                if(v1 >= v2) {
                                    break alab1;
                                }
                                z1 z12 = recyclerView0.findViewHolderForAdapterPosition(v1);
                                ++v1;
                                z1 z13 = recyclerView0.findViewHolderForAdapterPosition(v1);
                                if(z12 == null) {
                                    integer2 = null;
                                }
                                else {
                                    View view3 = z12.itemView;
                                    if(view3 != null) {
                                        integer2 = view3.getBottom();
                                    }
                                }
                                if(z13 == null) {
                                    integer3 = null;
                                }
                                else {
                                    View view4 = z13.itemView;
                                    if(view4 != null) {
                                        integer3 = view4.getTop();
                                    }
                                }
                                if(integer2 == null || integer3 == null || ((float)(((int)integer2))) >= f || f >= ((float)(((int)integer3)))) {
                                    continue;
                                }
                                this.listener.onClickBetweenArea(recyclerView0, z12, z13);
                                return false;
                            }
                        }
                        this.listener.onClickItem(view0);
                        return false;
                    }
                    return false;
                }
                break;
            }
            default: {
                goto label_9;
            }
        }
        return false;
    }
}

