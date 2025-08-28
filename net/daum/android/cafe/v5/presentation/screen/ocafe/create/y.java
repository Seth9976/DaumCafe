package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.view.inputmethod.InputMethodManager;
import dagger.internal.e;
import h7.b;

public final class y implements b {
    public final e b;

    public y(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new y(e0);
    }

    public static void injectInputManager(OcafeCreateOtableEditNameFragment ocafeCreateOtableEditNameFragment0, InputMethodManager inputMethodManager0) {
        ocafeCreateOtableEditNameFragment0.inputManager = inputMethodManager0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeCreateOtableEditNameFragment)object0));
    }

    public void injectMembers(OcafeCreateOtableEditNameFragment ocafeCreateOtableEditNameFragment0) {
        y.injectInputManager(ocafeCreateOtableEditNameFragment0, ((InputMethodManager)this.b.get()));
    }
}

