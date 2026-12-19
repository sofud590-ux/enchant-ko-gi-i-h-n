# Unlimited Enchant (Fabric 26.1.2)

Mo khoa cap enchant: moi enchant co the len toi cap 255 (gioi han cua game).

- Minecraft 26.1.2, Fabric Loader 0.19.5, Java 25
- Khong can Fabric API

## Build tren may tinh

Cai Java 25 va Gradle 9.4+, roi:

    gradle build

File mod nam o `build/libs/unlimited-enchant-1.0.0.jar` (khong lay file `-sources`).

## Build bang GitHub (khong can may tinh)

1. Tao repo moi tren github.com, upload toan bo thu muc nay (nho giu thu muc `.github`).
2. Vao tab **Actions** > workflow **build** > doi chay xong.
3. Mo lan chay do, keo xuong **Artifacts**, tai `unlimited-enchant`, giai nen lay file `.jar`.

## Dung

Bo file .jar vao thu muc `mods`. Thu: `/enchant @s minecraft:sharpness 200`
