package ru.oxelen.youtrackapi.conf;

public interface YoutrackConfig {
    String baseUrl = ConfigProvider.CONFIG.getString("youtrack.baseUrl");

    String token = ConfigProvider.CONFIG.getString("youtrack.sysAdminToken");

    String adminLogin = ConfigProvider.CONFIG.getString("youtrack.auth.admin.login");
}
