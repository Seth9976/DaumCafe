package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.view.inputmethod.InputMethodManager;
import dagger.internal.e;
import h7.b;

public final class r implements b {
    public final e b;

    public r(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new r(e0);
    }

    public static void injectInputManager(OcafeCreateOtableEditDescriptionFragment ocafeCreateOtableEditDescriptionFragment0, InputMethodManager inputMethodManager0) {
        ocafeCreateOtableEditDescriptionFragment0.inputManager = inputMethodManager0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeCreateOtableEditDescriptionFragment)object0));
    }

    public void injectMembers(OcafeCreateOtableEditDescriptionFragment ocafeCreateOtableEditDescriptionFragment0) {
        r.injectInputManager(ocafeCreateOtableEditDescriptionFragment0, ((InputMethodManager)this.b.get()));
    }
}

