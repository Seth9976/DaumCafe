package p;

import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window.Callback;
import android.view.WindowManager.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

public class q implements Window.Callback {
    public final Window.Callback b;

    public q(Window.Callback window$Callback0) {
        super();
        if(window$Callback0 == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.b = window$Callback0;
    }

    @Override  // android.view.Window$Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent0) {
        return this.b.dispatchGenericMotionEvent(motionEvent0);
    }

    @Override  // android.view.Window$Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        return this.b.dispatchKeyEvent(keyEvent0);
    }

    @Override  // android.view.Window$Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent0) {
        return this.b.dispatchKeyShortcutEvent(keyEvent0);
    }

    @Override  // android.view.Window$Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        return this.b.dispatchPopulateAccessibilityEvent(accessibilityEvent0);
    }

    @Override  // android.view.Window$Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        return this.b.dispatchTouchEvent(motionEvent0);
    }

    @Override  // android.view.Window$Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent0) {
        return this.b.dispatchTrackballEvent(motionEvent0);
    }

    public final Window.Callback getWrapped() {
        return this.b;
    }

    @Override  // android.view.Window$Callback
    public void onActionModeFinished(ActionMode actionMode0) {
        this.b.onActionModeFinished(actionMode0);
    }

    @Override  // android.view.Window$Callback
    public void onActionModeStarted(ActionMode actionMode0) {
        this.b.onActionModeStarted(actionMode0);
    }

    @Override  // android.view.Window$Callback
    public void onAttachedToWindow() {
        this.b.onAttachedToWindow();
    }

    @Override  // android.view.Window$Callback
    public void onContentChanged() {
        this.b.onContentChanged();
    }

    @Override  // android.view.Window$Callback
    public boolean onCreatePanelMenu(int v, Menu menu0) {
        return this.b.onCreatePanelMenu(v, menu0);
    }

    @Override  // android.view.Window$Callback
    public View onCreatePanelView(int v) {
        return this.b.onCreatePanelView(v);
    }

    @Override  // android.view.Window$Callback
    public void onDetachedFromWindow() {
        this.b.onDetachedFromWindow();
    }

    @Override  // android.view.Window$Callback
    public boolean onMenuItemSelected(int v, MenuItem menuItem0) {
        return this.b.onMenuItemSelected(v, menuItem0);
    }

    @Override  // android.view.Window$Callback
    public boolean onMenuOpened(int v, Menu menu0) {
        return this.b.onMenuOpened(v, menu0);
    }

    @Override  // android.view.Window$Callback
    public void onPanelClosed(int v, Menu menu0) {
        this.b.onPanelClosed(v, menu0);
    }

    @Override  // android.view.Window$Callback
    public void onPointerCaptureChanged(boolean z) {
        p.a(this.b, z);
    }

    @Override  // android.view.Window$Callback
    public boolean onPreparePanel(int v, View view0, Menu menu0) {
        return this.b.onPreparePanel(v, view0, menu0);
    }

    @Override  // android.view.Window$Callback
    public void onProvideKeyboardShortcuts(List list0, Menu menu0, int v) {
        o.a(this.b, list0, menu0, v);
    }

    @Override  // android.view.Window$Callback
    public boolean onSearchRequested() {
        return this.b.onSearchRequested();
    }

    @Override  // android.view.Window$Callback
    public boolean onSearchRequested(SearchEvent searchEvent0) {
        return n.a(this.b, searchEvent0);
    }

    @Override  // android.view.Window$Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams windowManager$LayoutParams0) {
        this.b.onWindowAttributesChanged(windowManager$LayoutParams0);
    }

    @Override  // android.view.Window$Callback
    public void onWindowFocusChanged(boolean z) {
        this.b.onWindowFocusChanged(z);
    }

    @Override  // android.view.Window$Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback actionMode$Callback0) {
        return this.b.onWindowStartingActionMode(actionMode$Callback0);
    }

    @Override  // android.view.Window$Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback actionMode$Callback0, int v) {
        return n.b(this.b, actionMode$Callback0, v);
    }
}

