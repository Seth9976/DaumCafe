package com.kakao.kphotopicker.widget.dragselection;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001A\u001D\u0010\u0003\u001A\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001A\u00020\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001A\u001F\u0010\b\u001A\u00020\u0007*\u000E\u0012\u0002\b\u00030\u0005j\u0006\u0012\u0002\b\u0003`\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001A\u001B\u0010\r\u001A\u00020\u0001*\u00020\n2\u0006\u0010\f\u001A\u00020\u000BH\u0000¢\u0006\u0004\b\r\u0010\u000E*\u001E\b\u0000\u0010\u0010\u001A\u0004\b\u0000\u0010\u000F\"\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0005¨\u0006\u0011"}, d2 = {"Landroid/content/Context;", "", "res", "dimen", "(Landroid/content/Context;I)I", "Landroidx/recyclerview/widget/Q0;", "Lcom/kakao/kphotopicker/widget/dragselection/ListAdapter;", "", "isEmpty", "(Landroidx/recyclerview/widget/Q0;)Z", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/view/MotionEvent;", "e", "getItemPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)I", "T", "ListAdapter", "kphotopicker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ExtensionsKt {
    public static final int dimen(Context context0, int v) {
        A.checkNotNullParameter(context0, "<this>");
        return context0.getResources().getDimensionPixelSize(v);
    }

    public static final int getItemPosition(RecyclerView recyclerView0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(recyclerView0, "<this>");
        A.checkNotNullParameter(motionEvent0, "e");
        View view0 = recyclerView0.findChildViewUnder(motionEvent0.getX(), motionEvent0.getY());
        return view0 == null ? -1 : recyclerView0.getChildAdapterPosition(view0);
    }

    public static final boolean isEmpty(Q0 q00) {
        A.checkNotNullParameter(q00, "<this>");
        return q00.getItemCount() == 0;
    }
}

