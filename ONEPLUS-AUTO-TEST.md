# Encore OnePlus 0.8.1-op3 experimental transport routing

Stable op2 is preserved in branch oneplus-op2-stable. Automatic is opt-in. Existing Prefer LE Audio preferences migrate to Classic or Always. No HAL JSON, system properties or LC3 scenario parameters are changed by the new transport policy.

- Classic: system routing; it may still select SBC or LC3 in a whitelisted game.
- Always: existing Encore route, including the original call safeguards.
- Automatic: classic during normal playback; requests LE Audio for Android ringing, telephony and VoIP modes or a detected system game. It uses no app-specific call list. It keeps the dual-mode eligibility bypass enabled, but only requests/holds LE routing during those conditions. Existing SCO calls and other communication outputs are not forcibly transferred. Game_Vnd is disabled in this mode. This is a prototype, not a guarantee of successful calls or support for every game.
- After calls, request A2DP and release the LE route only after verifying the same classic device is active. The actual codec is selected by ColorOS.
- No forced communication-device selection, reboot or profile disconnect is required by the automatic policy.

Test after updating and restarting the Bluetooth scope: ordinary music; cellular outgoing/incoming; Discord and another VoIP app; select phone speaker and switch back; leave calls; allowlisted and non-allowlisted games; disconnect/reconnect; check both earbuds and microphone. Export diagnostics if a transition fails. Do not rely on this experimental build for important calls. Switch back to Always or Classic and reconnect if needed.
