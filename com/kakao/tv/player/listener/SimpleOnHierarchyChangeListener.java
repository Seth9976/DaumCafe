package com.kakao.tv.player.listener;

import U7.q;
import android.view.View;
import android.view.ViewGroup.OnHierarchyChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\'\u0012\u001E\u0010\u0006\u001A\u001A\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001F\u0010\u000B\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\u00032\u0006\u0010\n\u001A\u00020\u0003H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u001F\u0010\r\u001A\u00020\u00052\u0006\u0010\t\u001A\u00020\u00032\u0006\u0010\n\u001A\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\fR,\u0010\u0006\u001A\u001A\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/tv/player/listener/SimpleOnHierarchyChangeListener;", "Landroid/view/ViewGroup$OnHierarchyChangeListener;", "Lkotlin/Function3;", "Landroid/view/View;", "", "Lkotlin/L;", "onChildStateChanged", "<init>", "(LU7/q;)V", "parent", "child", "onChildViewAdded", "(Landroid/view/View;Landroid/view/View;)V", "onChildViewRemoved", "LU7/q;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class SimpleOnHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
    private final q onChildStateChanged;

    public SimpleOnHierarchyChangeListener(q q0) {
        A.checkNotNullParameter(q0, "onChildStateChanged");
        super();
        this.onChildStateChanged = q0;
    }

    @Override  // android.view.ViewGroup$OnHierarchyChangeListener
    public void onChildViewAdded(View view0, View view1) {
        A.checkNotNullParameter(view0, "parent");
        A.checkNotNullParameter(view1, "child");
        this.onChildStateChanged.invoke(view0, view1, Boolean.TRUE);
    }

    @Override  // android.view.ViewGroup$OnHierarchyChangeListener
    public void onChildViewRemoved(View view0, View view1) {
        A.checkNotNullParameter(view0, "parent");
        A.checkNotNullParameter(view1, "child");
        this.onChildStateChanged.invoke(view0, view1, Boolean.FALSE);
    }
}

