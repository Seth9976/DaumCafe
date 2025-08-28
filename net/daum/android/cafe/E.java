package net.daum.android.cafe;

import android.app.Activity;
import bc.a;
import kotlin.jvm.internal.A;

public final class e {
    public static final int $stable = 8;
    public final Activity a;
    public boolean b;

    public e(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        super();
        this.a = activity0;
    }

    public final void finish() {
        a.INSTANCE.printLifeCycleLog(this.a, "finish");
    }

    public final boolean isVisible() {
        return this.b;
    }

    public final void onActivityResult(int v, int v1) {
        a.INSTANCE.printLifeCycleLog(this.a, "onActivityResult " + v + ", " + v1);
    }

    public final void onBackPressed() {
        a.INSTANCE.printLifeCycleLog(this.a, "onBackPressed");
    }

    public final void onCreate() {
        a.INSTANCE.printLifeCycleLog(this.a, "onCreate");
    }

    public final void onDestroy() {
        a.INSTANCE.printLifeCycleLog(this.a, "onDestroy");
    }

    public final void onNewIntent() {
        a.INSTANCE.printLifeCycleLog(this.a, "onNewIntent");
    }

    public final void onPause() {
        this.b = !this.a.isFinishing();
        a.INSTANCE.printLifeCycleLog(this.a, "onPause");
    }

    public final void onPostCreate() {
        a.INSTANCE.printLifeCycleLog(this.a, "onPostCreate");
    }

    public final void onPostResume() {
        a.INSTANCE.printLifeCycleLog(this.a, "onPostResume");
    }

    public final void onRequestPermissionsResult(int v) {
        a.INSTANCE.printLifeCycleLog(this.a, "onRequestPermissionsResult " + v);
    }

    public final void onRestart() {
        a.INSTANCE.printLifeCycleLog(this.a, "onRestart");
    }

    public final void onRestoreInstanceState() {
        a.INSTANCE.printLifeCycleLog(this.a, "onRestoreInstanceState");
    }

    public final void onResume() {
        this.b = true;
        a.INSTANCE.printLifeCycleLog(this.a, "onResume");
    }

    public final void onSaveInstanceState() {
        this.b = false;
        a.INSTANCE.printLifeCycleLog(this.a, "onSaveInstanceState");
    }

    public final void onStart() {
        a.INSTANCE.printLifeCycleLog(this.a, "onStart");
    }

    public final void onStop() {
        this.b = false;
        a.INSTANCE.printLifeCycleLog(this.a, "onStop");
    }
}

