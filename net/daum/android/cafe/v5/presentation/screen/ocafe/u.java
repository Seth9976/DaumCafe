package net.daum.android.cafe.v5.presentation.screen.ocafe;

public interface u {
    static void access$onCancelCreateProfile$jd(u u0) {
        u0.super.onCancelCreateProfile();
    }

    static void access$onLoginFailed$jd(u u0) {
        u0.super.onLoginFailed();
    }

    default void onCancelCreateProfile() {
    }

    void onCreatedPublicProfile(boolean arg1);

    default void onLoginFailed() {
    }
}

