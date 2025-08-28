package com.kakao.kphotopicker.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.v1;
import com.kakao.kphotopicker.R.drawable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\b\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001-B#\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ\u001F\u0010\u0010\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000BH\u0002¢\u0006\u0004\b\u0010\u0010\u000FJ\u0015\u0010\u0011\u001A\u00020\r2\u0006\u0010\u0006\u001A\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001A\u00020\r2\n\b\u0001\u0010\u0014\u001A\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\'\u0010\u001A\u001A\u00020\r2\u0006\u0010\u0017\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0019\u001A\u00020\u0018H\u0016¢\u0006\u0004\b\u001A\u0010\u001BJ/\u0010 \u001A\u00020\r2\u0006\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0019\u001A\u00020\u0018H\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001A\u00020\r2\u0006\u0010\"\u001A\u00020\u0004¢\u0006\u0004\b#\u0010\u0012R\u0018\u0010$\u001A\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b$\u0010%R\u001C\u0010\'\u001A\b\u0012\u0004\u0012\u00020\u00040&8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\'\u0010(R\u0016\u0010)\u001A\u00020\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001A\u00020\u001C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/kakao/kphotopicker/widget/SimpleDividerItemDecoration;", "Landroidx/recyclerview/widget/a1;", "Landroid/content/Context;", "context", "", "dividerRes", "orientation", "<init>", "(Landroid/content/Context;II)V", "Landroid/graphics/Canvas;", "canvas", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Lkotlin/L;", "drawVertical", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V", "drawHorizontal", "setOrientation", "(I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setDrawable", "(Landroid/graphics/drawable/Drawable;)V", "c", "Landroidx/recyclerview/widget/v1;", "state", "onDraw", "(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/v1;)V", "position", "addIgnorePosition", "mDivider", "Landroid/graphics/drawable/Drawable;", "", "ignorePositionList", "Ljava/util/List;", "mOrientation", "I", "mBounds", "Landroid/graphics/Rect;", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SimpleDividerItemDecoration extends a1 {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001A\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001A\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/kakao/kphotopicker/widget/SimpleDividerItemDecoration$Companion;", "", "()V", "HORIZONTAL", "", "getHORIZONTAL", "()I", "VERTICAL", "getVERTICAL", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final int getHORIZONTAL() {
            return SimpleDividerItemDecoration.HORIZONTAL;
        }

        public final int getVERTICAL() {
            return SimpleDividerItemDecoration.VERTICAL;
        }
    }

    public static final Companion Companion;
    private static final int HORIZONTAL;
    private static final int VERTICAL;
    private List ignorePositionList;
    private final Rect mBounds;
    private Drawable mDivider;
    private int mOrientation;

    static {
        SimpleDividerItemDecoration.Companion = new Companion(null);
        SimpleDividerItemDecoration.VERTICAL = 1;
    }

    public SimpleDividerItemDecoration(Context context0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.ignorePositionList = new ArrayList();
        this.mBounds = new Rect();
        this.setDrawable(h.getDrawable(context0, v));
        this.setOrientation(v1);
    }

    public SimpleDividerItemDecoration(Context context0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            v = drawable.kphotopicker_divider_line_folder;
        }
        if((v2 & 4) != 0) {
            v1 = 1;
        }
        this(context0, v, v1);
    }

    public final void addIgnorePosition(int v) {
        this.ignorePositionList.add(v);
    }

    private final void drawHorizontal(Canvas canvas0, RecyclerView recyclerView0) {
        int v2;
        int v1;
        canvas0.save();
        if(recyclerView0.getClipToPadding()) {
            v1 = recyclerView0.getPaddingTop();
            v2 = recyclerView0.getHeight() - recyclerView0.getPaddingBottom();
            canvas0.clipRect(recyclerView0.getPaddingLeft(), v1, recyclerView0.getWidth() - recyclerView0.getPaddingRight(), v2);
        }
        else {
            v2 = recyclerView0.getHeight();
            v1 = 0;
        }
        int v3 = recyclerView0.getChildCount();
        for(int v = 0; v < v3; ++v) {
            View view0 = recyclerView0.getChildAt(v);
            if(!this.ignorePositionList.contains(recyclerView0.getChildAdapterPosition(view0))) {
                f1 f10 = recyclerView0.getLayoutManager();
                if(f10 != null) {
                    f10.getDecoratedBoundsWithMargins(view0, this.mBounds);
                }
                int v4 = this.mBounds.right;
                int v5 = Math.round(view0.getTranslationX());
                Drawable drawable0 = this.mDivider;
                A.checkNotNull(drawable0);
                int v6 = drawable0.getIntrinsicWidth();
                Drawable drawable1 = this.mDivider;
                A.checkNotNull(drawable1);
                drawable1.setBounds(v5 + v4 - v6, v1, v5 + v4, v2);
                Drawable drawable2 = this.mDivider;
                A.checkNotNull(drawable2);
                drawable2.draw(canvas0);
            }
        }
        canvas0.restore();
    }

    private final void drawVertical(Canvas canvas0, RecyclerView recyclerView0) {
        int v2;
        int v1;
        canvas0.save();
        if(recyclerView0.getClipToPadding()) {
            v1 = recyclerView0.getPaddingLeft();
            v2 = recyclerView0.getWidth() - recyclerView0.getPaddingRight();
            canvas0.clipRect(v1, recyclerView0.getPaddingTop(), v2, recyclerView0.getHeight() - recyclerView0.getPaddingBottom());
        }
        else {
            v2 = recyclerView0.getWidth();
            v1 = 0;
        }
        int v3 = recyclerView0.getChildCount();
        for(int v = 0; v < v3; ++v) {
            View view0 = recyclerView0.getChildAt(v);
            if(!this.ignorePositionList.contains(recyclerView0.getChildAdapterPosition(view0))) {
                recyclerView0.getDecoratedBoundsWithMargins(view0, this.mBounds);
                int v4 = this.mBounds.bottom;
                int v5 = Math.round(view0.getTranslationY());
                Drawable drawable0 = this.mDivider;
                A.checkNotNull(drawable0);
                int v6 = drawable0.getIntrinsicHeight();
                Drawable drawable1 = this.mDivider;
                A.checkNotNull(drawable1);
                drawable1.setBounds(v1, v5 + v4 - v6, v2, v5 + v4);
                Drawable drawable2 = this.mDivider;
                A.checkNotNull(drawable2);
                drawable2.draw(canvas0);
            }
        }
        canvas0.restore();
    }

    @Override  // androidx.recyclerview.widget.a1
    public void getItemOffsets(Rect rect0, View view0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(rect0, "outRect");
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(v10, "state");
        if(this.mDivider != null && !this.ignorePositionList.contains(recyclerView0.indexOfChild(view0))) {
            if(this.mOrientation == SimpleDividerItemDecoration.VERTICAL) {
                Drawable drawable0 = this.mDivider;
                A.checkNotNull(drawable0);
                rect0.set(0, 0, 0, drawable0.getIntrinsicHeight());
                return;
            }
            Drawable drawable1 = this.mDivider;
            A.checkNotNull(drawable1);
            rect0.set(0, 0, drawable1.getIntrinsicWidth(), 0);
            return;
        }
        rect0.set(0, 0, 0, 0);
    }

    @Override  // androidx.recyclerview.widget.a1
    public void onDraw(Canvas canvas0, RecyclerView recyclerView0, v1 v10) {
        A.checkNotNullParameter(canvas0, "c");
        A.checkNotNullParameter(recyclerView0, "parent");
        A.checkNotNullParameter(v10, "state");
        if(recyclerView0.getLayoutManager() != null && this.mDivider != null) {
            if(this.mOrientation == SimpleDividerItemDecoration.VERTICAL) {
                this.drawVertical(canvas0, recyclerView0);
                return;
            }
            this.drawHorizontal(canvas0, recyclerView0);
        }
    }

    public final void setDrawable(Drawable drawable0) {
        if(drawable0 == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.mDivider = drawable0;
    }

    public final void setOrientation(int v) {
        if(v != SimpleDividerItemDecoration.HORIZONTAL && v != SimpleDividerItemDecoration.VERTICAL) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.mOrientation = v;
    }
}

