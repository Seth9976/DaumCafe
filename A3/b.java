package a3;

import Z2.e;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.kphotopicker.R.dimen;
import com.kakao.kphotopicker.R.drawable;
import com.kakao.kphotopicker.R.layout;
import u0.h;

public final class b extends c {
    public View a;
    public View b;

    public b() {
        super();
    }

    // 去混淆评级： 低(20)
    @Override  // a3.c
    public int getBubbleOffset() {
        return this.getScroller().isVertical() ? ((int)(((float)this.b.getHeight()) / 2.0f - ((float)this.a.getHeight()))) : ((int)(((float)this.b.getWidth()) / 2.0f - ((float)this.a.getWidth())));
    }

    @Override  // a3.c
    public final d provideBubbleBehavior() {
        return new a(new g(this.a).withPivotX(1.0f).withPivotY(1.0f).build());
    }

    @Override  // a3.c
    public TextView provideBubbleTextView() {
        return (TextView)this.a;
    }

    @Override  // a3.c
    public View provideBubbleView(ViewGroup viewGroup0) {
        View view0 = LayoutInflater.from(this.getContext()).inflate(layout.fastscroll__default_bubble, viewGroup0, false);
        this.a = view0;
        return view0;
    }

    @Override  // a3.c
    public final d provideHandleBehavior() {
        return null;
    }

    @Override  // a3.c
    public View provideHandleView(ViewGroup viewGroup0) {
        this.b = new View(this.getContext());
        int v = 0;
        int v1 = this.getScroller().isVertical() ? 0 : this.getContext().getResources().getDimensionPixelSize(dimen.fastscroll__handle_inset);
        if(this.getScroller().isVertical()) {
            v = this.getContext().getResources().getDimensionPixelSize(dimen.fastscroll__handle_inset);
        }
        InsetDrawable insetDrawable0 = new InsetDrawable(h.getDrawable(this.getContext(), drawable.fastscroll__default_handle), v, v1, v, v1);
        e.setBackground(this.b, insetDrawable0);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new ViewGroup.LayoutParams(this.getContext().getResources().getDimensionPixelSize((this.getScroller().isVertical() ? dimen.fastscroll__handle_clickable_width : dimen.fastscroll__handle_height)), this.getContext().getResources().getDimensionPixelSize((this.getScroller().isVertical() ? dimen.fastscroll__handle_height : dimen.fastscroll__handle_clickable_width)));
        this.b.setLayoutParams(viewGroup$LayoutParams0);
        return this.b;
    }
}

