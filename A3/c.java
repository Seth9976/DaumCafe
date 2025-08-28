package a3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.futuremind.fastscroll.FastScroller;

public abstract class c {
    private d bubbleBehavior;
    private d handleBehavior;
    private FastScroller scroller;

    public c() {
        super();
    }

    public d getBubbleBehavior() {
        if(this.bubbleBehavior == null) {
            this.bubbleBehavior = this.provideBubbleBehavior();
        }
        return this.bubbleBehavior;
    }

    public abstract int getBubbleOffset();

    public Context getContext() {
        return this.scroller.getContext();
    }

    public d getHandleBehavior() {
        if(this.handleBehavior == null) {
            this.handleBehavior = this.provideHandleBehavior();
        }
        return this.handleBehavior;
    }

    public FastScroller getScroller() {
        return this.scroller;
    }

    public void onHandleGrabbed() {
        if(this.getHandleBehavior() != null) {
            this.getHandleBehavior().onHandleGrabbed();
        }
        if(this.getBubbleBehavior() != null) {
            this.getBubbleBehavior().onHandleGrabbed();
        }
    }

    public void onHandleReleased() {
        if(this.getHandleBehavior() != null) {
            this.getHandleBehavior().onHandleReleased();
        }
        if(this.getBubbleBehavior() != null) {
            this.getBubbleBehavior().onHandleReleased();
        }
    }

    public void onScrollFinished() {
        if(this.getHandleBehavior() != null) {
            this.getHandleBehavior().onScrollFinished();
        }
        if(this.getBubbleBehavior() != null) {
            this.getBubbleBehavior().onScrollFinished();
        }
    }

    public void onScrollStarted() {
        if(this.getHandleBehavior() != null) {
            this.getHandleBehavior().onScrollStarted();
        }
        if(this.getBubbleBehavior() != null) {
            this.getBubbleBehavior().onScrollStarted();
        }
    }

    public abstract d provideBubbleBehavior();

    public abstract TextView provideBubbleTextView();

    public abstract View provideBubbleView(ViewGroup arg1);

    public abstract d provideHandleBehavior();

    public abstract View provideHandleView(ViewGroup arg1);

    public void setFastScroller(FastScroller fastScroller0) {
        this.scroller = fastScroller0;
    }
}

