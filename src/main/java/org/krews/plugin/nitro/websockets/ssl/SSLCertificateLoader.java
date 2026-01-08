package org.krews.plugin.nitro.websockets.ssl;

import com.eu.habbo.Emulator;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;

public class SSLCertificateLoader {
    private static final Logger LOGGER = LoggerFactory.getLogger(SSLCertificateLoader.class);

    public static SslContext getContext() {
        if (!Emulator.getConfig().getValue("ws.nitro.ssl.enabled", "0").equals("1")) {
            LOGGER.info("Websocket SSL is disabled");
            return null;
        }

        LOGGER.info("Websocket SSL is enabled, loading SSL certificates");

        SslContext context;
        try {
            context = SslContextBuilder.forServer(
                    new File(Emulator.getConfig().getValue("ws.nitro.ssl.crt", "ssl/cert.pem")),
                    new File(Emulator.getConfig().getValue("ws.nitro.ssl.key", "ssl/cert.key"))).build();
        } catch ( Exception e ) {
            LOGGER.info("Unable to load ssl: {}", e.getMessage());
            context = null;
        }
        return context;
    }
}
