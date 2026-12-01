# Signing key (private: never committed)

Android only installs apps that carry a signature. Starwake is signed with a private key that lives in this folder on the owner's Mac. It is **never uploaded** to GitHub: `.gitignore` blocks these files.

| File (local only) | What it is |
|---|---|
| `starwake-release.p12` | The signing key |
| `keystore-password.txt` | Its password |
| `github-secret-STARWAKE_KEYSTORE_B64.txt` | The key as text, ready to paste into a GitHub secret |

GitHub Actions gets the key through two repository secrets: **Settings → Secrets and variables → Actions**.
- `STARWAKE_KEYSTORE_B64`: the contents of `github-secret-STARWAKE_KEYSTORE_B64.txt`
- `STARWAKE_KEYSTORE_PASSWORD`: the contents of `keystore-password.txt`

**Back up these files**, for example to a USB stick or a password manager. Every Starwake update must be signed with the same key. If the key is lost, a new APK won't install over the old one: you would have to uninstall the old app first and lose its high scores.
