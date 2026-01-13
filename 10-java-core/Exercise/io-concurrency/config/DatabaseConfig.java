package config;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Base64;

public class DatabaseConfig implements Externalizable {
    private String host;
    private int port;
    private String username;
    private String password;

    public DatabaseConfig() {
    } // Required for Externalizable

    public DatabaseConfig(String host, int port, String username, String password) {
        this.host = host;
        this.port = port;
        this.username = username;
        this.password = password;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(host);
        out.writeInt(port);
        out.writeUTF(username);
        // Simple "Encryption" (Base64)
        String encrypted = Base64.getEncoder().encodeToString(password.getBytes());
        out.writeUTF(encrypted);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        this.host = in.readUTF();
        this.port = in.readInt();
        this.username = in.readUTF();
        String encrypted = in.readUTF();
        this.password = new String(Base64.getDecoder().decode(encrypted));
    }

    @Override
    public String toString() {
        return "DatabaseConfig{host='" + host + "', port=" + port + ", username='" + username + "', password='"
                + password + "'}";
    }
}
