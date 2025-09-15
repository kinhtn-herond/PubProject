# 🛡 Android Release Security Checklist / Danh sách kiểm bảo mật khi release Android

## 🧩 Code & Logic / Code & Logic
- [ ] **Remove all debug/test code** / Xóa toàn bộ debug/test code
    - e.g. `bypassLogin()`, `dumpDB()`... must be removed, not just commented / Phải remove hoàn toàn, không chỉ comment.
- [ ] **Enable and review R8/ProGuard** / Bật và kiểm tra R8/ProGuard
    - Obfuscate class/method names / Làm rối tên class/method
    - Enable `minifyEnabled true` and `shrinkResources true` / Bật `minifyEnabled true` và `shrinkResources true`

---

## 🔐 API Keys & Secrets / API Keys & Secrets
- [ ] **Do not hardcode keys/tokens** / Không hardcode keys/tokens
    - Use BuildConfig, Gradle properties or secure API / Dùng BuildConfig, Gradle properties hoặc tải động từ API
- [ ] **Hide Firebase keys if not public** / Ẩn Firebase keys nếu không public
    - Or use backend proxy / Hoặc dùng backend proxy

---

## 📦 Assets & Resources / Assets & Resources
- [ ] **Clean `assets/` and `res/raw/`** / Dọn thư mục `assets/` và `res/raw/`
    - Remove test or mock files / Xóa các file test, mock
- [ ] **Review `strings.xml`** / Kiểm tra `strings.xml`
    - No secret URLs, flags, test creds / Không để lộ URL bí mật, flag debug, tài khoản test

---

## ⚙️ AndroidManifest / AndroidManifest
- [ ] **Remove unused permissions** / Gỡ permission không dùng
- [ ] **Check `android:exported` flags** / Kiểm tra các `android:exported`
    - Set false for internal components / Đặt false với các component nội bộ
- [ ] **Review intent-filters & providers** / Kiểm tra intent-filters & content providers
    - Only expose what’s needed / Chỉ public cái cần thiết

---

## 🛡 Security Configurations / Cấu hình bảo mật
- [ ] **Set `android:allowBackup="false"`** if not needed / Bật `android:allowBackup="false"` nếu không cần backup
- [ ] **Use certificate pinning for critical APIs** / Dùng certificate pinning với API quan trọng
- [ ] **Use EncryptedStorage / Keystore for secrets** / Dùng EncryptedStorage / Keystore để lưu secrets
    - Avoid plaintext in SharedPreferences / Không lưu plaintext trong SharedPreferences

---

## 🧪 Final Build Checks / Kiểm tra bản build cuối
- [ ] **Decompile APK with JADX/apktool** / Giải mã APK bằng JADX/apktool
    - Check for keys, debug code, sensitive data / Kiểm tra key, code debug, dữ liệu nhạy cảm
- [ ] **Run clean install test** / Test bản cài mới sạch
    - Ensure no crash due to removed test data / Đảm bảo không crash do mất test data
- [ ] **Static analysis scan (Lint, MobSF)** / Quét phân tích tĩnh (Lint, MobSF)
    - Detect security issues / Phát hiện vấn đề bảo mật
