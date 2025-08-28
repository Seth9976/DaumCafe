package v;

import android.hardware.biometrics.BiometricPrompt.Builder;

public abstract class u {
    public static void a(BiometricPrompt.Builder biometricPrompt$Builder0, int v) {
        biometricPrompt$Builder0.setAllowedAuthenticators(v);
    }
}

