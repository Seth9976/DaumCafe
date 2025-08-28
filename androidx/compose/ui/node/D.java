package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusRequester;

public final class d implements FocusProperties {
    public static final d INSTANCE;
    public static Boolean a;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public boolean getCanFocus() {
        Boolean boolean0 = d.a;
        if(boolean0 == null) {
            throw a.y("canFocus is read before it is written");
        }
        return boolean0.booleanValue();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getDown() {
        return FocusProperties.super.getDown();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getEnd() {
        return FocusProperties.super.getEnd();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public l getEnter() {
        return FocusProperties.super.getEnter();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public l getExit() {
        return FocusProperties.super.getExit();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getLeft() {
        return FocusProperties.super.getLeft();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getNext() {
        return FocusProperties.super.getNext();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getPrevious() {
        return FocusProperties.super.getPrevious();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getRight() {
        return FocusProperties.super.getRight();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getStart() {
        return FocusProperties.super.getStart();
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public FocusRequester getUp() {
        return FocusProperties.super.getUp();
    }

    public final boolean isCanFocusSet() {
        return d.a != null;
    }

    public final void reset() {
        d.a = null;
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setCanFocus(boolean z) {
        d.a = Boolean.valueOf(z);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setDown(FocusRequester focusRequester0) {
        FocusProperties.super.setDown(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setEnd(FocusRequester focusRequester0) {
        FocusProperties.super.setEnd(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setEnter(l l0) {
        FocusProperties.super.setEnter(l0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setExit(l l0) {
        FocusProperties.super.setExit(l0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setLeft(FocusRequester focusRequester0) {
        FocusProperties.super.setLeft(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setNext(FocusRequester focusRequester0) {
        FocusProperties.super.setNext(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setPrevious(FocusRequester focusRequester0) {
        FocusProperties.super.setPrevious(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setRight(FocusRequester focusRequester0) {
        FocusProperties.super.setRight(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setStart(FocusRequester focusRequester0) {
        FocusProperties.super.setStart(focusRequester0);
    }

    @Override  // androidx.compose.ui.focus.FocusProperties
    public void setUp(FocusRequester focusRequester0) {
        FocusProperties.super.setUp(focusRequester0);
    }
}

