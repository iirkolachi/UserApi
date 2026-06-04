package utils;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;

public final class WireMockSupport {

    private static WireMockServer server;

    private WireMockSupport() {
    }

    public static void start() {
        if (server != null && server.isRunning()) {
            return;
        }
        server = new WireMockServer(
                WireMockConfiguration.options()
                        .dynamicPort()
                        .usingFilesUnderClasspath("wiremock")
        );
        server.start();
    }

    public static int getPort() {
        if (server == null || !server.isRunning()) {
            throw new IllegalStateException("WireMock is not running");
        }
        return server.port();
    }

    public static void stop() {
        if (server != null && server.isRunning()) {
            server.stop();
        }
        server = null;
    }
}
