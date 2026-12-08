package com.example.literarycritic;

import android.content.Context;

public final class Session {
    private static final String PREFS_NAME = "session";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USERNAME = "username";
    private Session() {
    }
    public static void save(Context context,
                            long userId, String username)
    {
        context.getSharedPreferences(PREFS_NAME,
                Context.MODE_PRIVATE)
                .edit()
                .putLong(KEY_USER_ID, userId)
                .putString(KEY_USERNAME, username)
                .apply(); //сохранение в фоне
    }
    // Входил ли уже кто-то
    public static boolean isLoggedIn(Context context) {
        return getUserId(context) > 0;
    }

    // id текущего пользователя или 0
    public static long getUserId(Context context) {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getLong(KEY_USER_ID, 0);
    }
    // забыть, кто вошел
    public static void clear(Context context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .edit()
                .clear()
                .apply();
    }
}
