package com.kakao.kphotopicker.widget.dragselection;

import U7.a;
import U7.l;
import android.os.Handler;
import android.view.MotionEvent;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j1;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001*\u0018\u0000 \\2\u00020\u0001:\u0001\\B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\f\u0010\rJ\u001F\u0010\u0012\u001A\u00020\u00062\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0014\u0010\bJ/\u0010\u0019\u001A\u00020\u00062\u0006\u0010\u0015\u001A\u00020\u00102\u0006\u0010\u0016\u001A\u00020\u00102\u0006\u0010\u0017\u001A\u00020\u00102\u0006\u0010\u0018\u001A\u00020\u0010H\u0002\u00A2\u0006\u0004\b\u0019\u0010\u001AJ!\u0010\u001D\u001A\u00020\n2\u0006\u0010\u001B\u001A\u00020\n2\n\b\u0002\u0010\u001C\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u001F\u0010#\u001A\u00020\n2\u0006\u0010 \u001A\u00020\u001F2\u0006\u0010\"\u001A\u00020!H\u0017\u00A2\u0006\u0004\b#\u0010$J\u001F\u0010%\u001A\u00020\u00062\u0006\u0010 \u001A\u00020\u001F2\u0006\u0010\"\u001A\u00020!H\u0017\u00A2\u0006\u0004\b%\u0010&J\u0017\u0010(\u001A\u00020\u00062\u0006\u0010\'\u001A\u00020\nH\u0017\u00A2\u0006\u0004\b(\u0010\rR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010+\u001A\u00020*8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b+\u0010,R\"\u0010-\u001A\u00020\u00108\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b-\u0010.\u001A\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001A\u00020\u00108\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b3\u0010.\u001A\u0004\b4\u00100\"\u0004\b5\u00102R\"\u00106\u001A\u00020\u00108\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b6\u0010.\u001A\u0004\b7\u00100\"\u0004\b8\u00102R6\u0010;\u001A\u0016\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u000109j\u0004\u0018\u0001`:8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b;\u0010<\u001A\u0004\b=\u0010>\"\u0004\b?\u0010@R0\u0010C\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010Aj\u0004\u0018\u0001`B8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bC\u0010D\u001A\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010I\u001A\u0004\u0018\u00010\u001F8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bK\u0010.R\u0016\u0010\u001C\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001C\u0010.R\u0016\u0010L\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010N\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bN\u0010.R\u0016\u0010O\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bO\u0010.R\u0016\u0010P\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bP\u0010.R\u0016\u0010Q\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bQ\u0010.R\u0016\u0010R\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bR\u0010MR\u0016\u0010S\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bS\u0010MR\u0016\u0010T\u001A\u00020\u00108\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bT\u0010.R\u0016\u0010U\u001A\u00020\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bU\u0010MR\u0016\u0010Y\u001A\u0004\u0018\u00010V8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bW\u0010XR\u0011\u0010Z\u001A\u00020\n8F\u00A2\u0006\u0006\u001A\u0004\bZ\u0010[\u00A8\u0006]"}, d2 = {"Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener;", "Landroidx/recyclerview/widget/j1;", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;", "receiver", "<init>", "(Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;)V", "Lkotlin/L;", "startAutoScroll", "()V", "stopAutoScroll", "", "scrolling", "notifyAutoScrollListener", "(Z)V", "", "y", "", "factor", "calculateScrollVelocity", "(FI)V", "onDragSelectionStop", "from", "to", "min", "max", "selectRange", "(IIII)V", "active", "initialSelection", "setIsActive", "(ZLjava/lang/Integer;)Z", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Landroid/view/MotionEvent;", "event", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallow", "onRequestDisallowInterceptTouchEvent", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;", "com/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener$autoScrollRunnable$1", "autoScrollRunnable", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener$autoScrollRunnable$1;", "hotspotHeight", "I", "getHotspotHeight", "()I", "setHotspotHeight", "(I)V", "hotspotOffsetTop", "getHotspotOffsetTop", "setHotspotOffsetTop", "hotspotOffsetBottom", "getHotspotOffsetBottom", "setHotspotOffsetBottom", "Lkotlin/Function1;", "Lcom/kakao/kphotopicker/widget/dragselection/AutoScrollListener;", "autoScrollListener", "LU7/l;", "getAutoScrollListener", "()LU7/l;", "setAutoScrollListener", "(LU7/l;)V", "Lkotlin/Function0;", "Lcom/kakao/kphotopicker/widget/dragselection/DragEndListener;", "dragEndListener", "LU7/a;", "getDragEndListener", "()LU7/a;", "setDragEndListener", "(LU7/a;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "lastDraggedIndex", "dragSelectActive", "Z", "minReached", "maxReached", "hotspotTopBoundEnd", "hotspotBottomBoundStart", "inTopHotspot", "inBottomHotspot", "autoScrollVelocity", "isAutoScrolling", "Landroid/os/Handler;", "getAutoScrollHandler", "()Landroid/os/Handler;", "autoScrollHandler", "isNowDragging", "()Z", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DragSelectTouchListener implements j1 {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0016\b\u0002\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000BR\u0014\u0010\r\u001A\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener$Companion;", "", "<init>", "()V", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;", "receiver", "Lkotlin/Function1;", "Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener;", "Lkotlin/L;", "config", "create", "(Lcom/kakao/kphotopicker/widget/dragselection/DragSelectReceiver;LU7/l;)Lcom/kakao/kphotopicker/widget/dragselection/DragSelectTouchListener;", "", "AUTO_SCROLL_DELAY", "I", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final DragSelectTouchListener create(DragSelectReceiver dragSelectReceiver0, l l0) {
            A.checkNotNullParameter(dragSelectReceiver0, "receiver");
            DragSelectTouchListener dragSelectTouchListener0 = new DragSelectTouchListener(dragSelectReceiver0, null);
            if(l0 != null) {
                l0.invoke(dragSelectTouchListener0);
            }
            return dragSelectTouchListener0;
        }

        public static DragSelectTouchListener create$default(Companion dragSelectTouchListener$Companion0, DragSelectReceiver dragSelectReceiver0, l l0, int v, Object object0) {
            if((v & 2) != 0) {
                l0 = null;
            }
            return dragSelectTouchListener$Companion0.create(dragSelectReceiver0, l0);
        }
    }

    private static final int AUTO_SCROLL_DELAY = 10;
    public static final Companion Companion;
    private l autoScrollListener;
    private final com.kakao.kphotopicker.widget.dragselection.DragSelectTouchListener.autoScrollRunnable.1 autoScrollRunnable;
    private int autoScrollVelocity;
    private a dragEndListener;
    private boolean dragSelectActive;
    private int hotspotBottomBoundStart;
    private int hotspotHeight;
    private int hotspotOffsetBottom;
    private int hotspotOffsetTop;
    private int hotspotTopBoundEnd;
    private boolean inBottomHotspot;
    private boolean inTopHotspot;
    private int initialSelection;
    private boolean isAutoScrolling;
    private int lastDraggedIndex;
    private int maxReached;
    private int minReached;
    private final DragSelectReceiver receiver;
    private RecyclerView recyclerView;

    static {
        DragSelectTouchListener.Companion = new Companion(null);
    }

    private DragSelectTouchListener(DragSelectReceiver dragSelectReceiver0) {
        super();
        this.receiver = dragSelectReceiver0;
        this.autoScrollRunnable = new Runnable() {
            {
                DragSelectTouchListener.this = dragSelectTouchListener0;
                super();
            }

            @Override
            public void run() {
                RecyclerView recyclerView0 = DragSelectTouchListener.access$getRecyclerView$p(DragSelectTouchListener.this);
                if(recyclerView0 != null) {
                    recyclerView0.scrollBy(0, DragSelectTouchListener.access$getAutoScrollVelocity$p(DragSelectTouchListener.this));
                }
                Handler handler0 = DragSelectTouchListener.access$getAutoScrollHandler(DragSelectTouchListener.this);
                if(handler0 != null) {
                    handler0.postDelayed(this, 10L);
                }
            }
        };
        this.lastDraggedIndex = -1;
    }

    public DragSelectTouchListener(DragSelectReceiver dragSelectReceiver0, s s0) {
        this(dragSelectReceiver0);
    }

    public static final Handler access$getAutoScrollHandler(DragSelectTouchListener dragSelectTouchListener0) {
        return dragSelectTouchListener0.getAutoScrollHandler();
    }

    public static final int access$getAutoScrollVelocity$p(DragSelectTouchListener dragSelectTouchListener0) {
        return dragSelectTouchListener0.autoScrollVelocity;
    }

    public static final RecyclerView access$getRecyclerView$p(DragSelectTouchListener dragSelectTouchListener0) {
        return dragSelectTouchListener0.recyclerView;
    }

    private final void calculateScrollVelocity(float f, int v) {
        this.autoScrollVelocity = ((int)(f - ((float)v))) / 2;
    }

    private final Handler getAutoScrollHandler() {
        return this.recyclerView == null ? null : this.recyclerView.getHandler();
    }

    public final l getAutoScrollListener() {
        return this.autoScrollListener;
    }

    public final a getDragEndListener() {
        return this.dragEndListener;
    }

    public final int getHotspotHeight() {
        return this.hotspotHeight;
    }

    public final int getHotspotOffsetBottom() {
        return this.hotspotOffsetBottom;
    }

    public final int getHotspotOffsetTop() {
        return this.hotspotOffsetTop;
    }

    public final boolean isNowDragging() {
        return this.dragSelectActive;
    }

    private final void notifyAutoScrollListener(boolean z) {
        if(this.isAutoScrolling == z) {
            return;
        }
        this.isAutoScrolling = z;
        l l0 = this.autoScrollListener;
        if(l0 != null) {
            l0.invoke(Boolean.valueOf(z));
        }
    }

    private final void onDragSelectionStop() {
        this.dragSelectActive = false;
        a a0 = this.dragEndListener;
        if(a0 != null) {
            a0.invoke();
        }
        this.stopAutoScroll();
    }

    @Override  // androidx.recyclerview.widget.j1
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(recyclerView0, "view");
        A.checkNotNullParameter(motionEvent0, "event");
        Q0 q00 = recyclerView0.getAdapter();
        boolean z = q00 == null ? true : ExtensionsKt.isEmpty(q00);
        if(!this.dragSelectActive || z) {
            return false;
        }
        this.recyclerView = recyclerView0;
        int v = this.hotspotHeight;
        if(v > -1) {
            this.hotspotTopBoundEnd = this.hotspotOffsetTop + v;
            this.hotspotBottomBoundStart = recyclerView0.getMeasuredHeight() - this.hotspotHeight - this.hotspotOffsetBottom;
        }
        return true;
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // androidx.recyclerview.widget.j1
    public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(recyclerView0, "view");
        A.checkNotNullParameter(motionEvent0, "event");
        int v = motionEvent0.getAction();
        int v1 = ExtensionsKt.getItemPosition(recyclerView0, motionEvent0);
        float f = motionEvent0.getY();
        switch(v) {
            case 1: {
                this.onDragSelectionStop();
                return;
            }
            case 2: {
                if(this.hotspotHeight > -1) {
                    if(Float.compare(f, this.hotspotTopBoundEnd) <= 0) {
                        this.inBottomHotspot = false;
                        if(!this.inTopHotspot) {
                            this.inTopHotspot = true;
                            this.startAutoScroll();
                        }
                        this.calculateScrollVelocity(f, this.hotspotTopBoundEnd);
                    }
                    else if(f >= ((float)this.hotspotBottomBoundStart)) {
                        this.inBottomHotspot = false;
                        if(!this.inTopHotspot) {
                            this.inTopHotspot = true;
                            this.startAutoScroll();
                        }
                        this.calculateScrollVelocity(f, this.hotspotBottomBoundStart);
                    }
                    else if(this.inTopHotspot || this.inBottomHotspot) {
                        this.stopAutoScroll();
                    }
                }
                if(v1 != -1 && this.lastDraggedIndex != v1) {
                    this.lastDraggedIndex = v1;
                    if(this.minReached == -1) {
                        this.minReached = v1;
                    }
                    if(this.maxReached == -1) {
                        this.maxReached = v1;
                    }
                    if(v1 > this.maxReached) {
                        this.maxReached = v1;
                    }
                    if(v1 < this.minReached) {
                        this.minReached = v1;
                    }
                    this.selectRange(this.initialSelection, v1, this.minReached, this.maxReached);
                    int v2 = this.lastDraggedIndex;
                    if(this.initialSelection == v2) {
                        this.minReached = v2;
                        this.maxReached = v2;
                    }
                }
            }
        }
    }

    private final void selectRange(int v, int v1, int v2, int v3) {
        DragSelectReceiver dragSelectReceiver0 = this.receiver;
        if(v == v1) {
            if(v2 <= v3) {
                while(true) {
                    if(v2 != v) {
                        dragSelectReceiver0.setSelected(v2, false);
                    }
                    if(v2 == v3) {
                        break;
                    }
                    ++v2;
                }
            }
            return;
        }
        if(v1 < v) {
            if(v1 <= v) {
                for(int v4 = v; true; --v4) {
                    dragSelectReceiver0.setSelected(v4, true);
                    if(v4 == v1) {
                        break;
                    }
                }
            }
            if(v2 > -1 && v2 < v1) {
                while(v2 < v1) {
                    if(v2 != v) {
                        dragSelectReceiver0.setSelected(v2, false);
                    }
                    ++v2;
                }
            }
            if(v3 > -1) {
                int v5 = v + 1;
                if(v5 <= v3) {
                    while(true) {
                        dragSelectReceiver0.setSelected(v5, false);
                        if(v5 == v3) {
                            break;
                        }
                        ++v5;
                    }
                }
            }
        }
        else {
            if(v <= v1) {
                for(int v6 = v; true; ++v6) {
                    dragSelectReceiver0.setSelected(v6, true);
                    if(v6 == v1) {
                        break;
                    }
                }
            }
            if(v3 > -1 && v3 > v1) {
                int v7 = v1 + 1;
                if(v7 <= v3) {
                    while(true) {
                        if(v7 != v) {
                            dragSelectReceiver0.setSelected(v7, false);
                        }
                        if(v7 == v3) {
                            break;
                        }
                        ++v7;
                    }
                }
            }
            if(v2 > -1) {
                while(v2 < v) {
                    dragSelectReceiver0.setSelected(v2, false);
                    ++v2;
                }
            }
        }
    }

    public final void setAutoScrollListener(l l0) {
        this.autoScrollListener = l0;
    }

    public final void setDragEndListener(a a0) {
        this.dragEndListener = a0;
    }

    public final void setHotspotHeight(int v) {
        this.hotspotHeight = v;
    }

    public final void setHotspotOffsetBottom(int v) {
        this.hotspotOffsetBottom = v;
    }

    public final void setHotspotOffsetTop(int v) {
        this.hotspotOffsetTop = v;
    }

    public final boolean setIsActive(boolean z, Integer integer0) {
        if(z && this.dragSelectActive) {
            return false;
        }
        this.lastDraggedIndex = -1;
        this.minReached = -1;
        this.maxReached = -1;
        Handler handler0 = this.getAutoScrollHandler();
        if(handler0 != null) {
            handler0.removeCallbacks(this.autoScrollRunnable);
        }
        this.notifyAutoScrollListener(false);
        this.inTopHotspot = false;
        this.inBottomHotspot = false;
        if(z && integer0 != null) {
            if(!this.receiver.isIndexSelectable(((int)integer0))) {
                this.dragSelectActive = false;
                this.initialSelection = -1;
                return false;
            }
            this.receiver.setSelected(((int)integer0), true);
            this.dragSelectActive = true;
            this.initialSelection = (int)integer0;
            this.lastDraggedIndex = (int)integer0;
            return true;
        }
        this.initialSelection = -1;
        return false;
    }

    public static boolean setIsActive$default(DragSelectTouchListener dragSelectTouchListener0, boolean z, Integer integer0, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        return dragSelectTouchListener0.setIsActive(z, integer0);
    }

    private final void startAutoScroll() {
        Handler handler0 = this.getAutoScrollHandler();
        if(handler0 != null) {
            handler0.removeCallbacks(this.autoScrollRunnable);
        }
        Handler handler1 = this.getAutoScrollHandler();
        if(handler1 != null) {
            handler1.post(this.autoScrollRunnable);
        }
        this.notifyAutoScrollListener(true);
    }

    private final void stopAutoScroll() {
        this.inTopHotspot = false;
        this.inBottomHotspot = false;
        Handler handler0 = this.getAutoScrollHandler();
        if(handler0 != null) {
            handler0.removeCallbacks(this.autoScrollRunnable);
        }
        this.notifyAutoScrollListener(false);
    }
}

