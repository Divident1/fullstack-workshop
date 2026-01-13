package config;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.time.LocalDateTime;

public class AppConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    private String appName;
    private String version;
    private int maxConnections;
    private long timeout;
    private transient LocalDateTime lastLoaded;

    public AppConfig(String appName, String version, int maxConnections, long timeout) {
        this.appName = appName;
        this.version = version;
        this.maxConnections = maxConnections;
        this.timeout = timeout;
        this.lastLoaded = LocalDateTime.now();
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        this.lastLoaded = LocalDateTime.now();
    }

    public LocalDateTime getLastLoaded() {
        return lastLoaded;
    }

    @Override
    public String toString() {
        return "AppConfig{appName='" + appName + "', version='" + version + "', maxConnections=" + maxConnections
                + ", timeout=" + timeout + ", lastLoaded=" + lastLoaded + "}";
    }
}
