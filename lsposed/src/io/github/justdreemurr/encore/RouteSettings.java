package io.github.justdreemurr.encore;

final class RouteSettings {
    static final String FILE = "route";
    static final String ROUTE_ENABLED = "route_enabled";
    static final boolean DEFAULT_ROUTE_ENABLED = false;
    static final String ROUTING_MODE = "routing_mode";
    static final String ROUTING_CLASSIC = "classic";
    static final String ROUTING_AUTO = "automatic";
    static final String ROUTING_ALWAYS = "always_le";

    static String routingMode(android.content.SharedPreferences prefs) {
        if (prefs == null) return ROUTING_CLASSIC;
        String mode = prefs.getString(ROUTING_MODE, null);
        if (ROUTING_CLASSIC.equals(mode) || ROUTING_AUTO.equals(mode) || ROUTING_ALWAYS.equals(mode)) return mode;
        return prefs.getBoolean(ROUTE_ENABLED, DEFAULT_ROUTE_ENABLED) ? ROUTING_ALWAYS : ROUTING_CLASSIC;
    }
    static final String GAME_VND = "game_vnd";
    static final String LE_ONLY_THIRD_PARTY = "le_only_third_party";
    static final String RECONNECT_REQUEST = "reconnect_request";
    static final String SCENE_LOCK = "scene_lock";
    static final String SCENE_FOLLOW = "follow";
    static final String SCENE_GAME = "game";
    static final String COEXIST_PROPERTY = "persist.sys.bt.coexist_optimization";
    static final String DUAL_MODE_PROPERTY = "persist.sys.bt.leacoexist";
    static final String PREFERENCE_URI = "content://com.oplus.appplatform.settings/global";
    static final String PREFERENCE_KEY_PATTERN = "oplus_lea_dual_connection_preference_[0-9a-f]{64}";
    static final String WHITELIST_APP = "com.superpowered.superpoweredlatency";
    static final String BLUETOOTH_PACKAGE = "com.android.bluetooth";
    /** Debug builds trace every X4 route change in the Bluetooth process and export firmware files. */
    static final boolean DEBUG_BUILD = false;

    private RouteSettings() {}
}
