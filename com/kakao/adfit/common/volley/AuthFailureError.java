package com.kakao.adfit.common.volley;

import android.content.Intent;
import com.kakao.adfit.p.d;

public class AuthFailureError extends VolleyError {
    private Intent c;

    public AuthFailureError(d d0) {
        super(d0);
    }

    @Override
    public String getMessage() {
        return this.c == null ? super.getMessage() : "User needs to (re)enter credentials.";
    }
}

