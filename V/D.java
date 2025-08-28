package v;

import android.hardware.biometrics.BiometricPrompt.AuthenticationResult;

public abstract class d {
    public static int a(BiometricPrompt.AuthenticationResult biometricPrompt$AuthenticationResult0) {
        return biometricPrompt$AuthenticationResult0.getAuthenticationType();
    }
}

