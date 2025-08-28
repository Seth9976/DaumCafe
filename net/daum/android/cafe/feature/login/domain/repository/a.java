package net.daum.android.cafe.feature.login.domain.repository;

import kotlin.coroutines.d;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;

public interface a {
    Object awaitLoginState(d arg1);

    e0 getExceptionStateFlow();

    Object getLastLoginUserId(d arg1);

    h getLoginStateChangedFlow();

    e0 getLoginStateFlow();

    Object refreshLoginState(d arg1);

    Object startLogout(d arg1);
}

