anarc 0.4.2, the first release.

anarc is a native YouTube Music desktop client for Windows, macOS and Linux, built in Rust with egui and rodio. Sign in with your Google account, or use it signed out.

Released under the GPL-3.0. Credits for the code and assets it builds on are in the README.

## Downloads

| Platform | Files |
| --- | --- |
| Windows | `anarc-setup-0.4.2.exe` (x64), `anarc-setup-0.4.2-arm64.exe`, `anarc-portable-0.4.2.zip` |
| macOS | `anarc-setup-0.4.2-macos-aarch64.dmg` (Apple silicon), `anarc-setup-0.4.2-macos-x86_64.dmg` (Intel), portable zips |
| Linux | `anarc-0.4.2-linux-x86_64.tar.gz` (install.sh), portable tarball, `.deb`, `.rpm`, `.AppImage`, Arch `.pkg.tar.zst` |

## Notes

- macOS builds are ad-hoc signed (no Developer ID). On first launch, right-click the app and choose Open, or run `xattr -dr com.apple.quarantine /Applications/anarc.app`.
- The app updates itself from this repository's releases.
- Sign in inside the app with your own Google account. anarc does not bypass YouTube Music Premium.
