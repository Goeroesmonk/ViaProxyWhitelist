# ViaProxyWhitelist
Only allow specified players or IP addresses to join the ViaProxy server.

## Usage
### Installation
Download the latest release from the [releases page](https://github.com/Goeroesmonk/ViaProxyWhitelist/releases) and place it in the `plugins` folder of the ViaProxy server.\
The minimum required version of ViaProxy is `3.3.4`.

### Configuration
After starting the server with the plugin, a `whitelist.yml` file will be created in the server folder.\
It contains the kick message, the player name whitelist and the IP whitelist.

```yaml
#The message that will be displayed when a player is not whitelisted
KickMessage: You are not whitelisted on this server!

#Whether the player name whitelist is enabled
#Without proxy online mode, names can be spoofed by anyone
NameWhitelistEnabled: true

#The list of players that are allowed to join the server
Whitelist:
- Player1
- Player2

#Whether the IP whitelist is enabled
IpWhitelistEnabled: false

#The list of IP addresses allowed to join the server
#Supports single addresses (IPv4/IPv6) and CIDR ranges (e.g. 192.168.0.0/16)
IpWhitelist:
- 127.0.0.1
- ::1

#If both whitelists are enabled:
#true = player must pass both, false = passing either one is enough
RequireAll: true
```

### Online mode
`proxy-online-mode` is **not** required.\
With the name whitelist enabled and online mode disabled, the plugin logs a warning on startup, because anyone can join with a whitelisted name.\
In that case, use the IP whitelist instead (or together with `RequireAll: true`).

### Behind another proxy
The IP whitelist checks the address of the connection to ViaProxy.\
If ViaProxy is behind another proxy (e.g. a TCP tunnel), enable `frontend-haproxy` in the ViaProxy config so the real player IP is used, otherwise every player will have the proxy's IP.
